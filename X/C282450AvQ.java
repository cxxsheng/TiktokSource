package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewholder.LivePromotionListHeaderLoadMoreItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282450AvQ extends FrameLayout {
    public final C287070B6w a;
    public final LivePromotionListHeaderLoadMoreItem b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C282450AvQ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C287070B6w c287070B6w = new C287070B6w(this);
        this.a = c287070B6w;
        LivePromotionListHeaderLoadMoreItem livePromotionListHeaderLoadMoreItem = new LivePromotionListHeaderLoadMoreItem(this);
        this.b = livePromotionListHeaderLoadMoreItem;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        addView(c287070B6w.LIZ);
        addView(livePromotionListHeaderLoadMoreItem.LIZ);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.vie.LivePromotionListHeaderWrapperView", "com_bytedance_android_livesdk_livecommerce_promotionlist_viewholder_LivePromotionListHeaderWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
