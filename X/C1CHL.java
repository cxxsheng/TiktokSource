package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.1CHL, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CHL extends Transition {
    public static final C1CHP f;
    public final boolean a;
    public final boolean b;
    public final Matrix c;
    public static final String[] d = {"android:changeTransform:matrix", "android:changeTransform:transforms", "android:changeTransform:parentMatrix"};
    public static final C1CHQ e = new Property<C1CHO, float[]>() { // from class: X.1CHQ
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ float[] get(C1CHO c1cho) {
            return null;
        }

        @Override // android.util.Property
        public final void set(C1CHO c1cho, float[] fArr) throws NoSuchMethodException, SecurityException {
            C1CHO c1cho2 = c1cho;
            float[] fArr2 = fArr;
            System.arraycopy(fArr2, 0, c1cho2.LIZJ, 0, fArr2.length);
            c1cho2.LIZ();
        }
    };
    public static final boolean g = true;

    @Override // androidx.transition.Transition
    public final String[] getTransitionProperties() {
        return d;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1CHQ] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1CHP] */
    static {
        final Class<PointF> cls = PointF.class;
        f = new Property<C1CHO, PointF>(cls) { // from class: X.1CHP
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(C1CHO c1cho) {
                return null;
            }

            @Override // android.util.Property
            public final void set(C1CHO c1cho, PointF pointF) throws NoSuchMethodException, SecurityException {
                C1CHO c1cho2 = c1cho;
                PointF pointF2 = pointF;
                c1cho2.getClass();
                c1cho2.LIZLLL = pointF2.x;
                c1cho2.LJ = pointF2.y;
                c1cho2.LIZ();
            }
        };
    }

    @Override // androidx.transition.Transition
    public final void captureEndValues(C0IU1 c0iu1) throws NoSuchMethodException, SecurityException {
        captureValues(c0iu1);
    }

    @Override // androidx.transition.Transition
    public final void captureStartValues(C0IU1 c0iu1) throws NoSuchMethodException, SecurityException {
        captureValues(c0iu1);
        if (!g) {
            ((ViewGroup) c0iu1.LIZIZ.getParent()).startViewTransition(c0iu1.LIZIZ);
        }
    }

    public final void captureValues(C0IU1 c0iu1) throws NoSuchMethodException, SecurityException {
        Matrix matrix;
        View view = c0iu1.LIZIZ;
        if (view.getVisibility() == 8) {
            return;
        }
        ((HashMap) c0iu1.LIZ).put("android:changeTransform:parent", view.getParent());
        ((HashMap) c0iu1.LIZ).put("android:changeTransform:transforms", new C1CHN(view));
        Matrix matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix(view);
        if (matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix != null && !matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix.isIdentity()) {
            matrix = new Matrix(matrixCom_ss_android_ugc_aweme_lancet_ViewLancet_getMatrix);
        } else {
            matrix = null;
        }
        ((HashMap) c0iu1.LIZ).put("android:changeTransform:matrix", matrix);
        if (this.b) {
            Matrix matrix2 = new Matrix();
            C2215481Bgd.LIZ.LIZIZ((View) view.getParent(), matrix2);
            matrix2.preTranslate(-r2.getScrollX(), -GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r2));
            ((HashMap) c0iu1.LIZ).put("android:changeTransform:parentMatrix", matrix2);
            ((HashMap) c0iu1.LIZ).put("android:changeTransform:intermediateMatrix", view.getTag(R.id._05t_res_0x7f0ab079));
            ((HashMap) c0iu1.LIZ).put("android:changeTransform:intermediateParentMatrix", view.getTag(R.id.s3z));
        }
    }

    public C1CHL(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        this.b = true;
        this.c = new Matrix();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2231881CGx.LJFF);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        this.a = C2232091CHs.LIZ(typedArrayObtainStyledAttributes, xmlPullParser, "reparentWithOverlay", 1, true);
        this.b = C2232091CHs.LIZ(typedArrayObtainStyledAttributes, xmlPullParser, "reparent", 0, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0200  */
    @Override // androidx.transition.Transition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator createAnimator(android.view.ViewGroup r26, X.C0IU1 r27, X.C0IU1 r28) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CHL.createAnimator(android.view.ViewGroup, X.0IU1, X.0IU1):android.animation.Animator");
    }
}
