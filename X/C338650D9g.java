package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionMarketFloor;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338650D9g extends LinearLayout implements InterfaceC339800DDr {
    public final SimpleDraweeView a;
    public final TextView b;
    public final View c;
    public final TextView d;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ProductFeedPlatformActivityCouponLayout", "com_bytedance_android_shopping_feed_widget_ProductFeedPlatformActivityCouponLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C338650D9g(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2a02, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.utt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uts);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    public final void LIZ(PromotionProductStruct promotionProductStruct) {
        boolean z;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        Object next;
        PromotionProductActivitiesStruct activities;
        PromotionMarketFloor platformTextActivity;
        ECUrlModel icon;
        if (promotionProductStruct.hasPlatformActivity()) {
            z = true;
        } else {
            z = false;
        }
        if (z && promotionProductStruct.hasPlatformDiscountCoupon()) {
            setVisibility(0);
            PromotionProductPrivilegesStruct privilegeInfo = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo != null && (activities = privilegeInfo.getActivities()) != null && (platformTextActivity = activities.getPlatformTextActivity()) != null && (icon = platformTextActivity.getIcon()) != null) {
                this.a.setVisibility(0);
                ECFrescoHelper.bindImage(this.a, icon, getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070296), getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070295));
            } else {
                this.a.setVisibility(8);
            }
            PromotionProductPrivilegesStruct privilegeInfo2 = promotionProductStruct.getPrivilegeInfo();
            if (privilegeInfo2 != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null) {
                Iterator<T> it = discountLabels.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((PromotionDiscountLabel) next).getType() == 3) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                PromotionDiscountLabel promotionDiscountLabel = (PromotionDiscountLabel) next;
                if (promotionDiscountLabel != null) {
                    String tag = promotionDiscountLabel.getTag();
                    String tagHeader = promotionDiscountLabel.getTagHeader();
                    if (tag != null && !TextUtils.isEmpty(tag) && tagHeader != null && !TextUtils.isEmpty(tagHeader)) {
                        this.d.setText(tag);
                        this.b.setText(tagHeader);
                        this.d.setVisibility(0);
                        this.b.setVisibility(0);
                        this.c.setVisibility(0);
                        return;
                    }
                    this.d.setVisibility(8);
                    this.b.setVisibility(8);
                    this.c.setVisibility(8);
                    return;
                }
            }
            this.d.setVisibility(8);
            return;
        }
        setVisibility(8);
    }
}
