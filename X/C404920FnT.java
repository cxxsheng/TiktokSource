package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404920FnT {

    @SerializedName("card_info")
    public final String LIZ;

    @SerializedName("extra_info")
    public final Map<String, Object> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404920FnT)) {
            return false;
        }
        C404920FnT c404920FnT = (C404920FnT) obj;
        return Intrinsics.areEqual(this.LIZ, c404920FnT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404920FnT.LIZIZ);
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

    public final Map<String, Object> LIZIZ() {
        return this.LIZIZ;
    }

    public C404920FnT() {
        this(null, null);
    }

    public C404920FnT(String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
