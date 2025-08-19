package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import androidx.core.view.GestureDetectorCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.setting.CoverToolsExperienceOpt;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H2E, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2E {
    public final C1H2H LIZ;
    public final GestureDetectorCompat LIZIZ;
    public final ScaleGestureDetector LIZJ;
    public final C1FYP LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C1H27 LJII;

    public final void onRotateTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZLLL.LIZJ(event);
    }

    public final void onTouchEvent(MotionEvent event) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!CoverToolsExperienceOpt.INSTANCE.enable()) {
            C1H27 c1h27 = this.LJII;
            c1h27.LIZ = null;
            c1h27.LIZIZ = null;
            c1h27.LIZJ = null;
            this.LIZLLL.LIZJ(event);
        }
        this.LIZJ.onTouchEvent(event);
        this.LIZIZ.onTouchEvent(event);
        if (!this.LJ && this.LJII.LIZ == null) {
            z = false;
        } else {
            z = true;
        }
        this.LJ = z;
        if (!this.LJFF && this.LJII.LIZIZ == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.LJFF = z2;
        if (!this.LJI && this.LJII.LIZJ == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.LJI = z3;
        C1H27 c1h272 = this.LJII;
        if (c1h272.LIZ != null || c1h272.LIZIZ != null || c1h272.LIZJ != null) {
            this.LIZ.LIZJ(c1h272);
        }
        if (event.getPointerCount() <= 1) {
            if (event.getAction() == 1 || event.getAction() == 3) {
                this.LIZ.LIZ(this.LJ, this.LJFF, this.LJI);
            }
        }
    }

    public C1H2E(Context context, C1H2J mListener) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mListener;
        GestureDetectorCompat gestureDetectorCompat = new GestureDetectorCompat(context, new SimpleOnGestureListenerProxy() { // from class: X.1H2F
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C765610Tts.LIZ("PreviewGesturePolymerizeDetector", "onDown");
                C1H2E c1h2e = this.a;
                c1h2e.LJ = false;
                c1h2e.LJFF = false;
                c1h2e.LJI = false;
                c1h2e.LIZ.LIZLLL(e);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C765610Tts.LIZ("PreviewGesturePolymerizeDetector", "onSingleTapUp");
                this.a.LIZ.onSingleTapUp(e);
                return true;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent moveEvent, float f, float f2) {
                Intrinsics.checkNotNullParameter(moveEvent, "moveEvent");
                C765610Tts.LIZ("PreviewGesturePolymerizeDetector", "onScroll");
                if (motionEvent != null) {
                    this.a.LIZ.LIZIZ(motionEvent, moveEvent);
                }
                C1H27 c1h27 = this.a.LJII;
                C1H2G c1h2g = c1h27.LIZ;
                if (c1h2g == null) {
                    c1h27.LIZ = new C1H2G(moveEvent, f, f2);
                    return true;
                }
                c1h2g.LIZ = moveEvent;
                c1h2g.LIZIZ += f;
                c1h2g.LIZJ += f2;
                return true;
            }
        });
        this.LIZIZ = gestureDetectorCompat;
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: X.1H21
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1H27 c1h27 = this.a.LJII;
                Float f = c1h27.LIZJ;
                if (f == null) {
                    fValueOf = Float.valueOf(detector.getScaleFactor());
                } else {
                    fValueOf = Float.valueOf(f.floatValue() * detector.getScaleFactor());
                }
                c1h27.LIZJ = fValueOf;
                return true;
            }
        });
        this.LIZJ = scaleGestureDetector;
        this.LIZLLL = new C1FYP(context, new C1FYS() { // from class: X.1H2D
            @Override // X.C1FYS, X.C1FYR
            public final boolean LIZIZ(C1FYP detector) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1H27 c1h27 = this.LIZ.LJII;
                Float f = c1h27.LIZIZ;
                if (f == null) {
                    fValueOf = Float.valueOf(((float) Math.toDegrees(detector.LJI())) % 360);
                } else {
                    fValueOf = Float.valueOf((f.floatValue() + ((float) Math.toDegrees(detector.LJI()))) % 360);
                }
                c1h27.LIZIZ = fValueOf;
                return true;
            }
        });
        this.LJII = new C1H27(null, null, null);
        try {
            Field declaredField = scaleGestureDetector.getClass().getDeclaredField("mSpanSlop");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(scaleGestureDetector);
            Field declaredField2 = scaleGestureDetector.getClass().getDeclaredField("mMinSpan");
            declaredField2.setAccessible(true);
            declaredField2.set(scaleGestureDetector, Integer.valueOf(i * 6));
            gestureDetectorCompat.setIsLongpressEnabled(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.pre2.v.pre186", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
