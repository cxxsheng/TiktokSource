package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484200ocJ {

    @SerializedName("reflux_info")
    public final C20719215vf LIZ;

    @SerializedName("panel_info")
    public final C404910FnS LIZIZ;

    @SerializedName("room_info")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484200ocJ)) {
            return false;
        }
        C1484200ocJ c1484200ocJ = (C1484200ocJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1484200ocJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1484200ocJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1484200ocJ.LIZJ);
    }

    public final int hashCode() {
        C20719215vf c20719215vf = this.LIZ;
        int iHashCode = (c20719215vf == null ? 0 : c20719215vf.hashCode()) * 31;
        C404910FnS c404910FnS = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c404910FnS == null ? 0 : c404910FnS.hashCode())) * 31;
        Map<String, String> map = this.LIZJ;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareCouponShareInfo(refluxInfo=");
        sb.append(this.LIZ);
        sb.append(", panelInfo=");
        sb.append(this.LIZIZ);
        sb.append(", roomInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C404910FnS LIZ() {
        return this.LIZIZ;
    }

    public C1484200ocJ() {
        this(null, null, null);
    }

    public C1484200ocJ(C20719215vf c20719215vf, C404910FnS c404910FnS, Map<String, String> map) {
        this.LIZ = c20719215vf;
        this.LIZIZ = c404910FnS;
        this.LIZJ = map;
    }
}
