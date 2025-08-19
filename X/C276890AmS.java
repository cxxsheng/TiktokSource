package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276890AmS {

    @SerializedName("black_list")
    public List<String> LIZ;

    @SerializedName("multi_list")
    public List<String> LIZIZ;

    @SerializedName("single_list")
    public List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C276890AmS)) {
            return false;
        }
        C276890AmS c276890AmS = (C276890AmS) obj;
        return Intrinsics.areEqual(this.LIZ, c276890AmS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c276890AmS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c276890AmS.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackRoomListSettingConfig(blackList=");
        sb.append(this.LIZ);
        sb.append(", multiList=");
        sb.append(this.LIZIZ);
        sb.append(", singleList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C276890AmS() {
        this(null, null, null);
    }

    public C276890AmS(List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
