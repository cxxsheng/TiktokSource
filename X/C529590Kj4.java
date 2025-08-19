package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529590Kj4 {

    @SerializedName("signature")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZIZ;

    @SerializedName("is_custom")
    public final Boolean LIZJ;

    @SerializedName("update_time")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529590Kj4)) {
            return false;
        }
        C529590Kj4 c529590Kj4 = (C529590Kj4) obj;
        return Intrinsics.areEqual(this.LIZ, c529590Kj4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529590Kj4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c529590Kj4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c529590Kj4.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZLLL;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArchiveData(signature=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(", isCustom=");
        sb.append(this.LIZJ);
        sb.append(", updateTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C529590Kj4() {
        this(null, null, null, null);
    }

    public C529590Kj4(String str, String str2, Boolean bool, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = l;
    }
}
