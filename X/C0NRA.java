package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NRA {

    @SerializedName("show_badge")
    public final Boolean LIZ;

    @SerializedName("badge_message")
    public final String LIZIZ;

    @SerializedName("client_store_parameter")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NRA)) {
            return false;
        }
        C0NRA c0nra = (C0NRA) obj;
        return Intrinsics.areEqual(this.LIZ, c0nra.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nra.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nra.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgeInfo(showBadge=");
        sb.append(this.LIZ);
        sb.append(", toastText=");
        sb.append(this.LIZIZ);
        sb.append(", clientStoreParameter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C0NRA() {
        this(null, null, null);
    }

    public C0NRA(Boolean bool, String str, String str2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
