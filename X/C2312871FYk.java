package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312871FYk {

    @SerializedName("last_atmosphere_info_ui_data")
    public final C2312911FYo LIZ;

    @SerializedName("curr_atmosphere_info_ui_data")
    public final C2312911FYo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2312871FYk)) {
            return false;
        }
        C2312871FYk c2312871FYk = (C2312871FYk) obj;
        return Intrinsics.areEqual(this.LIZ, c2312871FYk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2312871FYk.LIZIZ);
    }

    public final int hashCode() {
        C2312911FYo c2312911FYo = this.LIZ;
        int iHashCode = (c2312911FYo == null ? 0 : c2312911FYo.hashCode()) * 31;
        C2312911FYo c2312911FYo2 = this.LIZIZ;
        return iHashCode + (c2312911FYo2 != null ? c2312911FYo2.hashCode() : 0);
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

    public final C2312911FYo LIZ() {
        return this.LIZIZ;
    }

    public C2312871FYk() {
        this(null, null);
    }

    public C2312871FYk(C2312911FYo c2312911FYo, C2312911FYo c2312911FYo2) {
        this.LIZ = c2312911FYo;
        this.LIZIZ = c2312911FYo2;
    }
}
