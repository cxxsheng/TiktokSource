package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103130ehg {

    @SerializedName("video_type")
    public final List<String> LIZ;

    @SerializedName("page")
    public final List<String> LIZIZ;

    @SerializedName("video_state")
    public final C1101940efl LIZJ;

    @SerializedName("host_info")
    public final C1104520ejv LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103130ehg)) {
            return false;
        }
        C1103130ehg c1103130ehg = (C1103130ehg) obj;
        return Intrinsics.areEqual(this.LIZ, c1103130ehg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1103130ehg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1103130ehg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1103130ehg.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1101940efl c1101940efl = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1101940efl == null ? 0 : c1101940efl.hashCode())) * 31;
        C1104520ejv c1104520ejv = this.LIZLLL;
        return iHashCode3 + (c1104520ejv != null ? c1104520ejv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskRule(videoType=");
        sb.append(this.LIZ);
        sb.append(", page=");
        sb.append(this.LIZIZ);
        sb.append(", videoState=");
        sb.append(this.LIZJ);
        sb.append(", hostInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1104520ejv LIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final C1101940efl LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZ;
    }

    public C1103130ehg() {
        this(null, null, null, null);
    }

    public C1103130ehg(List<String> list, List<String> list2, C1101940efl c1101940efl, C1104520ejv c1104520ejv) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = c1101940efl;
        this.LIZLLL = c1104520ejv;
    }
}
