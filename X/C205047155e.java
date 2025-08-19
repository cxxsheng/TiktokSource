package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.155e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205047155e {

    @SerializedName("bg_color")
    public final List<String> LIZ;

    @SerializedName("font_color")
    public final String LIZIZ;

    @SerializedName("border_color")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C205047155e)) {
            return false;
        }
        C205047155e c205047155e = (C205047155e) obj;
        return Intrinsics.areEqual(this.LIZ, c205047155e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c205047155e.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c205047155e.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIConfigColorStatus(bgColor=");
        sb.append(this.LIZ);
        sb.append(", fontColor=");
        sb.append(this.LIZIZ);
        sb.append(", borderColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C205047155e() {
        this(null, null, null);
    }

    public C205047155e(List<String> list, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
