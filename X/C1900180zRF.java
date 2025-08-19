package X;

import com.bytedance.lottie.LottieComposition;
import java.util.Arrays;

/* renamed from: X.0zRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900180zRF<V> {
    public final V LIZ;
    public final Throwable LIZIZ;

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.LIZ, this.LIZIZ});
    }

    public C1900180zRF(Throwable th) {
        this.LIZIZ = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1900180zRF(LottieComposition lottieComposition) {
        this.LIZ = lottieComposition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1900180zRF)) {
            return false;
        }
        C1900180zRF c1900180zRF = (C1900180zRF) obj;
        V v = this.LIZ;
        if (v != null && v.equals(c1900180zRF.LIZ)) {
            return true;
        }
        Throwable th = this.LIZIZ;
        if (th == null || c1900180zRF.LIZIZ == null) {
            return false;
        }
        return th.toString().equals(this.LIZIZ.toString());
    }
}
