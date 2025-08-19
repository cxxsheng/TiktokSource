package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103120ehf {

    @SerializedName("video_type")
    public List<String> LIZ;

    @SerializedName("page")
    public List<String> LIZIZ;

    @SerializedName("host_info")
    public final C1104520ejv LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103120ehf)) {
            return false;
        }
        C1103120ehf c1103120ehf = (C1103120ehf) obj;
        return Intrinsics.areEqual(this.LIZ, c1103120ehf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103120ehf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103120ehf.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1104520ejv c1104520ejv = this.LIZJ;
        return iHashCode2 + (c1104520ejv != null ? c1104520ejv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EvadeRule(videoType=");
        sb.append(this.LIZ);
        sb.append(", page=");
        sb.append(this.LIZIZ);
        sb.append(", hostInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104520ejv LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C1103120ehf() {
        this(null, null, new C1104520ejv(true, true, null, true, null));
    }

    public final void LIZLLL(List<String> list) {
        this.LIZ = list;
    }

    public C1103120ehf(List<String> list, List<String> list2, C1104520ejv c1104520ejv) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c1104520ejv;
    }
}
