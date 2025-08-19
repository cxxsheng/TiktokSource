package androidx.transition;

import X.C0IU1;
import X.C1CH0;
import X.C1CH1;
import X.C2217091BjE;
import X.C2217101BjF;
import X.C2217111BjG;
import X.C2231881CGx;
import X.C2231901CGz;
import X.C2232091CHs;
import X.C838380Wnx;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes43.dex */
public class ChangeBounds extends Transition {
    public static final String[] b = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final C2231901CGz c;
    public static final C1CH0 d;
    public static final C2217101BjF e;
    public static final C2217111BjG f;
    public static final C2217091BjE g;
    public static final C838380Wnx h;
    public boolean a;

    public ChangeBounds() {
    }

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return b;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.1CGz] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1CH0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.1BjF] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.1BjG] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1BjE] */
    static {
        final Class<PointF> cls = PointF.class;
        new Property<Drawable, PointF>(cls) { // from class: X.0X4h
            public final Rect LIZ = new Rect();

            @Override // android.util.Property
            public final PointF get(Drawable drawable) {
                drawable.copyBounds(this.LIZ);
                Rect rect = this.LIZ;
                return new PointF(rect.left, rect.top);
            }

            @Override // android.util.Property
            public final void set(Drawable drawable, PointF pointF) {
                Drawable drawable2 = drawable;
                PointF pointF2 = pointF;
                drawable2.copyBounds(this.LIZ);
                this.LIZ.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
                drawable2.setBounds(this.LIZ);
            }
        };
        final Class<PointF> cls2 = PointF.class;
        c = new Property<C1CH1, PointF>(cls2) { // from class: X.1CGz
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(C1CH1 c1ch1) {
                return null;
            }

            @Override // android.util.Property
            public final void set(C1CH1 c1ch1, PointF pointF) throws NoSuchMethodException, SecurityException {
                C1CH1 c1ch12 = c1ch1;
                PointF pointF2 = pointF;
                c1ch12.getClass();
                c1ch12.LIZ = Math.round(pointF2.x);
                int iRound = Math.round(pointF2.y);
                c1ch12.LIZIZ = iRound;
                int i = c1ch12.LJFF + 1;
                c1ch12.LJFF = i;
                if (i == c1ch12.LJI) {
                    C2215481Bgd.LIZIZ(c1ch12.LJ, c1ch12.LIZ, iRound, c1ch12.LIZJ, c1ch12.LIZLLL);
                    c1ch12.LJFF = 0;
                    c1ch12.LJI = 0;
                }
            }
        };
        final Class<PointF> cls3 = PointF.class;
        d = new Property<C1CH1, PointF>(cls3) { // from class: X.1CH0
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(C1CH1 c1ch1) {
                return null;
            }

            @Override // android.util.Property
            public final void set(C1CH1 c1ch1, PointF pointF) throws NoSuchMethodException, SecurityException {
                C1CH1 c1ch12 = c1ch1;
                PointF pointF2 = pointF;
                c1ch12.getClass();
                c1ch12.LIZJ = Math.round(pointF2.x);
                int iRound = Math.round(pointF2.y);
                c1ch12.LIZLLL = iRound;
                int i = c1ch12.LJI + 1;
                c1ch12.LJI = i;
                if (c1ch12.LJFF == i) {
                    C2215481Bgd.LIZIZ(c1ch12.LJ, c1ch12.LIZ, c1ch12.LIZIZ, c1ch12.LIZJ, iRound);
                    c1ch12.LJFF = 0;
                    c1ch12.LJI = 0;
                }
            }
        };
        final Class<PointF> cls4 = PointF.class;
        e = new Property<View, PointF>(cls4) { // from class: X.1BjF
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            public final void set(View view, PointF pointF) throws NoSuchMethodException, SecurityException {
                View view2 = view;
                PointF pointF2 = pointF;
                C2215481Bgd.LIZIZ(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
            }
        };
        final Class<PointF> cls5 = PointF.class;
        f = new Property<View, PointF>(cls5) { // from class: X.1BjG
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            public final void set(View view, PointF pointF) throws NoSuchMethodException, SecurityException {
                View view2 = view;
                PointF pointF2 = pointF;
                C2215481Bgd.LIZIZ(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
            }
        };
        final Class<PointF> cls6 = PointF.class;
        g = new Property<View, PointF>(cls6) { // from class: X.1BjE
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(View view) {
                return null;
            }

            @Override // android.util.Property
            public final void set(View view, PointF pointF) throws NoSuchMethodException, SecurityException {
                View view2 = view;
                PointF pointF2 = pointF;
                int iRound = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                C2215481Bgd.LIZIZ(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
            }
        };
        h = new C838380Wnx();
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(C0IU1 c0iu1) {
        captureValues(c0iu1);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(C0IU1 c0iu1) {
        captureValues(c0iu1);
    }

    public final void captureValues(C0IU1 c0iu1) {
        View view = c0iu1.LIZIZ;
        if (ViewCompat.isLaidOut(view) || view.getWidth() != 0 || view.getHeight() != 0) {
            ((HashMap) c0iu1.LIZ).put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            ((HashMap) c0iu1.LIZ).put("android:changeBounds:parent", c0iu1.LIZIZ.getParent());
            if (this.a) {
                ((HashMap) c0iu1.LIZ).put("android:changeBounds:clip", ViewCompat.getClipBounds(view));
            }
        }
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2231881CGx.LIZJ);
        boolean zLIZ = C2232091CHs.LIZ(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "resizeClip", 0, false);
        typedArrayObtainStyledAttributes.recycle();
        this.a = zLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /* JADX WARN: Type inference failed for: r0v26, types: [android.animation.Animator[]] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.animation.AnimatorSet] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18, types: [android.animation.ObjectAnimator] */
    /* JADX WARN: Type inference failed for: r3v20, types: [android.animation.ObjectAnimator] */
    /* JADX WARN: Type inference failed for: r3v25, types: [android.animation.Animator, android.animation.AnimatorSet] */
    /* JADX WARN: Type inference failed for: r3v27, types: [android.animation.ObjectAnimator] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // androidx.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator createAnimator(android.view.ViewGroup r23, X.C0IU1 r24, X.C0IU1 r25) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeBounds.createAnimator(android.view.ViewGroup, X.0IU1, X.0IU1):android.animation.Animator");
    }
}
