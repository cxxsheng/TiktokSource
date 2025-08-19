package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.account.log.util.IProfiler;
import com.bytedance.sdk.account.log.util.LogFormatter;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC803730VYa implements IProfiler {
    public volatile C803750VYc LIZ;

    public final void LIZIZ() {
        C803750VYc c803750VYc;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jNanoTime = System.nanoTime();
        synchronized (this) {
            c803750VYc = this.LIZ;
            this.LIZ = new C803750VYc(new C803740VYb(System.currentTimeMillis(), System.nanoTime()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Checkpoint] ");
        sb.append("Init");
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        if (c803750VYc != null) {
            C803740VYb c803740VYb = c803750VYc.LIZIZ;
            C619910ODa c619910ODa = new C619910ODa(jCurrentTimeMillis - c803740VYb.LIZ, jNanoTime - c803740VYb.LIZIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append("\n  >> last checkpoint: ");
            sb2.append(c803750VYc.LIZ);
            sb2.append(" Duration: ");
            sb2.append(c619910ODa);
            strRelease = StringBuilderCache.release(sb2);
        }
        LIZJ(0, strRelease);
    }

    public static void LIZJ(int i, String str) {
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Profiler/");
                sb.append("TTAccountInit");
                C0VYC.LIZLLL(StringBuilderCache.release(sb), str);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Profiler/");
            sb2.append("TTAccountInit");
            C0VYC.LIZJ(StringBuilderCache.release(sb2), str, null);
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Profiler/");
        sb3.append("TTAccountInit");
        C0VYC.LIZ.LIZ(5, StringBuilderCache.release(sb3), str, null);
    }

    @Override // com.bytedance.sdk.account.log.util.IProfiler
    public final void LIZ(String str, int i, Pair... pairArr) {
        boolean z;
        Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
        C803750VYc c803750VYc = this.LIZ;
        C803740VYb c803740VYb = new C803740VYb(System.currentTimeMillis(), System.nanoTime());
        StringBuilder sb = new StringBuilder();
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[Record] ");
                sb2.append(str);
                sb.append(StringBuilderCache.release(sb2));
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[ERROR] ");
                sb3.append(str);
                sb.append(StringBuilderCache.release(sb3));
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[WARN] ");
            sb4.append(str);
            sb.append(StringBuilderCache.release(sb4));
        }
        if (pairArr2.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            sb.append("\n");
            StringBuilder sb5 = new StringBuilder();
            for (Pair pair : pairArr2) {
                String str2 = (String) pair.getFirst();
                Object second = pair.getSecond();
                sb5.append(str2);
                sb5.append(" = ");
                sb5.append(LogFormatter.LIZIZ(str2.length() + 3, LogFormatter.LIZ(second)));
                sb5.append("\n");
            }
            String string = sb5.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            sb.append(string);
        }
        if (c803750VYc != null) {
            C803740VYb c803740VYb2 = c803750VYc.LIZIZ;
            C619910ODa c619910ODa = new C619910ODa(c803740VYb.LIZ - c803740VYb2.LIZ, c803740VYb.LIZIZ - c803740VYb2.LIZIZ);
            sb.append("\n  >> Time elapsed since ");
            sb.append(c803750VYc.LIZ);
            sb.append(": ");
            sb.append(c619910ODa);
        }
        String string2 = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "sb.toString()");
        LIZJ(i, string2);
    }
}
