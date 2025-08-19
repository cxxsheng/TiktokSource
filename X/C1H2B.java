package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.NLEImagePreviewView;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1H2B, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H2B {
    public final C1H2A LIZ;
    public final GestureDetector LIZIZ;
    public final ScaleGestureDetector LIZJ;
    public final C1FYP LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C1H26 LJII;
    public boolean LJIIIIZZ;

    public final void onTouchEvent(MotionEvent event) {
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.LJIIIIZZ) {
            this.LJIIIIZZ = true;
            this.LJ = false;
            this.LJFF = false;
            this.LJI = false;
            this.LIZ.LIZJ();
        }
        C1H26 c1h26 = this.LJII;
        c1h26.LIZ = null;
        c1h26.LIZIZ = null;
        c1h26.LIZJ = null;
        this.LIZLLL.LIZJ(event);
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
        this.LIZ.LIZLLL(this.LJII);
        if (event.getPointerCount() <= 1) {
            if (event.getAction() == 1 || event.getAction() == 3) {
                this.LJIIIIZZ = false;
                this.LIZ.LIZ(this.LJ, this.LJFF, this.LJI);
            }
        }
    }

    public C1H2B(Context context, NLEImagePreviewView.GestureListener mListener) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.LIZ = mListener;
        this.LIZIZ = new GestureDetector(context, new SimpleOnGestureListenerProxy() { // from class: X.1H29
            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.LIZ.LIZIZ(e);
                return true;
            }

            @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent moveEvent, float f, float f2) {
                Intrinsics.checkNotNullParameter(moveEvent, "moveEvent");
                if (motionEvent == null) {
                    return false;
                }
                C1H26 c1h26 = this.a.LJII;
                C1H28 c1h28 = c1h26.LIZ;
                if (c1h28 == null) {
                    c1h26.LIZ = new C1H28(moveEvent, f, f2);
                    return true;
                }
                c1h28.LIZ = moveEvent;
                c1h28.LIZIZ += f;
                c1h28.LIZJ += f2;
                return true;
            }
        });
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: X.1H20
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector detector) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1H26 c1h26 = this.a.LJII;
                Float f = c1h26.LIZJ;
                if (f == null) {
                    fValueOf = Float.valueOf(detector.getScaleFactor());
                } else {
                    fValueOf = Float.valueOf(f.floatValue() * detector.getScaleFactor());
                }
                c1h26.LIZJ = fValueOf;
                return true;
            }
        });
        this.LIZJ = scaleGestureDetector;
        this.LIZLLL = new C1FYP(context, new C1FYS() { // from class: X.1H2C
            @Override // X.C1FYS, X.C1FYR
            public final boolean LIZIZ(C1FYP detector) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(detector, "detector");
                C1H26 c1h26 = this.LIZ.LJII;
                Float f = c1h26.LIZIZ;
                if (f == null) {
                    fValueOf = Float.valueOf(((float) Math.toDegrees(detector.LJI())) % 360);
                } else {
                    fValueOf = Float.valueOf((f.floatValue() + ((float) Math.toDegrees(detector.LJI()))) % 360);
                }
                c1h26.LIZIZ = fValueOf;
                return true;
            }
        });
        this.LJII = new C1H26(0);
        try {
            Field declaredField = scaleGestureDetector.getClass().getDeclaredField("mSpanSlop");
            declaredField.setAccessible(true);
            int i = declaredField.getInt(scaleGestureDetector);
            Field declaredField2 = scaleGestureDetector.getClass().getDeclaredField("mMinSpan");
            declaredField2.setAccessible(true);
            declaredField2.set(scaleGestureDetector, Integer.valueOf(i * 6));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.ut.ges3", "<i", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C20845416av.LIZIZ, e);
        }
    }
}
