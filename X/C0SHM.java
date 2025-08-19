package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHM, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHM {
    public final Float LIZ;
    public final Boolean LIZIZ;
    public final boolean LIZJ;
    public final C0SHN LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SHM)) {
            return false;
        }
        C0SHM c0shm = (C0SHM) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c0shm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0shm.LIZIZ) && this.LIZJ == c0shm.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0shm.LIZLLL);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C0SHN c0shn = this.LIZLLL;
        return iHashCode2 + (c0shn != null ? c0shn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeSpeedParam(speed=");
        sb.append(this.LIZ);
        sb.append(", changeTone=");
        sb.append(this.LIZIZ);
        sb.append(", keepPlay=");
        sb.append(this.LIZJ);
        sb.append(", listener=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SHM(Float f, Boolean bool, boolean z, C0SKS c0sks) {
        this.LIZ = f;
        this.LIZIZ = bool;
        this.LIZJ = z;
        this.LIZLLL = c0sks;
    }
}
