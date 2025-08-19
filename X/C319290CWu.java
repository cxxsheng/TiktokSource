package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319290CWu {

    @SerializedName("ohr_hande_strategy")
    public final String LIZ;

    @SerializedName("ohr_page_name")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319290CWu)) {
            return false;
        }
        C319290CWu c319290CWu = (C319290CWu) obj;
        return Intrinsics.areEqual(this.LIZ, c319290CWu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319290CWu.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallSmartOHRInfo(ohrHandeStrategy=");
        sb.append(this.LIZ);
        sb.append(", ohrPageName=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C319290CWu() {
        this(null, null);
    }

    public C319290CWu(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
