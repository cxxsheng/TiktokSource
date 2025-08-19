package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920980Zxt {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public long LJ;
    public String LJFF;
    public boolean LJI;
    public long LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;
    public final Map<String, String> LJIIJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomId: ");
        sb.append(this.LIZ);
        sb.append(", enterFromMerge: ");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod: ");
        sb.append(this.LIZJ);
        sb.append(", duration: ");
        sb.append(this.LJ);
        sb.append(", canReport: ");
        sb.append(this.LJI);
        sb.append(", storeParams: ");
        sb.append(this.LJIIJ);
        return StringBuilderCache.release(sb);
    }

    public C920980Zxt(long j, String enterFromMerge, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = j;
        this.LIZIZ = enterFromMerge;
        this.LIZJ = enterMethod;
        this.LIZLLL = "";
        this.LJFF = "";
        this.LJIIIIZZ = "0";
        this.LJIIIZ = "android_killapp";
        this.LJIIJ = new LinkedHashMap();
    }
}
