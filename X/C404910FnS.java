package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404910FnS {

    @SerializedName("card_info")
    public final String LIZ;

    @SerializedName("extra_info")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404910FnS)) {
            return false;
        }
        C404910FnS c404910FnS = (C404910FnS) obj;
        return Intrinsics.areEqual(this.LIZ, c404910FnS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404910FnS.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePanelInfo(cardInfo=");
        sb.append(this.LIZ);
        sb.append(", extraInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C404910FnS() {
        this(null, null);
    }

    public C404910FnS(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
