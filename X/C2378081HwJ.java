package X;

import android.os.Handler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378081HwJ {
    public static Function1<? super Integer, Unit> LIZIZ;
    public static int LIZJ;
    public static C959130axQ LIZLLL;
    public static Handler LJ;
    public static double LJI;
    public static final CopyOnWriteArrayList<C2378161HwR> LIZ = new CopyOnWriteArrayList<>();
    public static int LJFF = 6;
    public static float LJII = -1.0f;
    public static float LJIIIIZZ = -1.0f;
    public static float LJIIIZ = -1.0f;
    public static final RunnableC2378101HwL LJIIJ = new Runnable() { // from class: X.1HwL
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Handler handler;
            if (C2378081HwJ.LIZLLL == null) {
                C2378081HwJ.LIZJ = 2;
                Function1<? super Integer, Unit> function1 = C2378081HwJ.LIZIZ;
                if (function1 != null) {
                    function1.invoke(2);
                    return;
                }
                return;
            }
            C2378081HwJ.LJFF--;
            C959130axQ endEffect = C2378081HwJ.LIZ();
            C959130axQ c959130axQ = C2378081HwJ.LIZLLL;
            if (c959130axQ == null) {
                return;
            }
            Intrinsics.checkNotNullParameter(endEffect, "endEffect");
            float f = c959130axQ.LIZ - endEffect.LIZ;
            C2378081HwJ.LJII = f;
            if (f <= 0.0f) {
                C2378081HwJ.LJII = -1.0f;
            }
            float f2 = c959130axQ.LIZIZ;
            float f3 = (f2 - endEffect.LIZIZ) / f2;
            C2378081HwJ.LJIIIIZZ = f3;
            if (f3 <= 0.0f) {
                C2378081HwJ.LJIIIIZZ = -1.0f;
            } else if (f3 > 0.4d) {
                C2378081HwJ.LJIIIIZZ = 0.4f;
            }
            float f4 = c959130axQ.LIZJ;
            float f5 = endEffect.LIZJ;
            if (f4 > f5) {
                C2378081HwJ.LJIIIZ = (f4 - f5) / f4;
            }
            float f6 = C2378081HwJ.LJIIIZ;
            if (f6 <= 0.0f) {
                C2378081HwJ.LJIIIZ = -1.0f;
            } else if (f6 > 0.4d) {
                C2378081HwJ.LJIIIZ = 0.4f;
            }
            C2378081HwJ.LIZJ = 2;
            Function1<? super Integer, Unit> function12 = C2378081HwJ.LIZIZ;
            if (function12 != null) {
                function12.invoke(2);
            }
            if ((C2378081HwJ.LJII > 0.0f && C2378081HwJ.LJIIIIZZ > 0.0f && C2378081HwJ.LJIIIZ > 0.0f) || C2378081HwJ.LJFF <= 0 || (handler = C2378081HwJ.LJ) == null) {
                return;
            }
            handler.postDelayed(C2378081HwJ.LJIIJ, 20000L);
        }
    };

    public static C959130axQ LIZ() {
        CopyOnWriteArrayList<C2378161HwR> copyOnWriteArrayList = LIZ;
        int size = copyOnWriteArrayList.size();
        Iterator<C2378161HwR> it = copyOnWriteArrayList.iterator();
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        while (it.hasNext()) {
            C2378161HwR next = it.next();
            f += next.LIZIZ;
            f2 += (float) next.LIZJ;
            f3 += next.LIZLLL;
        }
        float f4 = size;
        return new C959130axQ(f / f4, f2 / f4, f3 / f4);
    }

    public static void LIZIZ() {
        if (LIZJ == 0) {
            LJII = -1.0f;
            LJIIIIZZ = -1.0f;
            LJIIIZ = -1.0f;
            if (LJ == null) {
                LIZJ = 2;
                Function1<? super Integer, Unit> function1 = LIZIZ;
                if (function1 != null) {
                    function1.invoke(2);
                }
            }
            LIZLLL = LIZ();
            LJFF = 6;
            Handler handler = LJ;
            if (handler != null) {
                handler.postDelayed(LJIIJ, 100000L);
            }
            LIZJ = 1;
            Function1<? super Integer, Unit> function12 = LIZIZ;
            if (function12 != null) {
                function12.invoke(1);
            }
        }
    }
}
