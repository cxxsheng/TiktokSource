package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.MFPromotionEvent;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0D9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338680D9j extends LinearLayout implements InterfaceC339800DDr {
    public final SimpleDraweeView a;
    public final TextView b;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C338680D9j(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0d76, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ijs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ijt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ProductFeedCouponBackLayout", "com_bytedance_android_shopping_feed_widget_ProductFeedCouponBackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductStruct promotion) {
        PromotionProductActivitiesStruct activities;
        MFPromotionEvent mfPromotionEvent;
        PromotionProductActivitiesStruct activities2;
        MFPromotionEvent mfPromotionEvent2;
        ECUrlModel eventIcon;
        LinearLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        PromotionProductPrivilegesStruct privilegeInfo = promotion.getPrivilegeInfo();
        String title = null;
        if (privilegeInfo != null && (activities2 = privilegeInfo.getActivities()) != null && (mfPromotionEvent2 = activities2.getMfPromotionEvent()) != null && (eventIcon = mfPromotionEvent2.getEventIcon()) != null) {
            ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, eventIcon.getWidth(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, eventIcon.getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
            }
            ECFrescoHelper.bindImage(this.a, eventIcon);
        }
        TextView textView = this.b;
        PromotionProductPrivilegesStruct privilegeInfo2 = promotion.getPrivilegeInfo();
        if (privilegeInfo2 != null && (activities = privilegeInfo2.getActivities()) != null && (mfPromotionEvent = activities.getMfPromotionEvent()) != null) {
            title = mfPromotionEvent.getTitle();
        }
        textView.setText(title);
    }
}
