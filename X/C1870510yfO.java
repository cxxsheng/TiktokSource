package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.view.TempoFrameLayout;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870510yfO extends TempoFrameLayout {
    public final YogaNode a;
    public final C1870530yfQ b;

    public final YogaNode getYogaNode() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yfQ, android.view.View] */
    public C1870510yfO(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = C1870730yfk.LIZJ();
        ?? r0 = new TempoFrameLayout(this, context) { // from class: X.0yfQ
            public final /* synthetic */ C1870510yfO a;

            @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.hol.SwiperItemContainer$SwiperItemView", "com_bytedance_locallife_tempo2_view_holder_SwiperItemContainer$SwiperItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

            @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                NodeViewHolder viewHolder = this.a.getViewHolder();
                if (viewHolder != null) {
                    C1870540yfR c1870540yfRLJIJJ = viewHolder.LJIJJ(i, i2);
                    setMeasuredDimension(c1870540yfRLJIJJ.LIZ, c1870540yfRLJIJJ.LIZIZ);
                } else {
                    super.onMeasure(i, i2);
                }
            }

            @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
                NodeViewHolder viewHolder = this.a.getViewHolder();
                if (viewHolder != null) {
                    viewHolder.LJIJ();
                }
            }
        };
        addView(r0);
        this.b = r0;
    }

    @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.hol.SwiperItemContainer", "com_bytedance_locallife_tempo2_view_holder_SwiperItemContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        YogaNode yogaNode;
        NodeViewHolder viewHolder = getViewHolder();
        if (viewHolder != null && (yogaNode = viewHolder.LJI) != null) {
            boolean z = C1870730yfk.LIZ;
            C1870730yfk.LIZ(i, i2, this.a, yogaNode);
        }
        super.onMeasure(i, i2);
    }
}
