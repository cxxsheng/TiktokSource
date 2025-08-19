package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0wFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777800wFr {
    public final String LIZ;
    public int LIZIZ;
    public long LIZJ;
    public double LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    public final C1602920rhn LIZJ() {
        double d;
        double d2;
        int i;
        String str = this.LIZ;
        int i2 = this.LIZIZ;
        double d3 = 0.0d;
        if (i2 > 0) {
            d = this.LJ / i2;
            d2 = this.LJFF / i2;
            d3 = this.LJI / i2;
        } else {
            d = 0.0d;
            d2 = 0.0d;
        }
        if (i2 > 0) {
            i = (int) (this.LIZJ / i2);
        } else {
            i = 0;
        }
        return new C1602920rhn(str, i2, d, d2, d3, i);
    }

    public C1777800wFr(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LJII = 64;
        this.LJIIIIZZ = 1073741824;
    }

    public final int LIZ(int i) {
        int i2 = this.LJIIIIZZ;
        if (i < i2) {
            int i3 = this.LJII;
            if (i > i3) {
                int i4 = i - 1;
                int i5 = i4 | (i4 >> 1);
                int i6 = i5 | (i5 >> 2);
                int i7 = i6 | (i6 >> 4);
                int i8 = i7 | (i7 >> 8);
                return (i8 | (i8 >> 16)) + 1;
            }
            return i3;
        }
        return i2;
    }

    public final byte[] LIZIZ(InputStream input, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        int iLIZ;
        double length;
        Intrinsics.checkNotNullParameter(input, "input");
        int i2 = this.LIZIZ;
        if (i2 > 0) {
            iLIZ = LIZ(MathKt__MathJVMKt.roundToInt(i * (this.LIZLLL / i2)));
            byteArrayOutputStream = new ByteArrayOutputStream(iLIZ);
        } else {
            byteArrayOutputStream = new ByteArrayOutputStream();
            iLIZ = i;
        }
        IOUtils.copy(input, byteArrayOutputStream);
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(LIZ(byteArrayOutputStream.size()), 4096);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int i3 = this.LIZIZ;
        if (i3 > 0) {
            long j = this.LIZJ;
            if (iLIZ == iCoerceAtLeast) {
                this.LJ++;
                iLIZ = iCoerceAtLeast;
            } else if (iLIZ > iCoerceAtLeast) {
                this.LJFF++;
                iLIZ = (iCoerceAtLeast * 2) - iLIZ;
            } else {
                this.LJI++;
            }
            this.LIZJ = j + iLIZ;
        }
        this.LIZIZ = i3 + 1;
        if (i > 0) {
            length = byteArray.length / i;
        } else {
            length = 0.0d;
        }
        this.LIZLLL += length;
        try {
            input.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.IOUtils", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        Intrinsics.checkNotNull(byteArray);
        return byteArray;
    }
}
