package X;

import X.C1081320e8V;
import X.C20658215lp;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.model.GoodShareParam;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.share.GoodWindowSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.share.channel.GoodWindowCommandParams;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20658215lp {
    public static CommandSharePlatformChannel LIZ(IntentChannel channel, GoodWindowSharePackage sharePackage, String uid, String secShopId) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        return new CommandSharePlatformChannel(21, sharePackage, channel, (C20662215mT) null, GoodWindowCommandParams.INSTANCE);
    }

    public static void LIZIZ(final Activity context, View view, final String uid, final String secUid, ECUrlModel eCUrlModel, final String str) {
        JSONObject json;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(view, "view");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("good_window");
        final GoodWindowSharePackage goodWindowSharePackage = new GoodWindowSharePackage(builder);
        Bundle extras = goodWindowSharePackage.getExtras();
        extras.putString("schema_type", "21");
        extras.putString("panel_name", "share_3row_panel");
        extras.putString("user_id", uid);
        extras.putString("sec_user_id", secUid);
        extras.putString("name", str);
        extras.putString("enter_from", "store_page");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (eCUrlModel == null) {
            eCUrlModel = null;
        }
        UrlModel urlModelLIZ = C1894470zI2.LIZ(eCUrlModel);
        if (urlModelLIZ != null) {
            extras.putSerializable("video_cover", urlModelLIZ);
        }
        String strLIZLLL = C1027220cjF.LIZIZ().getShareService().LIZLLL(new GoodShareParam(uid, null), "click", "store_page");
        if (strLIZLLL != null) {
            goodWindowSharePackage.getExtras().putString("ecom_share_track_params", strLIZLLL);
        }
        BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(view), 20, false);
        InterfaceC1028550clO shareBeforeShareService = C1027220cjF.LIZIZ().getShareBeforeShareService();
        Bundle bundle = new Bundle();
        bundle.putString("item_id", goodWindowSharePackage.getExtras().getString("user_id"));
        bundle.putString(Scene.SCENE_SERVICE, "show_case");
        bundle.putInt("request_page", 4);
        bundle.putInt("item_type", 5);
        if (bcmChainByFinder != null && (json = bcmChainByFinder.toJSON()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        }
        bundle.putString("bcm_chain", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        shareBeforeShareService.LIZ("showcase", bundle, goodWindowSharePackage, new Function1<SharePackage, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.share.GoodWindowSharePackage$Companion$shareGoodWindow$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SharePackage sharePackage) {
                SharePackage it = sharePackage;
                Intrinsics.checkNotNullParameter(it, "it");
                SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
                ShareProxyService.shareService().injectUniversalConfig(builder2, context, true);
                C20658215lp c20658215lp = GoodWindowSharePackage.a;
                WechatMomentChannel wechatMomentChannel = new WechatMomentChannel();
                GoodWindowSharePackage goodWindowSharePackage2 = goodWindowSharePackage;
                String str2 = uid;
                String str3 = secUid;
                c20658215lp.getClass();
                builder2.addChannel(C20658215lp.LIZ(wechatMomentChannel, goodWindowSharePackage2, str2, str3));
                builder2.addChannel(C20658215lp.LIZ(new WechatChannel(), goodWindowSharePackage, uid, secUid));
                builder2.addChannel(C20658215lp.LIZ(new QQChannel(), goodWindowSharePackage, uid, secUid));
                builder2.addChannel(C20658215lp.LIZ(new QzoneChannel(), goodWindowSharePackage, uid, secUid));
                builder2.addChannel(C20658215lp.LIZ(new WeiboChannel(context, null, 2, null), goodWindowSharePackage, uid, secUid));
                builder2.sharePackage(goodWindowSharePackage);
                builder2.supportIm(true);
                builder2.setSchemeType(21);
                builder2.addSheetAction(new QrCodeSharePlatformAction(21, goodWindowSharePackage, null, 0 == true ? 1 : 0, 12));
                ShareDependService.LIZ.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C1081320e8V.LIZ().LJIIIIZZ(context, builder2.build(), -1));
                return Unit.INSTANCE;
            }
        });
    }
}
