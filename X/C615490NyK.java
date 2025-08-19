package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0NyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615490NyK {
    public Byte LIZ;
    public Byte LIZIZ;

    public final void LIZ(InputStream inputStream) {
        int i;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        try {
            byte[] bArr = new byte[6];
            int i2 = inputStream.read(bArr, 0, 4);
            if (i2 <= 0 || (i = inputStream.read(bArr, i2, 2)) <= 0 || i2 + i != 6) {
                return;
            }
            ArraysKt___ArraysKt.sliceArray(bArr, new IntRange(0, 3));
            this.LIZ = ArraysKt___ArraysKt.getOrNull(bArr, 4);
            this.LIZIZ = ArraysKt___ArraysKt.getOrNull(bArr, 5);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ssr1.chu.ssr5", "rea", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
