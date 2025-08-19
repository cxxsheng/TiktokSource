package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G00, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G00 {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("container_data")
    public final JsonObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G00)) {
            return false;
        }
        C0G00 c0g00 = (C0G00) obj;
        return Intrinsics.areEqual(this.LIZ, c0g00.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g00.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        JsonObject jsonObject = this.LIZIZ;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerContainer(type=");
        sb.append(this.LIZ);
        sb.append(", containerData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public C0G00() {
        this(null, null);
    }

    public C0G00(Integer num, JsonObject jsonObject) {
        this.LIZ = num;
        this.LIZIZ = jsonObject;
    }
}
