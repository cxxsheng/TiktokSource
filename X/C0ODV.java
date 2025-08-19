package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ODV, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ODV {

    @SerializedName("is_show")
    public final Boolean LIZ;

    @SerializedName("tab_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ODV)) {
            return false;
        }
        C0ODV c0odv = (C0ODV) obj;
        return Intrinsics.areEqual(this.LIZ, c0odv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0odv.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideLabelResult(isShow=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C0ODV() {
        this(null, null);
    }

    public C0ODV(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
