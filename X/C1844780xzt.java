package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844780xzt {

    @SerializedName("share_list")
    public final List<C1082790eAs> LIZ;

    @SerializedName("save_time")
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844780xzt)) {
            return false;
        }
        C1844780xzt c1844780xzt = (C1844780xzt) obj;
        return Intrinsics.areEqual(this.LIZ, c1844780xzt.LIZ) && this.LIZIZ == c1844780xzt.LIZIZ;
    }

    public final int hashCode() {
        List<C1082790eAs> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        return (iHashCode * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRecentShareInfo(shareList=");
        sb.append(this.LIZ);
        sb.append(", saveTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final List<C1082790eAs> LIZIZ() {
        return this.LIZ;
    }

    public C1844780xzt() {
        this(null, -1L);
    }

    public C1844780xzt(List<C1082790eAs> list, long j) {
        this.LIZ = list;
        this.LIZIZ = j;
    }
}
