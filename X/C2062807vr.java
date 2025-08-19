package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2062807vr {

    @SerializedName("can_switch")
    public final Boolean LIZ;

    @SerializedName("sku_item")
    public final List<Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2062807vr)) {
            return false;
        }
        C2062807vr c2062807vr = (C2062807vr) obj;
        return Intrinsics.areEqual(this.LIZ, c2062807vr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2062807vr.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<Object> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowSKUInfo(canSwitch=");
        sb.append(this.LIZ);
        sb.append(", skuItem=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2062807vr() {
        this(null, null);
    }

    public C2062807vr(Boolean bool, List<Object> list) {
        this.LIZ = bool;
        this.LIZIZ = list;
    }
}
