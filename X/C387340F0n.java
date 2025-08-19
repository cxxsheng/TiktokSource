package X;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimation;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0F0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387340F0n {
    public LazyLayoutAnimation[] LIZ = C387360F0p.LIZ;

    public final void LIZ(C387310F0k c387310F0k, CoroutineScope coroutineScope) {
        int length = this.LIZ.length;
        for (int iLIZJ = c387310F0k.LIZJ(); iLIZJ < length; iLIZJ++) {
            LazyLayoutAnimation lazyLayoutAnimation = this.LIZ[iLIZJ];
            if (lazyLayoutAnimation != null) {
                lazyLayoutAnimation.LJFF();
            }
        }
        if (this.LIZ.length != c387310F0k.LIZJ()) {
            Object[] objArrCopyOf = Arrays.copyOf(this.LIZ, c387310F0k.LIZJ());
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.LIZ = (LazyLayoutAnimation[]) objArrCopyOf;
        }
        int iLIZJ2 = c387310F0k.LIZJ();
        for (int i = 0; i < iLIZJ2; i++) {
            Object objLJJJ = c387310F0k.LIZIZ.get(i).LJJJ();
            if ((objLJJJ instanceof C387820F2j) && objLJJJ != null) {
                LazyLayoutAnimation lazyLayoutAnimation2 = this.LIZ[i];
                if (lazyLayoutAnimation2 == null) {
                    lazyLayoutAnimation2 = new LazyLayoutAnimation(coroutineScope);
                    this.LIZ[i] = lazyLayoutAnimation2;
                }
                lazyLayoutAnimation2.LIZIZ = null;
                lazyLayoutAnimation2.LIZJ = null;
            } else {
                LazyLayoutAnimation lazyLayoutAnimation3 = this.LIZ[i];
                if (lazyLayoutAnimation3 != null) {
                    lazyLayoutAnimation3.LJFF();
                }
                this.LIZ[i] = null;
            }
        }
    }
}
