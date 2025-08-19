package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G01, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G01 {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final JsonObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G01)) {
            return false;
        }
        C0G01 c0g01 = (C0G01) obj;
        return Intrinsics.areEqual(this.LIZ, c0g01.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g01.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g01.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Param(type=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0G01(String type, String str, JsonObject extra) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = type;
        this.LIZIZ = str;
        this.LIZJ = extra;
    }
}
