package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LNT {
    public double[] LIZ = new double[16];
    public C0LNU LIZIZ;

    public final void LIZ(int i, Aweme aweme) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) || i < 0) {
            return;
        }
        while (true) {
            double[] dArr = this.LIZ;
            if (i < dArr.length) {
                break;
            }
            double[] dArr2 = new double[dArr.length * 2];
            System.arraycopy(dArr, 0, dArr2, 0, dArr.length);
            this.LIZ = dArr2;
        }
        double[] dArr3 = this.LIZ;
        double d = dArr3[i];
        if (d == 0.0d) {
            dArr3[i] = System.currentTimeMillis() / 1000.0d;
        } else {
            dArr3[i] = Math.abs(d);
        }
        C0LNU c0lnu = this.LIZIZ;
        if (c0lnu == null) {
            return;
        }
        c0lnu.LIZ(aweme.getSearchPosition());
    }
}
