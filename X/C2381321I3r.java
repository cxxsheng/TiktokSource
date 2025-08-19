package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveInternalException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381321I3r {
    public static volatile C1I41 LIZ = new C1I41() { // from class: X.1I3t
        @Override // X.C1I41
        public final void log(String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
        }

        @Override // X.C1I41
        public final void LIZ(WaveInternalException e) {
            Intrinsics.checkNotNullParameter(e, "e");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DefaultReportWay");
            sb.append(" {e.msg} ");
            sb.append(e.getCode());
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    };

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1I41 c1i41 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaveDetail: ");
        sb.append(msg);
        c1i41.log(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(int i, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String code = String.valueOf(i);
        Intrinsics.checkNotNullParameter(code, "code");
        C1I41 c1i41 = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WaveReporter | msg:");
        sb.append(msg);
        c1i41.LIZ(new WaveInternalException(StringBuilderCache.release(sb), code, th));
    }
}
