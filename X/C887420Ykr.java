package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ykr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887420Ykr {
    public long[] LIZ = new long[16];

    public final boolean LIZ(int i) {
        if (i < 0) {
            return false;
        }
        while (true) {
            long[] jArr = this.LIZ;
            if (i >= jArr.length) {
                long[] jArr2 = new long[jArr.length * 2];
                System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
                this.LIZ = jArr2;
            } else {
                return true;
            }
        }
    }

    public final void LIZIZ(int i) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && LIZ(i)) {
            long[] jArr = this.LIZ;
            if (jArr[i] == 0) {
                jArr[i] = System.currentTimeMillis();
            }
        }
    }
}
