package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389201Wl {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("active_enter_from_second")
    public final List<String> LIZIZ;

    @SerializedName("inactive_enter_from_second")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389201Wl)) {
            return false;
        }
        C389201Wl c389201Wl = (C389201Wl) obj;
        return Intrinsics.areEqual(this.LIZ, c389201Wl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c389201Wl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c389201Wl.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterFromConfig(name=");
        sb.append(this.LIZ);
        sb.append(", activeEnterFromSecondList=");
        sb.append(this.LIZIZ);
        sb.append(", inactiveEnterFromSecondList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C389201Wl() {
        this(null, null, null);
    }

    public C389201Wl(String str, List<String> list, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
