package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484250ocO {

    @SerializedName("reflux_info")
    public final C20719415vh LIZ;

    @SerializedName("panel_info")
    public final C404930FnU LIZIZ;

    @SerializedName("room_info")
    public final Map<String, String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1484250ocO)) {
            return false;
        }
        C1484250ocO c1484250ocO = (C1484250ocO) obj;
        return Intrinsics.areEqual(this.LIZ, c1484250ocO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1484250ocO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1484250ocO.LIZJ);
    }

    public final int hashCode() {
        C20719415vh c20719415vh = this.LIZ;
        int iHashCode = (c20719415vh == null ? 0 : c20719415vh.hashCode()) * 31;
        C404930FnU c404930FnU = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c404930FnU == null ? 0 : c404930FnU.hashCode())) * 31;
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

    public final C404930FnU LIZ() {
        return this.LIZIZ;
    }

    public final C20719415vh LIZIZ() {
        return this.LIZ;
    }

    public C1484250ocO() {
        this(null, null, null);
    }

    public C1484250ocO(C20719415vh c20719415vh, C404930FnU c404930FnU, Map<String, String> map) {
        this.LIZ = c20719415vh;
        this.LIZIZ = c404930FnU;
        this.LIZJ = map;
    }
}
