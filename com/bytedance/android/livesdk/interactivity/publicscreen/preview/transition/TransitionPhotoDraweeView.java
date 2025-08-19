package com.bytedance.android.livesdk.interactivity.publicscreen.preview.transition;

import X.C0XNL;
import X.C2359411HHk;
import X.C2359441HHn;
import X.C2359451HHo;
import X.C2359471HHq;
import X.InterfaceC2359391HHi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class TransitionPhotoDraweeView extends C2359471HHq {
    public final C2359411HHk n;
    public final LinkedHashSet<InterfaceC2359391HHi> o;

    public long getTransitionAnimationDuration() {
        return this.n.LJJIIZ;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public void setDragTransitionEnabled(boolean z) {
        this.n.LJJIIZI = z;
    }

    public void setSingleTagDismissEnabled(boolean z) {
        this.n.LJJIJ = z;
    }

    public void setTransitionAnimationDuration(long j) {
        this.n.LJJIIZ = j;
    }

    @Override // X.C2359471HHq, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pre2.tra53.TransitionPhotoDraweeView", "com_bytedance_android_livesdk_interactivity_publicscreen_preview_transition_TransitionPhotoDraweeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public TransitionPhotoDraweeView(Context context, AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        final C2359411HHk c2359411HHk = new C2359411HHk(context, new C2359451HHo());
        super(context, attributeSet, i);
        this.n = c2359411HHk;
        this.o = new LinkedHashSet<>();
        c2359411HHk.LJIL.add(new InterfaceC2359391HHi() { // from class: X.1HHh
            @Override // X.InterfaceC2359391HHi
            public final void onTransitionBegin(int i2) {
                Iterator<InterfaceC2359391HHi> it = this.LIZ.o.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionBegin(i2);
                }
            }

            @Override // X.InterfaceC2359391HHi
            public final void onTransitionEnd(int i2) {
                Iterator<InterfaceC2359391HHi> it = this.LIZ.o.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionEnd(i2);
                }
            }

            @Override // X.InterfaceC2359391HHi
            public final void onTransitionChanged(int i2, float f) {
                Iterator<InterfaceC2359391HHi> it = this.LIZ.o.iterator();
                while (it.hasNext()) {
                    it.next().onTransitionChanged(i2, f);
                }
            }
        });
        setZoomableControllerImp(c2359411HHk);
        setGestureHandler(new C2359441HHn(c2359411HHk) { // from class: X.1HHm
            public final C2359411HHk e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c2359411HHk);
                Intrinsics.checkNotNullParameter(c2359411HHk, "transitionZoomableControllerImp");
                this.e = c2359411HHk;
            }

            @Override // X.C2359441HHn, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C2359411HHk c2359411HHk2 = this.e;
                if (c2359411HHk2.LJJIJ) {
                    c2359411HHk2.LJJII.set(c2359411HHk2.LJII);
                    c2359411HHk2.LJIIJJI(true);
                }
                return true;
            }

            @Override // X.C2359441HHn, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.e.LJJ != 3) {
                    super.onFling(motionEvent, e2, f, f2);
                }
                return false;
            }
        });
    }
}
