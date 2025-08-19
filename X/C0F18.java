package X;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F18, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F18 {
    public int LIZJ;
    public final MutableScatterMap<Object, C0F2P> LIZ = ScatterMapKt.mutableScatterMapOf();
    public C0F2N LIZIZ = C0F2N.LIZ;
    public final MutableScatterSet<Object> LIZLLL = ScatterSetKt.mutableScatterSetOf();
    public final List<C0F13> LJ = new ArrayList();
    public final List<C0F13> LJFF = new ArrayList();
    public final List<C0F13> LJI = new ArrayList();
    public final List<C0F13> LJII = new ArrayList();

    public final void LIZIZ(C0F13 c0f13) {
        C0F2P c0f2p = this.LIZ.get(c0f13.LIZIZ);
        Intrinsics.checkNotNull(c0f2p);
        for (LazyLayoutAnimation lazyLayoutAnimation : c0f2p.LIZJ) {
            if (lazyLayoutAnimation != null) {
                long j = c0f13.LJIIZILJ;
                long j2 = lazyLayoutAnimation.LJFF;
                if (!C387380F0r.LIZIZ(j2, LazyLayoutAnimation.LJIIL) && !C387380F0r.LIZIZ(j2, j)) {
                    lazyLayoutAnimation.LIZIZ(C371070EZy.LIZ(((int) (j >> 32)) - ((int) (j2 >> 32)), C387380F0r.LIZJ(j) - C387380F0r.LIZJ(j2)));
                }
                lazyLayoutAnimation.LJFF = j;
            }
        }
    }

    public static void LIZ(C0F13 c0f13, int i, C0F2P c0f2p) {
        long jLIZ;
        long j = c0f13.LJIIZILJ;
        if (c0f13.LIZJ) {
            jLIZ = C387380F0r.LIZ(j, 0, i, 1);
        } else {
            jLIZ = C387380F0r.LIZ(j, i, 0, 2);
        }
        for (LazyLayoutAnimation lazyLayoutAnimation : c0f2p.LIZJ) {
            if (lazyLayoutAnimation != null) {
                long j2 = c0f13.LJIIZILJ;
                long jLIZ2 = C371070EZy.LIZ(((int) (j2 >> 32)) - ((int) (j >> 32)), C387380F0r.LIZJ(j2) - C387380F0r.LIZJ(j));
                lazyLayoutAnimation.LJFF = C371070EZy.LIZ(((int) (jLIZ >> 32)) + ((int) (jLIZ2 >> 32)), C387380F0r.LIZJ(jLIZ) + C387380F0r.LIZJ(jLIZ2));
            }
        }
    }
}
