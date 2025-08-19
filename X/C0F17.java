package X;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F17, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F17 {
    public int LIZJ;
    public final MutableScatterMap<Object, C0F2E> LIZ = ScatterMapKt.mutableScatterMapOf();
    public C0F2N LIZIZ = C0F2N.LIZ;
    public final MutableScatterSet<Object> LIZLLL = ScatterSetKt.mutableScatterSetOf();
    public final List<C0F16> LJ = new ArrayList();
    public final List<C0F16> LJFF = new ArrayList();
    public final List<C0F16> LJI = new ArrayList();
    public final List<C0F16> LJII = new ArrayList();

    public final void LIZJ(C0F16 c0f16) {
        C0F2E c0f2e = this.LIZ.get(c0f16.LIZIZ);
        Intrinsics.checkNotNull(c0f2e);
        for (LazyLayoutAnimation lazyLayoutAnimation : c0f2e.LIZLLL) {
            if (lazyLayoutAnimation != null) {
                long j = c0f16.LJIIZILJ;
                long j2 = lazyLayoutAnimation.LJFF;
                if (!C387380F0r.LIZIZ(j2, LazyLayoutAnimation.LJIIL) && !C387380F0r.LIZIZ(j2, j)) {
                    lazyLayoutAnimation.LIZIZ(C371070EZy.LIZ(((int) (j >> 32)) - ((int) (j2 >> 32)), C387380F0r.LIZJ(j) - C387380F0r.LIZJ(j2)));
                }
                lazyLayoutAnimation.LJFF = j;
            }
        }
    }

    public static void LIZ(C0F16 c0f16, int i, C0F2E c0f2e) {
        long jLIZ;
        long j = c0f16.LJIIZILJ;
        if (c0f16.LIZLLL) {
            jLIZ = C387380F0r.LIZ(j, 0, i, 1);
        } else {
            jLIZ = C387380F0r.LIZ(j, i, 0, 2);
        }
        for (LazyLayoutAnimation lazyLayoutAnimation : c0f2e.LIZLLL) {
            if (lazyLayoutAnimation != null) {
                long j2 = c0f16.LJIIZILJ;
                long jLIZ2 = C371070EZy.LIZ(((int) (j2 >> 32)) - ((int) (j >> 32)), C387380F0r.LIZJ(j2) - C387380F0r.LIZJ(j));
                lazyLayoutAnimation.LJFF = C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (jLIZ2 >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(jLIZ2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r30, int r31, int r32, java.util.List r33, X.C0F1D r34, boolean r35, int r36, kotlinx.coroutines.CoroutineScope r37) {
        /*
            Method dump skipped, instructions count: 1151
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0F17.LIZIZ(int, int, int, java.util.List, X.0F1D, boolean, int, kotlinx.coroutines.CoroutineScope):void");
    }
}
