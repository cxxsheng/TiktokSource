package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVZ {
    public final long LIZ;
    public final long LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final Map<String, Long> LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UVZ) {
            return CheckNpe.checkEqual(((C0UVZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MemoryDetailInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C0UVZ() {
        this("", 0L, 0L, 0L, new LinkedHashMap());
    }

    public C0UVZ(String scene, long j, long j2, long j3, Map memoryInfo) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = scene;
        this.LIZLLL = j3;
        this.LJ = memoryInfo;
    }
}
