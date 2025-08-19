package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodParams;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.action.ScanSupportFragment;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QQChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QzoneChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatMomentChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WeiboChannelNewStyle;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.UniversalConfigKt;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20662915ma {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(sharePackage.getExtras().getString("btm_page_id"));
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c26271.d36377", pageFinderVia);
            Intrinsics.checkNotNull(mapCreateReportParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            C20653215l1 c20653215l1 = new C20653215l1();
            c20653215l1.LJI = sharePackage.getExtras().getString("author_id");
            c20653215l1.LJFF = sharePackage.getExtras().getString("promotion_id");
            c20653215l1.LJIIIIZZ = String.valueOf(sharePackage.getExtras().getLong("promotion_source", -1L));
            c20653215l1.LJIILIIL = "2";
            c20653215l1.LJIILL = sharePackage.getExtras().getString("carrier_source");
            if (!mapCreateReportParams.isEmpty()) {
                c20653215l1.LIZ(mapCreateReportParams);
            }
            c20653215l1.LJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.sha3.sho55", "mshpro5", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public static CommandSharePlatformChannel LIZIZ(IntentChannel intentChannel, AnchorV3GoodSharePackage anchorV3GoodSharePackage, C20662215mT c20662215mT) {
        return new CommandSharePlatformChannel(20, anchorV3GoodSharePackage, intentChannel, c20662215mT, AnchorV3GoodParams.INSTANCE);
    }

    public static void LJ(final Bundle bundle, final Activity activity, final View view, final Function0 function0) throws JSONException {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.0dpc
                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadError(Throwable t2) throws JSONException {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    Activity activity2 = activity;
                    C20662915ma.LIZLLL(bundle, activity2, view, function0);
                }

                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadSuccess(List<IMContact> list) throws JSONException {
                    String strLIZ;
                    Intrinsics.checkNotNullParameter(list, "list");
                    JSONArray jSONArray = new JSONArray();
                    for (IMContact iMContact : list) {
                        if (iMContact instanceof IMUser) {
                            String strLIZ2 = C550160Lb9.LIZ(iMContact.getUidS());
                            if (strLIZ2 != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("id", strLIZ2);
                                jSONObject.put("type", 1);
                                jSONArray.put(jSONObject);
                            }
                        } else if ((iMContact instanceof IMConversation) && (strLIZ = C550160Lb9.LIZ(((IMConversation) iMContact).getConversationId())) != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("id", strLIZ);
                            jSONObject2.put("type", 2);
                            jSONArray.put(jSONObject2);
                        }
                    }
                    FragmentBundleDataDelegateKt.put(bundle, "contact_list", jSONArray.toString());
                    C20662915ma.LIZLLL(bundle, activity, view, function0);
                }
            });
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.sha3.sho55", "stshwcon17li", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LIZLLL(bundle, activity, view, function0);
            C344170DUm.LIZJ(thM1869exceptionOrNullimpl.toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0066, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.com2.sd.anc.sha.sha3.sha22", "remsceidfreadd12", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.article.common.monitor.stack.ExceptionMonitor.ensureNotReachHere("json_format_error");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.os.Bundle r14, android.app.Activity r15, android.view.View r16, kotlin.jvm.functions.Function0 r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20662915ma.LIZLLL(android.os.Bundle, android.app.Activity, android.view.View, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(final Activity activity, final C20661215mJ panelConfig, final Bundle bundle, final AnchorV3GoodSharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        boolean z = false;
        if (sharePackage.getExtras().getBoolean("has_benefit")) {
            panelConfig.getClass();
            AbstractC1082920eB5 abstractC1082920eB5 = new AbstractC1082920eB5() { // from class: X.15mr
                @Override // X.AbstractC1082920eB5
                public final String LJ() {
                    return "default";
                }

                @Override // X.AbstractC1082920eB5
                public final int LJI() {
                    return 20;
                }
            };
            abstractC1082920eB5.LIZIZ = sharePackage;
            C1087030eHi c1087030eHi = new C1087030eHi();
            c1087030eHi.LJ = true;
            SharePanelBottomOfTitleViewTag sharePanelBottomOfTitleViewTag = SharePanelBottomOfTitleViewTag.SHOPPING_PDP_SERVICE;
            Intrinsics.checkNotNullParameter(sharePanelBottomOfTitleViewTag, "<set-?>");
            c1087030eHi.LJIJ = sharePanelBottomOfTitleViewTag;
            for (Map.Entry<String, String> entry : panelConfig.LIZJ.entrySet()) {
                String key = entry.getKey();
                final String value = entry.getValue();
                switch (key.hashCode()) {
                    case 3059573:
                        if (key.equals("copy")) {
                            final C20662215mT c20662215mT = panelConfig.LJI;
                            C1087030eHi.LIZLLL(c1087030eHi, new LinkSharePlatformAction(sharePackage, c20662215mT) { // from class: X.15n2
                                @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    if (Intrinsics.areEqual(value, ProfileManager.VERSION)) {
                                        if (TiktokSkinHelper.isNightMode()) {
                                            return R.drawable.__res_0x7f0811df;
                                        }
                                        return R.drawable.__res_0x7f0811de;
                                    }
                                    return super.iconId();
                                }

                                @Override // com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction, com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    super.execute(context, sharePackage2);
                                    C20662915ma.LIZJ(sharePackage2);
                                }
                            });
                            z = false;
                            break;
                        } else {
                            break;
                        }
                    case 110541305:
                        if (!key.equals("token") || sharePackage.getExtras().getBoolean("disable_token", z)) {
                            break;
                        } else {
                            C1087030eHi.LIZLLL(c1087030eHi, new SheetAction() { // from class: X.15lg
                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean badge() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean dismissForDisableAction() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean enable() {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String key() {
                                    return "token";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int labelId() {
                                    return R.string.__res_0x7f1118c7;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String labelText() {
                                    return "";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int thinIconId() {
                                    return iconId();
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    if (TiktokSkinHelper.isNightMode()) {
                                        return R.drawable.__res_0x7f0811dd;
                                    }
                                    return R.drawable.__res_0x7f0811dc;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void setLabel(TextView textView) {
                                    C0M60.LIZ(this, textView);
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onFirstVisibleToUser(Context context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onIconViewAttachedToWindow(ImageView iconView) {
                                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Object objCreateFailure;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    try {
                                        new CommandSharePlatformChannel(20, sharePackage2, new WechatChannel(), (C20662215mT) null, AnchorV3GoodParams.INSTANCE).LJI(context, sharePackage2.selectContent(new WechatChannel()));
                                        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage2.getExtras().getString("ecom_share_track_params"), sharePackage2.getItemType(), "share_copy_token", "token", null, null);
                                        objCreateFailure = Unit.INSTANCE;
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.act1.tok3", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        C344170DUm.LIZJ(thM1869exceptionOrNullimpl.toString());
                                    }
                                }
                            });
                            break;
                        }
                        break;
                    case 563217739:
                        if (!key.equals("qr_code") || !C20653615l5.LIZLLL()) {
                            break;
                        } else {
                            final C20662215mT c20662215mT2 = panelConfig.LJI;
                            C1087030eHi.LIZLLL(c1087030eHi, new C1094140eTB(bundle, panelConfig, c20662215mT2) { // from class: X.15mg
                                public final C20661215mJ b;
                                public final C20662215mT c;

                                @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int labelId() {
                                    if (Intrinsics.areEqual(this.b.LIZJ.get("qr_code"), ProfileManager.VERSION)) {
                                        return R.string.__res_0x7f111886;
                                    }
                                    return R.string.__res_0x7f1172bc;
                                }

                                @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    if (Intrinsics.areEqual(this.b.LIZJ.get("qr_code"), ProfileManager.VERSION)) {
                                        if (TiktokSkinHelper.isNightMode()) {
                                            return R.drawable.__res_0x7f0811e2;
                                        }
                                        return R.drawable.__res_0x7f0811e1;
                                    }
                                    return super.iconId();
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    try {
                                        new QrCodeSharePlatformAction(20, sharePackage2, this.c, this.b.LIZLLL).execute(context, sharePackage2);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.sho111", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                        C344170DUm.LIZJ(e.toString());
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super("", 2);
                                    Intrinsics.checkNotNullParameter(bundle, "bundle");
                                    Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
                                    this.b = panelConfig;
                                    this.c = c20662215mT2;
                                }
                            });
                            break;
                        }
                        break;
                    case 1820073997:
                        if (!key.equals("scan_support") || !C20653615l5.LIZLLL()) {
                            break;
                        } else {
                            C1087030eHi.LIZLLL(c1087030eHi, new SheetAction(activity, panelConfig) { // from class: X.15lc
                                public final Activity a;
                                public final C20661215mJ b;

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean badge() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean dismissForDisableAction() {
                                    return false;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final boolean enable() {
                                    return true;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String key() {
                                    return "scan_support";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int labelId() {
                                    return R.string.__res_0x7f1118d1;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final String labelText() {
                                    return "";
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int thinIconId() {
                                    return iconId();
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final int iconId() {
                                    if (TiktokSkinHelper.isNightMode()) {
                                        return R.drawable.__res_0x7f0811e4;
                                    }
                                    return R.drawable.__res_0x7f0811e3;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void setLabel(TextView textView) {
                                    C0M60.LIZ(this, textView);
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onFirstVisibleToUser(Context context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void onIconViewAttachedToWindow(ImageView iconView) {
                                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                                }

                                {
                                    Intrinsics.checkNotNullParameter(activity, "activity");
                                    Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
                                    this.a = activity;
                                    this.b = panelConfig;
                                }

                                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                                public final void execute(Context context, SharePackage sharePackage2) {
                                    Object objCreateFailure;
                                    FragmentActivity fragmentActivity;
                                    FragmentManager supportFragmentManager;
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                                    try {
                                        Activity activity2 = this.a;
                                        objCreateFailure = null;
                                        if ((activity2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                                            new ScanSupportFragment(context, sharePackage2, this.b).show(supportFragmentManager, "scan_support");
                                            C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage2.getExtras().getString("ecom_share_track_params"), sharePackage2.getItemType(), "scan_support", "scan_support", null, null);
                                            objCreateFailure = Unit.INSTANCE;
                                        }
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.act1.sca24", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                    if (thM1869exceptionOrNullimpl != null) {
                                        C344170DUm.LIZJ(thM1869exceptionOrNullimpl.toString());
                                    }
                                }
                            });
                            break;
                        }
                        break;
                }
            }
            c1087030eHi.LJIIIZ = sharePackage;
            InterfaceC1087550eIY interfaceC1087550eIY = panelConfig.LJFF;
            if (interfaceC1087550eIY != null) {
                c1087030eHi.LJIIL = interfaceC1087550eIY;
            }
            SharePanelModel model = C20663615mh.LIZ(panelConfig, c1087030eHi.LJ(), abstractC1082920eB5);
            Intrinsics.checkNotNullParameter(model, "model");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ShareUtilImpl.LJJJLIIL().LJJIJL(activity, model));
        } else if (panelConfig.LIZ == 0) {
            SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
            ShareProxyService.shareService().injectUniversalConfig(builder, activity, true);
            if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJIJI()) {
                ShareDependService.LIZ.getClass();
                ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(sharePackage, "", -1, null);
                if (imChannelLJJJI instanceof ImChannel) {
                    if (imChannelLJJJI != null) {
                        imChannelLJJJI.LIZ(new Callback() { // from class: X.15mm
                            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                            public final void run(Object obj) {
                                Function1<RelationPanelData, Unit> function1 = panelConfig.LJII;
                                if (function1 != null) {
                                    Intrinsics.checkNotNull(obj);
                                    function1.invoke(obj);
                                }
                            }
                        });
                    }
                } else {
                    imChannelLJJJI = null;
                }
                C20664215mn.LIZ(builder, imChannelLJJJI);
            }
            for (Map.Entry<String, String> entry2 : panelConfig.LIZIZ.entrySet()) {
                String key2 = entry2.getKey();
                String value2 = entry2.getValue();
                switch (key2.hashCode()) {
                    case -929929834:
                        if (key2.equals("weixin_moments")) {
                            if (Intrinsics.areEqual(value2, "0")) {
                                builder.addChannel(LIZIZ(new WechatMomentChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value2, ProfileManager.VERSION)) {
                                builder.addChannel(LIZIZ(new WechatMomentChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case -791575966:
                        if (key2.equals("weixin")) {
                            if (Intrinsics.areEqual(value2, "0")) {
                                builder.addChannel(LIZIZ(new WechatChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value2, ProfileManager.VERSION)) {
                                builder.addChannel(LIZIZ(new WechatChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 3616:
                        if (key2.equals("qq")) {
                            if (Intrinsics.areEqual(value2, "0")) {
                                builder.addChannel(LIZIZ(new QQChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value2, ProfileManager.VERSION)) {
                                builder.addChannel(LIZIZ(new QQChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 108102557:
                        if (key2.equals("qzone")) {
                            if (Intrinsics.areEqual(value2, "0")) {
                                builder.addChannel(LIZIZ(new QzoneChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value2, ProfileManager.VERSION)) {
                                builder.addChannel(LIZIZ(new QzoneChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 113011944:
                        if (key2.equals("weibo")) {
                            if (Intrinsics.areEqual(value2, "0")) {
                                builder.addChannel(LIZIZ(new WeiboChannel(null, null, 3, null), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value2, ProfileManager.VERSION)) {
                                builder.addChannel(LIZIZ(new WeiboChannelNewStyle(0), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                }
            }
            for (Map.Entry<String, String> entry3 : panelConfig.LIZJ.entrySet()) {
                String key3 = entry3.getKey();
                final String value3 = entry3.getValue();
                if (Intrinsics.areEqual(key3, "qr_code")) {
                    final C20662215mT c20662215mT3 = panelConfig.LJI;
                    builder.addSheetAction(new C1094140eTB(bundle, panelConfig, c20662215mT3) { // from class: X.15mg
                        public final C20661215mJ b;
                        public final C20662215mT c;

                        @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int labelId() {
                            if (Intrinsics.areEqual(this.b.LIZJ.get("qr_code"), ProfileManager.VERSION)) {
                                return R.string.__res_0x7f111886;
                            }
                            return R.string.__res_0x7f1172bc;
                        }

                        @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            if (Intrinsics.areEqual(this.b.LIZJ.get("qr_code"), ProfileManager.VERSION)) {
                                if (TiktokSkinHelper.isNightMode()) {
                                    return R.drawable.__res_0x7f0811e2;
                                }
                                return R.drawable.__res_0x7f0811e1;
                            }
                            return super.iconId();
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context, SharePackage sharePackage2) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                            try {
                                new QrCodeSharePlatformAction(20, sharePackage2, this.c, this.b.LIZLLL).execute(context, sharePackage2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.sho111", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                C344170DUm.LIZJ(e.toString());
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("", 2);
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
                            this.b = panelConfig;
                            this.c = c20662215mT3;
                        }
                    });
                } else if (Intrinsics.areEqual(key3, "copy")) {
                    final C20662215mT c20662215mT4 = panelConfig.LJI;
                    builder.addSheetAction(new LinkSharePlatformAction(sharePackage, c20662215mT4) { // from class: X.15n1
                        @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            if (Intrinsics.areEqual(value3, ProfileManager.VERSION)) {
                                if (TiktokSkinHelper.isNightMode()) {
                                    return R.drawable.__res_0x7f0811df;
                                }
                                return R.drawable.__res_0x7f0811de;
                            }
                            return super.iconId();
                        }

                        @Override // com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction, com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context, SharePackage sharePackage2) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                            super.execute(context, sharePackage2);
                            C20662915ma.LIZJ(sharePackage2);
                        }
                    });
                }
            }
            builder.sharePackage(sharePackage);
            InterfaceC1087550eIY interfaceC1087550eIY2 = panelConfig.LJFF;
            if (interfaceC1087550eIY2 != null) {
                builder.imHooker(interfaceC1087550eIY2);
            }
            builder.setSchemeType(20);
            builder.channelComparator(new Comparator() { // from class: X.030R
                @Override // java.util.Comparator
                public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                    return 1;
                }
            });
            SharePanelConfig sharePanelConfigBuild = builder.build();
            if (!activity.isFinishing()) {
                ShareDependService.LIZ.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, sharePanelConfigBuild, -1));
            }
        } else {
            AbstractC1082920eB5 abstractC1082920eB52 = new AbstractC1082920eB5() { // from class: X.15mq
                @Override // X.AbstractC1082920eB5
                public final String LJ() {
                    return "default";
                }

                @Override // X.AbstractC1082920eB5
                public final int LJI() {
                    return 20;
                }
            };
            abstractC1082920eB52.LIZIZ = sharePackage;
            C1087030eHi c1087030eHi2 = new C1087030eHi();
            c1087030eHi2.LJIIZILJ = 20;
            UniversalConfigKt.injectUniversal(c1087030eHi2, activity);
            if (ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getExperimentService().LJIJI()) {
                ShareDependService.LIZ.getClass();
                ImChannel imChannelLJJJI2 = C1081320e8V.LIZ().LJJJI(sharePackage, "", -1, null);
                if ((imChannelLJJJI2 instanceof ImChannel) && imChannelLJJJI2 != null) {
                    imChannelLJJJI2.LIZ(new Callback() { // from class: X.15ml
                        @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                        public final void run(Object obj) {
                            Function1<RelationPanelData, Unit> function1 = panelConfig.LJII;
                            if (function1 != null) {
                                Intrinsics.checkNotNull(obj);
                                function1.invoke(obj);
                            }
                        }
                    });
                    C1087030eHi.LIZIZ(c1087030eHi2, imChannelLJJJI2);
                }
            }
            if (!sharePackage.getExtras().getBoolean("is_market_panel", false)) {
                for (Map.Entry<String, String> entry4 : panelConfig.LIZIZ.entrySet()) {
                    String key4 = entry4.getKey();
                    String value4 = entry4.getValue();
                    switch (key4.hashCode()) {
                        case -929929834:
                            if (key4.equals("weixin_moments")) {
                                if (Intrinsics.areEqual(value4, "0")) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new WechatMomentChannel(), sharePackage, panelConfig.LJI));
                                    break;
                                } else if (Intrinsics.areEqual(value4, ProfileManager.VERSION)) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new WechatMomentChannelNewStyle(), sharePackage, panelConfig.LJI));
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case -791575966:
                            if (key4.equals("weixin")) {
                                if (Intrinsics.areEqual(value4, "0")) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new WechatChannel(), sharePackage, panelConfig.LJI));
                                    break;
                                } else if (Intrinsics.areEqual(value4, ProfileManager.VERSION)) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new WechatChannelNewStyle(), sharePackage, panelConfig.LJI));
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 3616:
                            if (key4.equals("qq")) {
                                if (Intrinsics.areEqual(value4, "0")) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new QQChannel(), sharePackage, panelConfig.LJI));
                                    break;
                                } else if (Intrinsics.areEqual(value4, ProfileManager.VERSION)) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new QQChannelNewStyle(), sharePackage, panelConfig.LJI));
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 108102557:
                            if (key4.equals("qzone")) {
                                if (Intrinsics.areEqual(value4, "0")) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new QzoneChannel(), sharePackage, panelConfig.LJI));
                                    break;
                                } else if (Intrinsics.areEqual(value4, ProfileManager.VERSION)) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new QzoneChannelNewStyle(), sharePackage, panelConfig.LJI));
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        case 113011944:
                            if (key4.equals("weibo")) {
                                if (Intrinsics.areEqual(value4, "0")) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new WeiboChannel(null, null, 3, null), sharePackage, panelConfig.LJI));
                                    break;
                                } else if (Intrinsics.areEqual(value4, ProfileManager.VERSION)) {
                                    C1087030eHi.LIZIZ(c1087030eHi2, LIZIZ(new WeiboChannelNewStyle(0), sharePackage, panelConfig.LJI));
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                }
            }
            for (Map.Entry<String, String> entry5 : panelConfig.LIZJ.entrySet()) {
                String key5 = entry5.getKey();
                final String value5 = entry5.getValue();
                if (Intrinsics.areEqual(key5, "qr_code")) {
                    final C20662215mT c20662215mT5 = panelConfig.LJI;
                    C1087030eHi.LIZLLL(c1087030eHi2, new C1094140eTB(bundle, panelConfig, c20662215mT5) { // from class: X.15mg
                        public final C20661215mJ b;
                        public final C20662215mT c;

                        @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int labelId() {
                            if (Intrinsics.areEqual(this.b.LIZJ.get("qr_code"), ProfileManager.VERSION)) {
                                return R.string.__res_0x7f111886;
                            }
                            return R.string.__res_0x7f1172bc;
                        }

                        @Override // X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            if (Intrinsics.areEqual(this.b.LIZJ.get("qr_code"), ProfileManager.VERSION)) {
                                if (TiktokSkinHelper.isNightMode()) {
                                    return R.drawable.__res_0x7f0811e2;
                                }
                                return R.drawable.__res_0x7f0811e1;
                            }
                            return super.iconId();
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context, SharePackage sharePackage2) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                            try {
                                new QrCodeSharePlatformAction(20, sharePackage2, this.c, this.b.LIZLLL).execute(context, sharePackage2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.sho111", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                C344170DUm.LIZJ(e.toString());
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("", 2);
                            Intrinsics.checkNotNullParameter(bundle, "bundle");
                            Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
                            this.b = panelConfig;
                            this.c = c20662215mT5;
                        }
                    });
                } else if (Intrinsics.areEqual(key5, "copy")) {
                    final C20662215mT c20662215mT6 = panelConfig.LJI;
                    C1087030eHi.LIZLLL(c1087030eHi2, new LinkSharePlatformAction(sharePackage, c20662215mT6) { // from class: X.15n0
                        @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            if (Intrinsics.areEqual(value5, ProfileManager.VERSION)) {
                                if (TiktokSkinHelper.isNightMode()) {
                                    return R.drawable.__res_0x7f0811df;
                                }
                                return R.drawable.__res_0x7f0811de;
                            }
                            return super.iconId();
                        }

                        @Override // com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction, com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context, SharePackage sharePackage2) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(sharePackage2, "sharePackage");
                            super.execute(context, sharePackage2);
                            C20662915ma.LIZJ(sharePackage2);
                        }
                    });
                }
            }
            c1087030eHi2.LJIIIZ = sharePackage;
            InterfaceC1087550eIY interfaceC1087550eIY3 = panelConfig.LJFF;
            if (interfaceC1087550eIY3 != null) {
                c1087030eHi2.LJIIL = interfaceC1087550eIY3;
            }
            SharePanelModel model2 = C20663615mh.LIZ(panelConfig, c1087030eHi2.LJ(), abstractC1082920eB52);
            Intrinsics.checkNotNullParameter(model2, "model");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ShareUtilImpl.LJJJLIIL().LJJIJL(activity, model2));
        }
        String string = bundle.getString("share_monitor_name");
        if (string == null) {
            string = "";
        }
        C20663315me.LIZLLL(string);
    }
}
