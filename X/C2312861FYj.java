package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312861FYj {

    @SerializedName("last_atmosphere_info_ui_data")
    public final C2312901FYn LIZ;

    @SerializedName("curr_atmosphere_info_ui_data")
    public final C2312901FYn LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2312861FYj)) {
            return false;
        }
        C2312861FYj c2312861FYj = (C2312861FYj) obj;
        return Intrinsics.areEqual(this.LIZ, c2312861FYj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2312861FYj.LIZIZ);
    }

    public final int hashCode() {
        C2312901FYn c2312901FYn = this.LIZ;
        int iHashCode = (c2312901FYn == null ? 0 : c2312901FYn.hashCode()) * 31;
        C2312901FYn c2312901FYn2 = this.LIZIZ;
        return iHashCode + (c2312901FYn2 != null ? c2312901FYn2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SellAtmosphereUiDataWrapper(lastAtmosphereUiData=");
        sb.append(this.LIZ);
        sb.append(", atmosphereUiData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2312901FYn LIZ() {
        return this.LIZIZ;
    }

    public C2312861FYj() {
        this(null, null);
    }

    public C2312861FYj(C2312901FYn c2312901FYn, C2312901FYn c2312901FYn2) {
        this.LIZ = c2312901FYn;
        this.LIZIZ = c2312901FYn2;
    }
}
