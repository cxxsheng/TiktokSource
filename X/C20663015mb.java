package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.model.GoodShareParam;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.share.GoodV3WindowSharePackage;
import com.ss.android.ugc.aweme.commerce.sdk.share.channel.GoodV3WindowCommandParams;
import com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.ShopShareQrCodeV2Params;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.CommonSharePanel;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20663015mb {
    public static CommandSharePlatformChannel LIZIZ(GoodV3WindowSharePackage sharePackage, IntentChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new CommandSharePlatformChannel(38, sharePackage, channel, (C20662215mT) null, GoodV3WindowCommandParams.INSTANCE);
    }

    public static GoodV3WindowSharePackage LIZ(String shopId, ECUrlModel eCUrlModel, String secShopId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("good_window_v3");
        GoodV3WindowSharePackage goodV3WindowSharePackage = new GoodV3WindowSharePackage(builder);
        Bundle extras = goodV3WindowSharePackage.getExtras();
        extras.putString("schema_type", "38");
        extras.putString("panel_name", "share_3row_panel");
        extras.putString("sec_shop_id", secShopId);
        extras.putString("shop_id", shopId);
        extras.putString("name", str);
        extras.putString("enter_from", "store_page");
        extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("msgType", str2), TuplesKt.to("msgContent", C1027390cjW.LJ(str3))))));
        if (eCUrlModel == null) {
            eCUrlModel = null;
        }
        UrlModel urlModelLIZ = C1894470zI2.LIZ(eCUrlModel);
        if (urlModelLIZ != null) {
            extras.putSerializable("video_cover", urlModelLIZ);
        }
        String strLIZLLL = C1027220cjF.LIZIZ().getShareService().LIZLLL(new GoodShareParam(null, shopId), "click", "store_page");
        if (strLIZLLL != null) {
            goodV3WindowSharePackage.getExtras().putString("ecom_share_track_params", strLIZLLL);
        }
        return goodV3WindowSharePackage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.15mT, com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeClickParamsGroup] */
    public static void LIZJ(boolean z, boolean z2, Activity context, View view, String shopId, String secShopId, ECUrlModel eCUrlModel, String str, String str2, String str3, ECShopShareQrCodeInfo eCShopShareQrCodeInfo, C601320NbT c601320NbT) {
        JSONObject json;
        JSONObject json2;
        List<C617710O4o> list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        Intrinsics.checkNotNullParameter(view, "view");
        if (z) {
            GoodV3WindowSharePackage goodV3WindowSharePackageLIZ = LIZ(shopId, eCUrlModel, secShopId, str, str2, str3);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = 0;
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = 0;
            CommonSharePanel.Builder builder = new CommonSharePanel.Builder(context, goodV3WindowSharePackageLIZ, C1087670eIk.LIZ(null, null, -1));
            builder.setSchemaType(38);
            if (z2) {
                builder.LIZ(new AdapterChannelModel(new QrCodeSharePlatformAction(38, goodV3WindowSharePackageLIZ, null, new ShopShareQrCodeV2Params(eCShopShareQrCodeInfo))));
            } else {
                builder.LIZ(new AdapterChannelModel(new QrCodeSharePlatformAction(38, goodV3WindowSharePackageLIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, 12)));
            }
            ShareDependService.LIZ.getClass();
            ImChannel imChannelLJJJI = C1081320e8V.LIZ().LJJJI(goodV3WindowSharePackageLIZ, "shop", -1, null);
            if (imChannelLJJJI != null) {
                builder.LIZIZ(imChannelLJJJI);
            }
            C20663015mb c20663015mb = GoodV3WindowSharePackage.a;
            WechatChannel wechatChannel = new WechatChannel();
            c20663015mb.getClass();
            builder.LIZIZ(LIZIZ(goodV3WindowSharePackageLIZ, wechatChannel));
            builder.LIZIZ(LIZIZ(goodV3WindowSharePackageLIZ, new WechatMomentChannel()));
            builder.LIZIZ(LIZIZ(goodV3WindowSharePackageLIZ, new QQChannel()));
            builder.LIZIZ(LIZIZ(goodV3WindowSharePackageLIZ, new QzoneChannel()));
            builder.LIZIZ(LIZIZ(goodV3WindowSharePackageLIZ, new WeiboChannel(builder.LIZ, null, 2, null)));
            if (c601320NbT != null && (list = c601320NbT.LIZ) != null) {
                for (C617710O4o c617710O4o : list) {
                    final int i = c617710O4o.LIZIZ;
                    final String str4 = c617710O4o.LIZJ;
                    final String str5 = c617710O4o.LIZLLL;
                    final Function0<Unit> function0 = c617710O4o.LIZ;
                    builder.LIZLLL(new SheetAction(i, str4, str5, function0) { // from class: X.0MPF
                        public final int a;
                        public final String b;
                        public final String c;
                        public final Function0<Unit> d;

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
                        public final int labelId() {
                            return 0;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int iconId() {
                            return this.a;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final String key() {
                            return this.b;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final String labelText() {
                            return this.c;
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final int thinIconId() {
                            return iconId();
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void setLabel(TextView textView) {
                            C0M60.LIZ(this, textView);
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void onFirstVisibleToUser(Context context2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void onIconViewAttachedToWindow(ImageView iconView) {
                            Intrinsics.checkNotNullParameter(iconView, "iconView");
                        }

                        @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                        public final void execute(Context context2, SharePackage sharePackage) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                            Function0<Unit> function02 = this.d;
                            if (function02 != null) {
                                function02.invoke();
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(str4, "key");
                            Intrinsics.checkNotNullParameter(str5, "label");
                            this.a = i;
                            this.b = str4;
                            this.c = str5;
                            this.d = function0;
                        }
                    });
                }
            }
            BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(view), 20, false);
            InterfaceC1028550clO shareBeforeShareService = C1027220cjF.LIZIZ().getShareBeforeShareService();
            Bundle bundle = new Bundle();
            bundle.putString("item_id", goodV3WindowSharePackageLIZ.getExtras().getString("shop_id"));
            bundle.putString(Scene.SCENE_SERVICE, "shop");
            bundle.putInt("request_page", 2);
            bundle.putInt("item_type", 6);
            if (bcmChainByFinder != null && (json2 = bcmChainByFinder.toJSON()) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json2);
            }
            bundle.putString("bcm_chain", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            shareBeforeShareService.LIZ("shop", bundle, goodV3WindowSharePackageLIZ, new ALambdaS925S0100000_41(builder, 31));
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        GoodV3WindowSharePackage goodV3WindowSharePackageLIZ2 = LIZ(shopId, eCUrlModel, secShopId, str, str2, str3);
        BcmRawChain bcmChainByFinder2 = BtmSDK.INSTANCE.getBcmChainByFinder(PageFinder.via(view), 20, false);
        InterfaceC1028550clO shareBeforeShareService2 = C1027220cjF.LIZIZ().getShareBeforeShareService();
        Bundle bundle2 = new Bundle();
        bundle2.putString("item_id", goodV3WindowSharePackageLIZ2.getExtras().getString("shop_id"));
        bundle2.putString(Scene.SCENE_SERVICE, "shop");
        bundle2.putInt("request_page", 2);
        bundle2.putInt("item_type", 6);
        if (bcmChainByFinder2 != null && (json = bcmChainByFinder2.toJSON()) != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
        }
        bundle2.putString("bcm_chain", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        shareBeforeShareService2.LIZ("shop", bundle2, goodV3WindowSharePackageLIZ2, new ALambdaS515S0200000_42(goodV3WindowSharePackageLIZ2, context, 42));
    }
}
