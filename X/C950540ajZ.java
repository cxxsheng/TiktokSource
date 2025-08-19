package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950540ajZ {
    public final List<Integer> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C950540ajZ)) {
            return false;
        }
        C950540ajZ c950540ajZ = (C950540ajZ) obj;
        return Intrinsics.areEqual(this.LIZ, c950540ajZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c950540ajZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c950540ajZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c950540ajZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c950540ajZ.LJ) && Intrinsics.areEqual(this.LJFF, c950540ajZ.LJFF) && Intrinsics.areEqual(this.LJI, c950540ajZ.LJI);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJI;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppointmentInfo(weekdaysArray=");
        sb.append(this.LIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZIZ);
        sb.append(", nickName=");
        sb.append(this.LIZJ);
        sb.append(", scheduleDate=");
        sb.append(this.LIZLLL);
        sb.append(", scheduleTime=");
        sb.append(this.LJ);
        sb.append(", appointmentId=");
        sb.append(this.LJFF);
        sb.append(", enterFromType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C950540ajZ(Integer num, String str, String str2, String str3, Integer num2, Integer num3, List list) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = str3;
        this.LJI = num3;
    }
}
