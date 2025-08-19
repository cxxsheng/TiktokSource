package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999000bzj {
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final int LIZLLL;
    public Long LJ;
    public Boolean LJFF;
    public Long LJI;
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C999000bzj)) {
            return false;
        }
        C999000bzj c999000bzj = (C999000bzj) obj;
        return Intrinsics.areEqual(this.LIZ, c999000bzj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c999000bzj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c999000bzj.LIZJ) && this.LIZLLL == c999000bzj.LIZLLL;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        return ((iHashCode2 + (l2 != null ? l2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FirstReminderMobData(skyLightTimes=");
        sb.append(this.LIZ);
        sb.append(", firstDiamondShowTime=");
        sb.append(this.LIZIZ);
        sb.append(", skyLightCloseTime=");
        sb.append(this.LIZJ);
        sb.append(", triggerType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C999000bzj(Long l, Long l2, int i, Integer num) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = i;
    }
}
