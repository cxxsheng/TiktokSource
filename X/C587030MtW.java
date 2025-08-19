package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587030MtW {

    @SerializedName("page_name_list")
    public final List<String> LIZ;

    @SerializedName("day_show_count")
    public final int LIZIZ;

    @SerializedName("hide_14_show_count")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C587030MtW)) {
            return false;
        }
        C587030MtW c587030MtW = (C587030MtW) obj;
        return Intrinsics.areEqual(this.LIZ, c587030MtW.LIZ) && this.LIZIZ == c587030MtW.LIZIZ && this.LIZJ == c587030MtW.LIZJ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        return ((((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallRefreshGuideConfig(pageNameList=");
        sb.append(this.LIZ);
        sb.append(", dayShowCount=");
        sb.append(this.LIZIZ);
        sb.append(", hideShowCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C587030MtW() {
        this(null, 0, 0);
    }

    public C587030MtW(List<String> list, int i, int i2) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
