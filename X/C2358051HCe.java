package X;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358051HCe {
    public final long LIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public StackTraceElement[] LJII;
    public boolean LJIIIIZZ;
    public String LIZIZ = "other";
    public String LJIIIZ = "";
    public String LJIIJ = "";

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("SearchEntity(type=");
        sb.append(this.LIZIZ);
        sb.append(", key=");
        sb.append(this.LIZ);
        sb.append(", traceId=");
        sb.append(this.LJIIJ);
        sb.append(", start=");
        sb.append(this.LIZJ);
        sb.append(", realStart=");
        sb.append(this.LIZLLL);
        sb.append(", end=");
        sb.append(this.LJ);
        sb.append(", realEnd=");
        sb.append(this.LJFF);
        sb.append(", cost=");
        sb.append(this.LJI);
        sb.append(", stack=");
        StackTraceElement[] stackTraceElementArr = this.LJII;
        if (stackTraceElementArr != null) {
            string = Arrays.toString(stackTraceElementArr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(", error=");
        sb.append(this.LJIIIIZZ);
        sb.append(", msg=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return sb.toString();
    }

    public C2358051HCe(long j) {
        this.LIZ = j;
    }
}
