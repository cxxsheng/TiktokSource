package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C364101Mu {

    @SerializedName("accesskey")
    public final String LIZ;

    @SerializedName("groups")
    public final List<String> LIZIZ;

    @SerializedName("channels")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C364101Mu)) {
            return false;
        }
        C364101Mu c364101Mu = (C364101Mu) obj;
        return Intrinsics.areEqual(this.LIZ, c364101Mu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c364101Mu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c364101Mu.LIZJ);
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
        sb.append("WhiteListDetail(accesskey=");
        sb.append(this.LIZ);
        sb.append(", groups=");
        sb.append(this.LIZIZ);
        sb.append(", channels=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C364101Mu() {
        this("", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C364101Mu(String str, List<String> list, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
