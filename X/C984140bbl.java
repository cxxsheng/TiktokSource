package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984140bbl {

    @SerializedName("actions")
    public final List<String> LIZ;

    @SerializedName("object_type")
    public final String LIZIZ;

    @SerializedName("object_index")
    public final String LIZJ;

    @SerializedName("object_svr_data")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C984140bbl)) {
            return false;
        }
        C984140bbl c984140bbl = (C984140bbl) obj;
        return Intrinsics.areEqual(this.LIZ, c984140bbl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c984140bbl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c984140bbl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c984140bbl.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyInfo(actions=");
        sb.append(this.LIZ);
        sb.append(", objectType=");
        sb.append(this.LIZIZ);
        sb.append(", objectIndex=");
        sb.append(this.LIZJ);
        sb.append(", objectSvrData=");
        sb.append(this.LIZLLL);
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
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C984140bbl() {
        this(null, null, null, null);
    }

    public C984140bbl(List<String> list, String str, String str2, String str3) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
