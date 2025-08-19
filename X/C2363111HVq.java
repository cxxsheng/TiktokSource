package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363111HVq {
    public int LIZ;
    public String LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;
    public Integer LJ;
    public List<C1HW0> LJFF;
    public C2363181HVx LJI;
    public long LJII;
    public long LJIIIIZZ;

    public C2363111HVq() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2363111HVq)) {
            return false;
        }
        C2363111HVq c2363111HVq = (C2363111HVq) obj;
        return this.LIZ == c2363111HVq.LIZ && Intrinsics.areEqual(this.LIZIZ, c2363111HVq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2363111HVq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2363111HVq.LIZLLL) && Intrinsics.areEqual(this.LJ, c2363111HVq.LJ) && Intrinsics.areEqual(this.LJFF, c2363111HVq.LJFF) && Intrinsics.areEqual(this.LJI, c2363111HVq.LJI) && this.LJII == c2363111HVq.LJII && this.LJIIIIZZ == c2363111HVq.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        List<C1HW0> list = this.LJFF;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        C2363181HVx c2363181HVx = this.LJI;
        int iHashCode6 = (iHashCode5 + (c2363181HVx != null ? c2363181HVx.hashCode() : 0)) * 31;
        long j = this.LJII;
        int i2 = (iHashCode6 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIIIZZ;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OLivePhoto(\n            version=");
        sb.append(this.LIZ);
        sb.append("\n            olivePhotoEnable=");
        sb.append(this.LIZJ);
        sb.append("\n            oliveEditorFlag=");
        sb.append(this.LJ);
        sb.append("\n            owner=");
        sb.append((Object) this.LIZIZ);
        sb.append(",\n            images=");
        sb.append(this.LJFF);
        sb.append(", \n            microVideo=");
        sb.append(this.LJI);
        sb.append(", \n            coverTimeInUs=");
        sb.append(this.LJII);
        sb.append(",\n            primaryImageTimeInUs=");
        sb.append(this.LJIIIIZZ);
        sb.append("\n            )");
        return StringBuilderCache.release(sb);
    }

    public C2363111HVq(Object obj) {
        this.LIZ = 1;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = 0L;
        this.LJIIIIZZ = -1L;
        Logger.getLogger("OLivePhoto");
    }
}
