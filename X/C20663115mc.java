package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QQChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QzoneChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatMomentChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WeiboChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityCommandParams;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityPosterPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivitySharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.share.action.GoodReportAction;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareDependService;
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
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20663115mc {
    public static final /* synthetic */ int LIZ = 0;

    public static CommandSharePlatformChannel LIZIZ(IntentChannel intentChannel, EcomActivitySharePackage ecomActivitySharePackage, C20662215mT c20662215mT) {
        return new CommandSharePlatformChannel(60, ecomActivitySharePackage, intentChannel, c20662215mT, EcomActivityCommandParams.INSTANCE);
    }

    public static void LIZJ(Bundle bundle, String key, String str) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null && str.length() != 0) {
            bundle.putString(key, str);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.app.Activity, java.lang.String, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r7v2 */
    public static void LIZ(Activity activity, final C20661215mJ panelConfig, final Bundle bundle, final EcomActivitySharePackage sharePackage) {
        SharePanelModel sharePanelModel;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        AbstractC1082920eB5 abstractC1082920eB5 = new AbstractC1082920eB5() { // from class: X.15mp
            @Override // X.AbstractC1082920eB5
            public final String LJ() {
                return "default";
            }

            @Override // X.AbstractC1082920eB5
            public final int LJI() {
                return 60;
            }
        };
        abstractC1082920eB5.LIZIZ = sharePackage;
        C1087030eHi c1087030eHi = new C1087030eHi();
        UniversalConfigKt.injectUniversal(c1087030eHi, activity);
        ShareDependService.LIZ.getClass();
        ?? r7 = 0;
        ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(sharePackage, "", -1, null);
        if ((imChannelLJJJI instanceof ImChannel) && imChannelLJJJI != null) {
            imChannelLJJJI.LIZ(new Callback() { // from class: X.15mk
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    Function1<RelationPanelData, Unit> function1 = panelConfig.LJII;
                    if (function1 != null) {
                        Intrinsics.checkNotNull(obj);
                        function1.invoke(obj);
                    }
                }
            });
            C1087030eHi.LIZIZ(c1087030eHi, imChannelLJJJI);
        }
        if (!sharePackage.getExtras().getBoolean("is_market_panel", false)) {
            for (Map.Entry<String, String> entry : panelConfig.LIZIZ.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                switch (key.hashCode()) {
                    case -929929834:
                        if (key.equals("weixin_moments")) {
                            if (Intrinsics.areEqual(value, "0")) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new WechatMomentChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value, ProfileManager.VERSION)) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new WechatMomentChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case -791575966:
                        if (key.equals("weixin")) {
                            if (Intrinsics.areEqual(value, "0")) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new WechatChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value, ProfileManager.VERSION)) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new WechatChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 3616:
                        if (key.equals("qq")) {
                            if (Intrinsics.areEqual(value, "0")) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new QQChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value, ProfileManager.VERSION)) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new QQChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 108102557:
                        if (key.equals("qzone")) {
                            if (Intrinsics.areEqual(value, "0")) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new QzoneChannel(), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value, ProfileManager.VERSION)) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new QzoneChannelNewStyle(), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 113011944:
                        if (key.equals("weibo")) {
                            if (Intrinsics.areEqual(value, "0")) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new WeiboChannel(r7, r7, 3, r7), sharePackage, panelConfig.LJI));
                                break;
                            } else if (Intrinsics.areEqual(value, ProfileManager.VERSION)) {
                                C1087030eHi.LIZIZ(c1087030eHi, LIZIZ(new WeiboChannelNewStyle(0), sharePackage, panelConfig.LJI));
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                }
                r7 = 0;
            }
        }
        for (Map.Entry<String, String> entry2 : panelConfig.LIZJ.entrySet()) {
            String key2 = entry2.getKey();
            final String value2 = entry2.getValue();
            int iHashCode = key2.hashCode();
            if (iHashCode != -246938392) {
                if (iHashCode != 3059573) {
                    if (iHashCode == 563217739 && key2.equals("qr_code")) {
                        final C20662215mT c20662215mT = panelConfig.LJI;
                        C1087030eHi.LIZLLL(c1087030eHi, new C1094140eTB(bundle, panelConfig, c20662215mT) { // from class: X.15mf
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
                                    new QrCodeSharePlatformAction(60, sharePackage2, this.c, this.b.LIZLLL).execute(context, sharePackage2);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.eco37", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                    C344170DUm.LIZJ(e.toString());
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("", 2);
                                Intrinsics.checkNotNullParameter(bundle, "bundle");
                                Intrinsics.checkNotNullParameter(panelConfig, "panelConfig");
                                this.b = panelConfig;
                                this.c = c20662215mT;
                            }
                        });
                    }
                } else if (key2.equals("copy")) {
                    final C20662215mT c20662215mT2 = panelConfig.LJI;
                    C1087030eHi.LIZLLL(c1087030eHi, new LinkSharePlatformAction(sharePackage, c20662215mT2) { // from class: X.15mz
                        @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            if (Intrinsics.areEqual(value2, ProfileManager.VERSION)) {
                                if (TiktokSkinHelper.isNightMode()) {
                                    return R.drawable.__res_0x7f0811df;
                                }
                                return R.drawable.__res_0x7f0811de;
                            }
                            return super.iconId();
                        }
                    });
                }
            } else if (key2.equals("report_good")) {
                C1087030eHi.LIZLLL(c1087030eHi, new GoodReportAction());
            }
        }
        c1087030eHi.LJIIIZ = sharePackage;
        InterfaceC1087550eIY interfaceC1087550eIY = panelConfig.LJFF;
        if (interfaceC1087550eIY != null) {
            c1087030eHi.LJIIL = interfaceC1087550eIY;
        }
        C1086920eHX config = c1087030eHi.LJ();
        Intrinsics.checkNotNullParameter(config, "config");
        SharePanelModel sharePanelModelLJIIIIZZ = ShareUtilImpl.LJJJLIIL().LJIIIIZZ(config);
        if (panelConfig.LJ.LIZ) {
            C20663815mj c20663815mj = new C20663815mj();
            c20663815mj.LJIIL(sharePanelModelLJIIIIZZ);
            C20662415mV c20662415mV = panelConfig.LJ;
            if (c20662415mV.LIZIZ) {
                sharePanelModel = new SharePanelModel() { // from class: X.15mX
                    @Override // X.C1069070dok
                    public final boolean LIZLLL() {
                        return false;
                    }

                    {
                        new EcomActivityPosterPresenter();
                    }

                    @Override // X.C1069070dok
                    public final C1069070dok LIZJ(C1069070dok item, int i) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        super.LIZJ(item, i);
                        return this;
                    }
                };
            } else {
                sharePanelModel = c20662415mV.LIZJ;
            }
            c20663815mj.LJIILIIL(sharePanelModel);
            sharePanelModelLJIIIIZZ = c20663815mj;
        }
        sharePanelModelLJIIIIZZ.getClass();
        sharePanelModelLJIIIIZZ.n = config;
        sharePanelModelLJIIIIZZ.l = abstractC1082920eB5;
        ShareUtilImpl.LJJJLIIL().LJJIJL(activity, sharePanelModelLJIIIIZZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(ShareUtilImpl.LJJJLIIL().LJJIJL(activity, sharePanelModelLJIIIIZZ));
    }
}
