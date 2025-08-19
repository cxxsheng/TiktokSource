package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484240ocN {

    @SerializedName("reflux_info")
    public final C20719315vg LIZ;

    @SerializedName("panel_info")
    public final C404920FnT LIZIZ;

    @SerializedName("room_info")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484240ocN)) {
            return false;
        }
        C1484240ocN c1484240ocN = (C1484240ocN) obj;
        return Intrinsics.areEqual(this.LIZ, c1484240ocN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1484240ocN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1484240ocN.LIZJ);
    }

    public final int hashCode() {
        C20719315vg c20719315vg = this.LIZ;
        int iHashCode = (c20719315vg == null ? 0 : c20719315vg.hashCode()) * 31;
        C404920FnT c404920FnT = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c404920FnT == null ? 0 : c404920FnT.hashCode())) * 31;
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

    public final C404920FnT LIZ() {
        return this.LIZIZ;
    }

    public C1484240ocN() {
        this(null, null, null);
    }

    public C1484240ocN(C20719315vg c20719315vg, C404920FnT c404920FnT, Map<String, String> map) {
        this.LIZ = c20719315vg;
        this.LIZIZ = c404920FnT;
        this.LIZJ = map;
    }
}
