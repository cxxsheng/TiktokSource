package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20984083v {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("template")
    public final ArrayList<C399790FfC> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20984083v)) {
            return false;
        }
        C20984083v c20984083v = (C20984083v) obj;
        return Intrinsics.areEqual(this.LIZ, c20984083v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20984083v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20984083v.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ArrayList<C399790FfC> arrayList = this.LIZJ;
        return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergedTemplateDetailResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", template=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final ArrayList<C399790FfC> LIZIZ() {
        return this.LIZJ;
    }

    public C20984083v() {
        this(null, null, new ArrayList());
    }

    public C20984083v(Integer num, String str, ArrayList<C399790FfC> arrayList) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = arrayList;
    }
}
