package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.CouponDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ProductDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShopDetail;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0MdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577080MdT extends BasicViewHolder<C573440MUh> {
    public RemoteImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public DmtTextView Q4;
    public DmtTextView R4;
    public LinearLayout S4;
    public Message T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void B3() {
        ShareFansCouponContent shareFansCouponContent;
        String productId;
        String shopId;
        String str;
        String str2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId());
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof ShareFansCouponContent) && (shareFansCouponContent = (ShareFansCouponContent) baseContent) != null) {
            ProductDetail productDetail = shareFansCouponContent.getProductDetail();
            String strLJJJLZIJ = "";
            if (productDetail == null || (productId = productDetail.getProductId()) == null) {
                productId = "";
            }
            ShopDetail shopDetail = shareFansCouponContent.getShopDetail();
            if (shopDetail == null || (shopId = shopDetail.getShopId()) == null) {
                shopId = "";
            }
            String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
            String couponMetaId = shareFansCouponContent.getCouponMetaId();
            if (couponMetaId == null) {
                couponMetaId = "";
            }
            String conversationId = Z2().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            if (conversationLJII != null && conversationLJII.isSingleChat()) {
                str = "private";
            } else {
                str = "group";
            }
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
            }
            String strValueOf = String.valueOf(C1729600v07.LIZ(Z2()));
            if (C577110MdW.LIZ(shareFansCouponContent.getCouponType())) {
                str2 = "product";
            } else {
                str2 = "shop";
            }
            C1848800y6N.LJJJJ(Z2().getMsgType(), shareFansCouponContent.getType(), "fansgroup_coupon_show", productId, shopId, strLJJJJZ, couponMetaId, conversationId, str, strLJJJLZIJ, "chat", strValueOf, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.M4 = (RemoteImageView) H2(R.id.icon_iv);
        this.N4 = (DmtTextView) H2(R.id.alk);
        this.O4 = (DmtTextView) H2(R.id.vz6);
        this.P4 = (DmtTextView) H2(R.id.fw7);
        this.R4 = (DmtTextView) H2(R.id.s0);
        this.Q4 = (DmtTextView) H2(R.id._0jb_res_0x7f0aacdf);
        this.S4 = (LinearLayout) H2(R.id.content_layout);
        if (this.g2) {
            DmtTextView dmtTextView = this.R4;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
            IMViewExtKt.LJIIIIZZ(this.S4, UExKt.LIZIZ(16));
        }
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 134));
        }
        DmtTextView dmtTextView2 = this.R4;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, new ACListenerS50S0100000_13(this, 135));
        }
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C577080MdT(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void o4(Message message) {
        if (message != null && !this.u2) {
            IMViewExtKt.LJIIIIZZ(this.S4, UExKt.LIZIZ(60));
            C577120MdX c577120MdX = C577120MdX.LIZ;
            DmtTextView dmtTextView = this.R4;
            Integer numValueOf = Integer.valueOf(C1729600v07.LIZ(message));
            c577120MdX.getClass();
            C577120MdX.LIZIZ(dmtTextView, numValueOf);
            return;
        }
        DmtTextView dmtTextView2 = this.R4;
        if (dmtTextView2 != null) {
            dmtTextView2.setVisibility(8);
        }
        IMViewExtKt.LJIIIIZZ(this.S4, UExKt.LIZIZ(16));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Context context;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.O4;
        if (dmtTextView != null) {
            Context context2 = dmtTextView.getContext();
            if (context2 == null) {
                context2 = this.itemView.getContext();
            }
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.P4;
        if (dmtTextView2 != null) {
            Context context3 = dmtTextView2.getContext();
            if (context3 == null) {
                context3 = this.itemView.getContext();
            }
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, c0mysLIZ.LJIIL));
        }
        DmtTextView dmtTextView3 = this.Q4;
        if (dmtTextView3 != null) {
            DmtTextView dmtTextView4 = this.P4;
            if (dmtTextView4 == null || (context = dmtTextView4.getContext()) == null) {
                context = this.itemView.getContext();
            }
            dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, c0mysLIZ.LJIIL));
        }
    }

    @Subscribe
    public final void onCouponStatusUpdate(C577090MdU event) {
        ShareFansCouponContent shareFansCouponContent;
        Map<String, String> localExt;
        Intrinsics.checkNotNullParameter(event, "event");
        CouponDetail[] couponDetailArr = event.LIZ;
        if (couponDetailArr == null) {
            return;
        }
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof ShareFansCouponContent) && (shareFansCouponContent = (ShareFansCouponContent) baseContent) != null) {
            Intrinsics.checkNotNull(couponDetailArr);
            ArrayList arrayList = new ArrayList();
            for (CouponDetail couponDetail : couponDetailArr) {
                if (Intrinsics.areEqual(couponDetail.getCouponMetaId(), shareFansCouponContent.getCouponMetaId()) && couponDetail.getServerMessageId() == Z2().getMsgId() && couponDetail.getCouponStatus() != C1729600v07.LIZ(Z2())) {
                    arrayList.add(couponDetail);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                CouponDetail couponDetail2 = (CouponDetail) it.next();
                Message messageZ2 = Z2();
                int couponStatus = couponDetail2.getCouponStatus();
                if (messageZ2 != null && (localExt = messageZ2.getLocalExt()) != null) {
                    localExt.put("coupon_status", String.valueOf(couponStatus));
                }
                C577120MdX.LIZ.LJI(messageZ2, couponDetail2.getShowExpireTime());
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LJJIFFI(messageZ2, UpdateMessageParam.LJIIJJI);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MdV
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String shopLogo;
        DmtTextView dmtTextView;
        String productImg;
        String productName;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        this.T4 = item.LIZ;
        ShareFansCouponContent shareFansCouponContent = (ShareFansCouponContent) item.LIZIZ;
        if (shareFansCouponContent != null) {
            String str = "";
            if (C577110MdW.LIZ(shareFansCouponContent.getCouponType())) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                ProductDetail productDetail = shareFansCouponContent.getProductDetail();
                if (productDetail == null || (productImg = productDetail.getProductImg()) == null) {
                    productImg = "";
                }
                FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                frescoLoadParams.LIZLLL = productImg;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf.LIZ("cause_ShareFansCouponViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                DmtTextView dmtTextView2 = this.P4;
                if (dmtTextView2 != null) {
                    ProductDetail productDetail2 = shareFansCouponContent.getProductDetail();
                    if (productDetail2 != null && (productName = productDetail2.getProductName()) != null) {
                        str = productName;
                    }
                    dmtTextView2.setText(str);
                }
                DmtTextView dmtTextView3 = this.O4;
                if (dmtTextView3 != null) {
                    dmtTextView3.setText(shareFansCouponContent.getCouponName());
                }
            } else {
                C555440Ljf c555440Ljf2 = new C555440Ljf(this.M4);
                ShopDetail shopDetail = shareFansCouponContent.getShopDetail();
                if (shopDetail != null && (shopLogo = shopDetail.getShopLogo()) != null) {
                    str = shopLogo;
                }
                FrescoLoadParams frescoLoadParams2 = c555440Ljf2.LIZ;
                frescoLoadParams2.LIZLLL = str;
                frescoLoadParams2.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf2.LIZ("cause_ShareFansCouponViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                DmtTextView dmtTextView4 = this.P4;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(shareFansCouponContent.getTypeString());
                }
                DmtTextView dmtTextView5 = this.O4;
                if (dmtTextView5 != null) {
                    dmtTextView5.setText(shareFansCouponContent.getCouponName());
                }
            }
            o4(item.LIZ);
            if (shareFansCouponContent.getNeedUpdateFromUseCoupon()) {
                BaseContent baseContent = this.C1;
                Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent");
                ShareFansCouponContent shareFansCouponContent2 = (ShareFansCouponContent) baseContent;
                if (shareFansCouponContent2.getNeedUpdateFromUseCoupon()) {
                    shareFansCouponContent2.setNeedUpdateFromUseCoupon(false);
                    C577120MdX c577120MdX = C577120MdX.LIZ;
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C577120MdX.LJIIIZ(c577120MdX, context, Z2(), shareFansCouponContent2);
                }
            } else {
                o4(item.LIZ);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(R.style.__res_0x7f1208ba));
            arrayList.add(Integer.valueOf(R.style.__res_0x7f1208b1));
            arrayList.add(Integer.valueOf(R.style.__res_0x7f1208c0));
            C577120MdX c577120MdX2 = C577120MdX.LIZ;
            DmtTextView dmtTextView6 = this.N4;
            int couponType = shareFansCouponContent.getCouponType();
            float discount = shareFansCouponContent.getDiscount();
            int credit = shareFansCouponContent.getCredit();
            c577120MdX2.getClass();
            C577120MdX.LIZ(dmtTextView6, couponType, discount, credit, arrayList);
            Message message = item.LIZ;
            if (message != null && (dmtTextView = this.Q4) != null) {
                dmtTextView.setText(C577120MdX.LJ(message, shareFansCouponContent));
            }
        }
    }
}
