package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0tkP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681420tkP implements InterfaceC285540B0z {
    public static float LJIIIIZZ = -1.0f;
    public static float LJIIIZ = -1.0f;
    public static boolean LJIIJ;
    public boolean LIZ;
    public boolean LIZIZ;
    public ViewGroup LIZJ;
    public Function0<Pair<Integer, Integer>> LIZLLL;
    public final int LJ;
    public Rect LJFF;
    public Rect LJI;
    public final C1681290tkC LJII;

    public final void LIZ() {
        Rect rect = this.LJFF;
        if (rect != null) {
            rect.setEmpty();
        }
        Rect rect2 = this.LJI;
        if (rect2 != null) {
            rect2.setEmpty();
        }
    }

    public C1681420tkP(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = true;
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        this.LJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1681290tkC c1681290tkC = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            c1681290tkC = (C1681290tkC) ViewModelProviders.of(fragmentActivity).get(C1681290tkC.class);
        }
        this.LJII = c1681290tkC;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0170  */
    @Override // X.InterfaceC285540B0z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1681420tkP.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
