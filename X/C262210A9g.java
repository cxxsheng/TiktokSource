package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0A9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262210A9g {
    public final String LIZ = "ecom.shop.show_float_layer";
    public final String LIZIZ;
    public final JSONObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C262210A9g)) {
            return false;
        }
        C262210A9g c262210A9g = (C262210A9g) obj;
        return Intrinsics.areEqual(this.LIZ, c262210A9g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c262210A9g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c262210A9g.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        return iHashCode2 + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreFloatLynxEvent(eventBusName=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C262210A9g(String str, JSONObject jSONObject) {
        this.LIZIZ = str;
        this.LIZJ = jSONObject;
    }
}
