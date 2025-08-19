package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FT9, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FT9 {
    public Integer LIZ;
    public Integer LIZIZ;
    public List<User> LIZJ;
    public List<User> LIZLLL;
    public List<String> LJ;
    public List<String> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1FT9() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FT9)) {
            return false;
        }
        C1FT9 c1ft9 = (C1FT9) obj;
        return Intrinsics.areEqual(this.LIZ, c1ft9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1ft9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1ft9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1ft9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1ft9.LJ) && Intrinsics.areEqual(this.LJFF, c1ft9.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<User> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<User> list2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJFF;
        return iHashCode5 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionCheckData(permission=");
        sb.append(this.LIZ);
        sb.append(", storyPermission=");
        sb.append(this.LIZIZ);
        sb.append(", excludeUserList=");
        sb.append(this.LIZJ);
        sb.append(", partSeeUserList=");
        sb.append(this.LIZLLL);
        sb.append(", storyExcludeUidList=");
        sb.append(this.LJ);
        sb.append(", dontShareUidList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1FT9 LIZ(C1FT9 c1ft9) {
        return new C1FT9(c1ft9.LIZ, c1ft9.LIZIZ, c1ft9.LIZJ, c1ft9.LIZLLL, c1ft9.LJ, c1ft9.LJFF);
    }

    public C1FT9(Integer num, Integer num2, List<User> list, List<User> list2, List<String> list3, List<String> list4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
        this.LJFF = list4;
    }

    public /* synthetic */ C1FT9(Integer num, Integer num2, List list, List list2, List list3, List list4, int i) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : list3, (i & 32) == 0 ? list4 : null);
    }
}
