package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407920FsJ {

    @SerializedName("pitaya_enable")
    public final int LIZ;

    @SerializedName("bizcode_list")
    public final List<String> LIZIZ;

    @SerializedName("poi_smart_preload_switch")
    public final int LIZJ;

    @SerializedName("poi_smart_preload_api_valid_time")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407920FsJ)) {
            return false;
        }
        C407920FsJ c407920FsJ = (C407920FsJ) obj;
        return this.LIZ == c407920FsJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c407920FsJ.LIZIZ) && this.LIZJ == c407920FsJ.LIZJ && this.LIZLLL == c407920FsJ.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZJ) * 31;
        long j = this.LIZLLL;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchLifePagePreloadConfig(pitayaEnable=");
        sb.append(this.LIZ);
        sb.append(", bizcodeList=");
        sb.append(this.LIZIZ);
        sb.append(", switch=");
        sb.append(this.LIZJ);
        sb.append(", validTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public C407920FsJ() {
        this(0, new ArrayList(), 0, 0L);
    }

    public C407920FsJ(int i, List<String> list, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = i2;
        this.LIZLLL = j;
    }
}
