package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965810b8C {

    @SerializedName("func_field")
    public final JsonObject LIZ;

    @SerializedName("raw_config")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965810b8C)) {
            return false;
        }
        C965810b8C c965810b8C = (C965810b8C) obj;
        return Intrinsics.areEqual(this.LIZ, c965810b8C.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965810b8C.LIZIZ);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageStaticData(quickEntry=");
        sb.append(this.LIZ);
        sb.append(", rawConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C965810b8C() {
        this(null, null);
    }

    public C965810b8C(JsonObject jsonObject, String str) {
        this.LIZ = jsonObject;
        this.LIZIZ = str;
    }
}
