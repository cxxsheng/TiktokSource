package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtension;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.share.PoiSharePackage;
import com.ss.android.ugc.aweme.poi.share.qrcode.PoiShareQrCodeParams;
import com.ss.android.ugc.aweme.poi.share.shareParams.PoiCommandParams;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.BaseCopyAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15qS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20686915qS {
    public static String LIZIZ(PoiStruct poiStruct) {
        Object objCreateFailure;
        String lifeShareExt;
        try {
            ShareInfo shareInfo = poiStruct.shareInfo;
            if (shareInfo == null || (lifeShareExt = shareInfo.getLifeShareExt()) == null) {
                lifeShareExt = "{}";
            }
            objCreateFailure = new JSONObject(lifeShareExt);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.sha.poi19", "glifshid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("life_share_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public static CommandSharePlatformChannel LIZ(IntentChannel intentChannel, PoiSharePackage poiSharePackage) {
        return new CommandSharePlatformChannel(7, poiSharePackage, intentChannel, (C20662215mT) null, PoiCommandParams.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036 A[PHI: r1
      0x0036: PHI (r1v12 java.lang.String) = (r1v2 java.lang.String), (r1v13 java.lang.String) binds: [B:10:0x0034, B:8:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[PHI: r1
      0x003a: PHI (r1v11 java.lang.String) = (r1v2 java.lang.String), (r1v12 java.lang.String) binds: [B:10:0x0034, B:12:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.poi.share.PoiSharePackage LIZJ(android.content.Context r22, com.ss.android.ugc.aweme.poi.model.PoiStruct r23, com.ss.android.ugc.aweme.poi.model.PoiExtension r24, java.lang.String r25, com.ss.android.ugc.aweme.poi.model.PoiBundle r26, org.json.JSONObject r27) {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20686915qS.LIZJ(android.content.Context, com.ss.android.ugc.aweme.poi.model.PoiStruct, com.ss.android.ugc.aweme.poi.model.PoiExtension, java.lang.String, com.ss.android.ugc.aweme.poi.model.PoiBundle, org.json.JSONObject):com.ss.android.ugc.aweme.poi.share.PoiSharePackage");
    }

    @JvmStatic
    public static void LIZLLL(Activity activity, final PoiStruct poiStruct, final PoiBundle poiBundle, PoiExtension poiExtension, boolean z, JSONObject jSONObject, ITipParams iTipParams) {
        final String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        if (poiStruct.shareInfo == null) {
            return;
        }
        if (z) {
            str = "poi_modal_view";
        } else {
            str = "poi_page";
        }
        final PoiSharePackage poiSharePackageLIZJ = LIZJ(activity, poiStruct, poiExtension, str, poiBundle, jSONObject);
        SharePanelConfig.Builder builder = new SharePanelConfig.Builder();
        ShareDependService.LIZ.getClass();
        C20664215mn.LIZ(builder, C1081320e8V.LIZ().LJJJI(poiSharePackageLIZJ, "", -1, null));
        ShareProxyService.shareService().injectUniversalConfig(builder, activity, true);
        builder.addChannel(LIZ(new WechatMomentChannel(), poiSharePackageLIZJ));
        builder.addChannel(LIZ(new WechatChannel(), poiSharePackageLIZJ));
        builder.addChannel(LIZ(new QQChannel(), poiSharePackageLIZJ));
        builder.addChannel(LIZ(new QzoneChannel(), poiSharePackageLIZJ));
        builder.addChannel(LIZ(new WeiboChannel(activity, null, 2, null), poiSharePackageLIZJ));
        builder.addSheetAction(new BaseCopyAction(poiSharePackageLIZJ, poiStruct, poiBundle) { // from class: X.15l9
            public final PoiStruct c;
            public final PoiBundle d;

            @Override // com.ss.android.ugc.aweme.share.action.BaseCopyAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
            public final void execute(Context context, SharePackage sharePackage) {
                String str2;
                String productType;
                Activity activity2;
                String productBizline;
                String str3;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                super.execute(context, sharePackage);
                HashMap map = new HashMap();
                String str4 = "poi_page";
                map.put("enter_from", "poi_page");
                PoiBundle poiBundle2 = this.d;
                if (poiBundle2 != null && (str3 = poiBundle2.from) != null) {
                    str4 = str3;
                }
                map.put("previous_page", str4);
                String str5 = this.c.poiId;
                String str6 = "";
                if (str5 == null) {
                    str5 = "";
                }
                map.put("poi_id", str5);
                map.put("platform", "copy");
                map.put("share_mode", "normal_share");
                map.put("poi_backend_type", this.c.getBackendTypeCode());
                if (C160M.LIZIZ(this.c)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                map.put("poi_device_samecity", str2);
                PoiExtJsonStruct poiExtJsonStruct = this.c.poiJsonStruct;
                if (poiExtJsonStruct == null || (productType = poiExtJsonStruct.getProductType()) == null) {
                    productType = "";
                }
                map.put("product_type", productType);
                PoiExtJsonStruct poiExtJsonStruct2 = this.c.poiJsonStruct;
                if (poiExtJsonStruct2 != null && (productBizline = poiExtJsonStruct2.getProductBizline()) != null) {
                    str6 = productBizline;
                }
                map.put("product_bizline", str6);
                String lifeShareExt = null;
                if (context instanceof Activity) {
                    activity2 = (Activity) context;
                } else {
                    activity2 = null;
                }
                Map mapLJIJI = PoiMobUtils.LJIJI(activity2, this.d, "share_poi");
                if (mapLJIJI != null) {
                    map.putAll(mapLJIJI);
                }
                String string = sharePackage.getExtras().getString("life_share_ext");
                if (string == null) {
                    ShareInfo shareInfo = this.c.shareInfo;
                    if (shareInfo != null) {
                        lifeShareExt = shareInfo.getLifeShareExt();
                    }
                } else {
                    lifeShareExt = string;
                }
                map.putAll(PoiMobUtils.LJIIZILJ(lifeShareExt));
                map.putAll(PoiMobUtils.LJIIJJI(sharePackage));
                C1002310c54.LIZJ("share_poi", map);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(7, "", true);
                Intrinsics.checkNotNullParameter(poiSharePackageLIZJ, "sharePackage");
                Intrinsics.checkNotNullParameter(poiStruct, "poi");
                this.c = poiStruct;
                this.d = poiBundle;
            }
        });
        builder.addSheetAction(new QrCodeSharePlatformAction(7, poiSharePackageLIZJ, null, PoiShareQrCodeParams.INSTANCE));
        builder.sharePackage(poiSharePackageLIZJ);
        builder.setSchemeType(7);
        builder.setTipsParams(iTipParams);
        builder.setBottomOfTitleViewTag(SharePanelBottomOfTitleViewTag.LIFE_SERVICE);
        builder.listener(new C1094410eTc() { // from class: X.0eTf
            @Override // X.C1094410eTc, X.InterfaceC1093650eSO
            public final void LIZLLL(SheetAction action, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                Intrinsics.checkNotNullParameter(context, "context");
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("share_poi_page");
                mobClickObtain.setLabelName(action.key());
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                eventJsonBuilder.addValuePair("poi_id", poiStruct.poiId);
                eventJsonBuilder.addValuePair("enter_from", str);
                mobClickObtain.setJsonObject(eventJsonBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
            }

            @Override // X.C1094410eTc, X.InterfaceC1093660eSP
            public final void LIZJ(InterfaceC1094210eTI channel, boolean z2, SharePackage sharePackage, Context context) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                Intrinsics.checkNotNullParameter(context, "context");
                MobClick mobClickObtain = MobClick.obtain();
                mobClickObtain.setEventName("share_poi_page");
                mobClickObtain.setLabelName(channel.key());
                EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
                eventJsonBuilder.addValuePair("poi_id", poiStruct.poiId);
                eventJsonBuilder.addValuePair("enter_from", str);
                mobClickObtain.setJsonObject(eventJsonBuilder.build());
                MobClickHelper.onEvent(mobClickObtain);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(activity, builder.build(), R.style.__res_0x7f120718));
    }
}
