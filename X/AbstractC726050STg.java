package X;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC726050STg extends View implements InterfaceC726240STz {
    public int a;
    public C0SSQ b;
    public boolean c;
    public boolean d;
    public float e;
    public NLETrackSlot f;

    @Override // X.InterfaceC726240STz
    public void LIZJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
    }

    public String LJ(NLETrackSlot segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        return null;
    }

    @Override // X.InterfaceC726240STz
    public abstract /* synthetic */ int getBgColor();

    public abstract /* synthetic */ float getClipLength();

    @Override // X.InterfaceC726240STz
    public abstract /* synthetic */ boolean getDrawDivider();

    public abstract /* synthetic */ float getTimelineScale();

    @Override // X.InterfaceC726240STz
    public abstract /* synthetic */ void setBgColor(int i);

    @Override // X.InterfaceC726240STz
    public abstract /* synthetic */ void setClipLength(float f);

    @Override // X.InterfaceC726240STz
    public abstract /* synthetic */ void setDrawDivider(boolean z);

    @Override // X.InterfaceC726240STz
    public abstract /* synthetic */ void setItemSelected(boolean z);

    @Override // X.InterfaceC726240STz
    public abstract /* synthetic */ void setTimelineScale(float f);

    public int getBgRadius() {
        return this.a;
    }

    public float getClipLeft() {
        return this.e;
    }

    public final NLETrackSlot getNleTrackSlot() {
        return this.f;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    public final C0SSQ getFrameDelegate() {
        C0SSQ c0ssq = this.b;
        if (c0ssq != null) {
            return c0ssq;
        }
        Intrinsics.throwUninitializedPropertyAccessException("frameDelegate");
        return null;
    }

    public final ViewGroup getParentView() {
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            return (ViewGroup) parent;
        }
        return null;
    }

    @Override // X.InterfaceC726240STz
    public final void LIZ(int i) {
        invalidate();
    }

    public void setBgRadius(int i) {
        this.a = i;
    }

    @Override // X.InterfaceC726240STz
    public void setClipLeft(float f) {
        this.e = f;
    }

    @Override // X.InterfaceC726240STz
    public void setDragging(boolean z) {
        this.d = z;
    }

    public final void setNleTrackSlot(NLETrackSlot nLETrackSlot) {
        this.f = nLETrackSlot;
    }

    @Override // X.InterfaceC726240STz
    public void setClipping(boolean z) {
        if (this.c == z) {
            return;
        }
        this.c = z;
    }

    public final void setFrameDelegate(C0SSQ c0ssq) {
        Intrinsics.checkNotNullParameter(c0ssq, "<set-?>");
        this.b = c0ssq;
    }

    public final void LIZLLL(final NLETrackSlot segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        ViewCompat.setAccessibilityDelegate(this, new AccessibilityDelegateCompat() { // from class: X.0SU3
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setFocusable(true);
                AbstractC726050STg abstractC726050STg = this.a;
                NLETrackSlot segment2 = segment;
                abstractC726050STg.getClass();
                Intrinsics.checkNotNullParameter(segment2, "segment");
                String strLJ = this.a.LJ(segment);
                if (strLJ != null) {
                    this.a.setContentDescription(strLJ);
                    info.setContentDescription(strLJ);
                }
            }
        });
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
    }

    public void setSegment(NLETrackSlot segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        LIZLLL(segment);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.fuc.keyframe.BaseTrackKeyframeItemView", "com_ss_ugc_android_editor_track_fuctiontrack_keyframe_BaseTrackKeyframeItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC726050STg(Context context, AttributeSet attributeSet, int i) {
        int iIntValue;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLJII = ThemeStore.LJII();
        if (numLJII != null) {
            iIntValue = numLJII.intValue();
        } else {
            iIntValue = 0;
        }
        this.a = iIntValue;
    }
}
