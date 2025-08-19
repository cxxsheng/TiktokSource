package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A9D, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A9D {

    @SerializedName("action_type")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("close_delay_ms")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0A9D)) {
            return false;
        }
        C0A9D c0a9d = (C0A9D) obj;
        return Intrinsics.areEqual(this.LIZ, c0a9d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0a9d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0a9d.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowPopupActionDTO(actionType=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", closeDelayMs=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0A9D(String str, String str2, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
    }
}
