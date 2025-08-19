package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8271034w {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_all")
    public final boolean LIZIZ;

    @SerializedName("enable_group_name_list_when_disable_all")
    public final List<String> LIZJ;

    @SerializedName("disable_group_name_list_when_enable_all")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8271034w)) {
            return false;
        }
        C8271034w c8271034w = (C8271034w) obj;
        return this.LIZ == c8271034w.LIZ && this.LIZIZ == c8271034w.LIZIZ && Intrinsics.areEqual(this.LIZJ, c8271034w.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c8271034w.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LIZJ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZLLL;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TetrisComponentRefactorConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableAll=");
        sb.append(this.LIZIZ);
        sb.append(", groupNameList=");
        sb.append(this.LIZJ);
        sb.append(", disableGroupNameList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C8271034w() {
        this(false, false, null, null);
    }

    public C8271034w(boolean z, boolean z2, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
