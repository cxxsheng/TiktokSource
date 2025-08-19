package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1834290xiy {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1834290xiy)) {
            return false;
        }
        C1834290xiy c1834290xiy = (C1834290xiy) obj;
        return Intrinsics.areEqual(this.LIZ, c1834290xiy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1834290xiy.LIZIZ) && this.LIZJ == c1834290xiy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1834290xiy.LIZLLL) && Intrinsics.areEqual(this.LJ, c1834290xiy.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL.hashCode()) * 31;
        Map<String, String> map = this.LJ;
        return iHashCode2 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ManagerFunctionInfo(path=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", ext=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1834290xiy(String path, long j, String scene, String enterFrom, Map map) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = path;
        this.LIZIZ = scene;
        this.LIZJ = j;
        this.LIZLLL = enterFrom;
        this.LJ = map;
    }
}
