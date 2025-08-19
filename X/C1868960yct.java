package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868960yct extends EvilFrameLayout {
    public final YogaNode a;
    public final C1869000ycx b;

    public final YogaNode getYogaNode() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ycx, android.view.View] */
    public C1868960yct(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        YogaNode yogaNodeLIZ = C1870720yfj.LIZ();
        Intrinsics.checkNotNullExpressionValue(yogaNodeLIZ, "YogaHelper.createYogaNode()");
        this.a = yogaNodeLIZ;
        ?? r0 = new EvilFrameLayout(this, context) { // from class: X.0ycx
            public final /* synthetic */ C1868960yct a;

            @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.hol.SwiperPageContainer$SwiperItemView", "com_bytedance_ies_ugc_aweme_evil_view_holder_SwiperPageContainer$SwiperItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = this;
            }

            @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                AbstractC1870930yg4 viewHolder = this.a.getViewHolder();
                if (viewHolder != null) {
                    C1869010ycy c1869010ycyLJJIII = viewHolder.LJJIII(i, i2);
                    setMeasuredDimension(c1869010ycyLJJIII.LIZ, c1869010ycyLJJIII.LIZIZ);
                } else {
                    super.onMeasure(i, i2);
                }
            }

            @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                AbstractC1870930yg4 viewHolder = this.a.getViewHolder();
                if (viewHolder != null) {
                    viewHolder.LJJIFFI();
                }
            }
        };
        addView(r0);
        this.b = r0;
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.v.hol.SwiperPageContainer", "com_bytedance_ies_ugc_aweme_evil_view_holder_SwiperPageContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        YogaNode yogaNode;
        YogaNode yogaNode2 = this.a;
        AbstractC1870930yg4 viewHolder = getViewHolder();
        if (viewHolder != null) {
            yogaNode = viewHolder.LIZJ;
        } else {
            yogaNode = null;
        }
        C1870720yfj.LIZIZ(i, i2, yogaNode2, yogaNode);
        super.onMeasure(i, i2);
    }
}
