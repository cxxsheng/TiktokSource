package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696980RFl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("shoot_way")
    public final List<String> LIZIZ;

    @SerializedName("support_tab")
    public final List<String> LIZJ;

    @SerializedName("support_special_plus")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C696980RFl)) {
            return false;
        }
        C696980RFl c696980RFl = (C696980RFl) obj;
        return this.LIZ == c696980RFl.LIZ && Intrinsics.areEqual(this.LIZIZ, c696980RFl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c696980RFl.LIZJ) && this.LIZLLL == c696980RFl.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZIZ);
        sb.append(", supportTab=");
        sb.append(this.LIZJ);
        sb.append(", supportSpecialPlus=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C696980RFl() {
        this(false, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public C696980RFl(boolean z, List<String> list, List<String> list2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z2;
    }
}
