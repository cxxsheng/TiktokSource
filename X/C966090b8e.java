package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966090b8e {

    @SerializedName("task_coefficient_for_scene")
    public JsonElement LIZ;

    @SerializedName("task_coefficient_for_aweme_type")
    public JsonElement LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966090b8e)) {
            return false;
        }
        C966090b8e c966090b8e = (C966090b8e) obj;
        return Intrinsics.areEqual(this.LIZ, c966090b8e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966090b8e.LIZIZ);
    }

    public final int hashCode() {
        JsonElement jsonElement = this.LIZ;
        int iHashCode = (jsonElement == null ? 0 : jsonElement.hashCode()) * 31;
        JsonElement jsonElement2 = this.LIZIZ;
        return iHashCode + (jsonElement2 != null ? jsonElement2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskProgress(pageRate=");
        sb.append(this.LIZ);
        sb.append(", typeRate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonElement LIZ() {
        return this.LIZ;
    }

    public final JsonElement LIZIZ() {
        return this.LIZIZ;
    }

    public C966090b8e() {
        this(null, null);
    }

    public C966090b8e(JsonElement jsonElement, JsonElement jsonElement2) {
        this.LIZ = jsonElement;
        this.LIZIZ = jsonElement2;
    }
}
