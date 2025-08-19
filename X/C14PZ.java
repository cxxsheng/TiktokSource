package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14PZ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14PZ {

    @SerializedName("platform_id")
    public final String LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;

    @SerializedName("mode")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14PZ)) {
            return false;
        }
        C14PZ c14pz = (C14PZ) obj;
        return Intrinsics.areEqual(this.LIZ, c14pz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c14pz.LIZIZ) && this.LIZJ == c14pz.LIZJ && Intrinsics.areEqual(this.LIZLLL, c14pz.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        Map<String, Object> map = this.LIZLLL;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalWebShareMode(platformId=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", mode=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C14PZ(String platformId, String str, int i, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(platformId, "platformId");
        this.LIZ = platformId;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = map;
    }
}
