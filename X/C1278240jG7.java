package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jG7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278240jG7 {
    public final long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public StackTraceElement[] LIZLLL;
    public boolean LJ;

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QMonitorEntity(key=");
        sb.append(this.LIZ);
        sb.append(", start=");
        sb.append(this.LIZIZ);
        sb.append(", end=");
        sb.append(this.LIZJ);
        sb.append(", stack=");
        StackTraceElement[] stackTraceElementArr = this.LIZLLL;
        if (stackTraceElementArr != null) {
            string = Arrays.toString(stackTraceElementArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", error=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1278240jG7(long j) {
        this.LIZ = j;
    }
}
