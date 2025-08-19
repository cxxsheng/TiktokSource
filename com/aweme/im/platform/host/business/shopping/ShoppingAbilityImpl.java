package com.aweme.im.platform.host.business.shopping;

import X.C1027220cjF;
import X.C1027860ckH;
import X.C16BF;
import X.ComponentCallbacks2C1729540v01;
import X.InterfaceC1849290y7A;
import X.InterfaceC20666515nA;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bd.im.model.IIMContact;
import com.bytedance.android.ec.live.api.commerce.ISendCoupon;
import com.bytedance.android.ec.live.api.commerce.LiveECCommerce;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBConversationUnreadResult;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecomcs.service.api.csb.IEcomcsCSBBoxSyncApi;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class ShoppingAbilityImpl implements InterfaceC1849290y7A {
    public static final ShoppingAbilityImpl LIZ = new ShoppingAbilityImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(2));

    @Override // X.InterfaceC1849290y7A
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIJ() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIJI() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIL() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJ() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJI() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJII() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC1849290y7A
    public final boolean LJ() {
        return C1027220cjF.LIZIZ().getShareService().LJ();
    }

    @Override // X.InterfaceC1849290y7A
    public final boolean LJFF() {
        return C1027220cjF.LIZIZ().getShareService().LJFF();
    }

    @Override // X.InterfaceC1849290y7A
    public final boolean LJIIJ() {
        return C1027220cjF.LIZIZ().getShareService().LJIIJ();
    }

    @Override // X.InterfaceC1849290y7A
    public final boolean isLiveRoomCartShow() {
        return C1027220cjF.LIZIZ().isLiveRoomCartShow();
    }

    @Override // X.InterfaceC1849290y7A
    public final String LJII(Aweme aweme) {
        return C1027220cjF.LIZIZ().getShareEventDataService().LJII(aweme);
    }

    @Override // X.InterfaceC1849290y7A
    public final String LJIIJJI(Aweme aweme) {
        return C1027220cjF.LIZIZ().getShareEventDataService().LJIIJJI(aweme);
    }

    @Override // X.InterfaceC1849290y7A
    public final Object onReceiveMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return C1027220cjF.LIZIZ().onReceiveMessage(message);
    }

    @Override // X.InterfaceC1849290y7A
    public final CSBConversationUnreadResult LJIIL(CSBConversationModel conv) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        return ((IEcomcsCSBBoxSyncApi) LIZIZ.getValue()).LJIIL(conv);
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIJJLI(String event, Message message, ShareAwemeContent shareAwemeContent) {
        String itemId;
        Aweme awemeLIZ;
        String authorUid;
        String aid;
        Integer numValueOf;
        String str;
        String promotionId;
        SimplePromotion promotion;
        SimplePromotion promotion2;
        ShareAwemeContent.ContentAnchorInfo.AnchorCommerceInfo commerceInfo;
        int conversationType;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (shareAwemeContent != null && (itemId = shareAwemeContent.getItemId()) != null) {
            if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                awemeLIZ = ComponentCallbacks2C1729540v01.a.LIZ(itemId);
            } else {
                awemeLIZ = AwemePreloadMemoryCacheModel.a.LIZ(itemId);
            }
            ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
            C1027860ckH c1027860ckH = new C1027860ckH();
            Long lValueOf2 = null;
            try {
                InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                String ecomShareTrackParams = shareAwemeContent.getEcomShareTrackParams();
                if (message != null) {
                    conversationType = message.getConversationType();
                    lValueOf = Long.valueOf(message.getSender());
                } else {
                    conversationType = IMEnum.ConversationType.SINGLE_CHAT;
                    lValueOf = null;
                }
                String strLJJIFFI = shareService.LJJIFFI(conversationType, ecomShareTrackParams, "product_detail", lValueOf);
                if (strLJJIFFI != null) {
                    JSONObject jSONObject = new JSONObject(strLJJIFFI);
                    HashMap map = new HashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.equals(next, "enter_from")) {
                                map.put(next, jSONObject.optString(next));
                            }
                        }
                    }
                    c1027860ckH.LIZIZ = map;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.aw.i.pla.hos.bu.sh.sho92", "lcom7eve1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (awemeLIZ != null) {
                authorUid = awemeLIZ.getAuthorUid();
            } else {
                authorUid = null;
            }
            c1027860ckH.LJI = authorUid;
            if (awemeLIZ != null) {
                aid = awemeLIZ.getAid();
            } else {
                aid = null;
            }
            c1027860ckH.LJFF = aid;
            if (awemeLIZ != null) {
                numValueOf = Integer.valueOf(awemeLIZ.getFollowStatus());
            } else {
                numValueOf = null;
            }
            c1027860ckH.LJIILLIIL = numValueOf;
            ShareAwemeContent.ContentAnchorInfo anchorInfo = shareAwemeContent.getAnchorInfo();
            if (anchorInfo != null && (commerceInfo = anchorInfo.getCommerceInfo()) != null) {
                str = commerceInfo.productId;
            } else {
                str = null;
            }
            c1027860ckH.LJJII = str;
            if (awemeLIZ != null && (promotion2 = awemeLIZ.getPromotion()) != null) {
                promotionId = promotion2.getPromotionId();
            } else {
                promotionId = null;
            }
            c1027860ckH.LJIIJJI = promotionId;
            if (awemeLIZ != null && (promotion = awemeLIZ.getPromotion()) != null) {
                lValueOf2 = Long.valueOf(promotion.getPromotionSource());
            }
            c1027860ckH.LJIIL = lValueOf2;
            c1027860ckH.LJJIIJ = "chat_video_product_cart_tag";
            c1027860ckH.LJ = "chat";
            iCommerceServiceLIZIZ.logCommerceEvents(event, c1027860ckH);
        }
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIILL(Context context, String str, Map<String, String> extraData, final C16BF callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LiveECCommerce.getCommerceInstanceWithReflect().showSendCouponDialog(context, str, extraData, new ISendCoupon() { // from class: X.16BE
            @Override // com.bytedance.android.ec.live.api.commerce.ISendCoupon
            public final void onCanceled() {
                callback.onCanceled();
            }

            @Override // com.bytedance.android.ec.live.api.commerce.ISendCoupon
            public final void onSendCouponResult(JSONObject result, boolean z) {
                Intrinsics.checkNotNullParameter(result, "result");
                callback.onSendCouponResult(result, z);
            }
        });
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJIII(IIMContact imList, String str, String shareItemType, String str2) {
        Intrinsics.checkNotNullParameter(shareItemType, "shareItemType");
        Intrinsics.checkNotNullParameter(imList, "imList");
        C1027220cjF.LIZIZ().getShareService().LIZIZ((IMContact) imList, str, shareItemType, str2);
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJJIIZ(int i, String str, String shareContentType, String conversationId) {
        Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1027220cjF.LIZIZ().getShareService().LJIJJLI(i, str, shareContentType, null, conversationId);
    }

    @Override // X.InterfaceC1849290y7A
    public final String LJIILIIL(Schema schema, String url, String shareObject, String command) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        Intrinsics.checkNotNullParameter(command, "command");
        return C1027220cjF.LIZIZ().getShareService().LJIILIIL(schema, url, shareObject, command);
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJI(int i, String str, String shareContentType, String str2, String conversationId) {
        Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1027220cjF.LIZIZ().getShareService().LJI(i, str, shareContentType, str2, conversationId);
    }

    @Override // X.InterfaceC1849290y7A
    public final String LJIIIZ(int i, Long l, String url, String str, String shareContentType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
        return C1027220cjF.LIZIZ().getShareService().LJIIIZ(i, l, url, str, shareContentType);
    }

    @Override // X.InterfaceC1849290y7A
    public final String LJJIIJ(int i, String str, String shareContentType, String str2, Long l) {
        Intrinsics.checkNotNullParameter(shareContentType, "shareContentType");
        return C1027220cjF.LIZIZ().getShareService().LJJIFFI(i, str, shareContentType, l);
    }

    @Override // X.InterfaceC1849290y7A
    public final void LJIIIIZZ(String str, String shareItemType, String shareType, String shareObject, String str2, List<? extends IIMContact> list) {
        Intrinsics.checkNotNullParameter(shareItemType, "shareItemType");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intrinsics.checkNotNullParameter(shareObject, "shareObject");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(str, shareItemType, shareType, shareObject, str2, list);
    }
}
