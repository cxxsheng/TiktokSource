package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.ranges.IntRange;

/* renamed from: X.0NyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615480NyJ {
    public Byte LIZ;
    public byte[] LIZIZ;
    public byte[] LIZJ;
    public long LIZLLL = System.currentTimeMillis();
    public long LJ = System.currentTimeMillis();

    public final void LIZ(InputStream inputStream) {
        int i;
        try {
            byte[] bArr = this.LIZIZ;
            int i2 = 0;
            if (bArr != null) {
                Integer numValueOf = Integer.valueOf((bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8));
                if (numValueOf != null && numValueOf.intValue() > 0) {
                    byte[] bArr2 = new byte[numValueOf.intValue()];
                    while (i2 < numValueOf.intValue() && (i = inputStream.read(bArr2, i2, Math.min(8192, numValueOf.intValue() - i2))) > 0) {
                        i2 += i;
                    }
                    if (i2 != numValueOf.intValue()) {
                        return;
                    }
                    this.LIZJ = bArr2;
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ssr1.chu.ssr2", "reafrad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZIZ(InputStream inputStream) {
        int i;
        try {
            byte[] bArr = new byte[5];
            int i2 = inputStream.read(bArr, 0, 1);
            if (i2 <= 0 || (i = inputStream.read(bArr, i2, 4)) <= 0 || i2 + i != 5) {
                return;
            }
            this.LIZ = ArraysKt___ArraysKt.getOrNull(bArr, 0);
            this.LIZIZ = ArraysKt___ArraysKt.sliceArray(bArr, new IntRange(1, 4));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ssr1.chu.ssr2", "reai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
