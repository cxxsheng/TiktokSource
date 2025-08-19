package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966080b8d {

    @SerializedName("entrance_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final JsonElement LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966080b8d)) {
            return false;
        }
        C966080b8d c966080b8d = (C966080b8d) obj;
        return Intrinsics.areEqual(this.LIZ, c966080b8d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966080b8d.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonElement jsonElement = this.LIZIZ;
        return iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopCornerEntranceData(entranceId=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final JsonElement LIZIZ() {
        return this.LIZIZ;
    }

    public C966080b8d() {
        this(null, null);
    }

    public C966080b8d(String str, JsonElement jsonElement) {
        this.LIZ = str;
        this.LIZIZ = jsonElement;
    }
}
