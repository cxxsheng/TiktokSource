package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018760cVb {

    @SerializedName("actionType")
    public final String LIZ;

    @SerializedName("actionParams")
    public final JsonObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018760cVb)) {
            return false;
        }
        C1018760cVb c1018760cVb = (C1018760cVb) obj;
        return Intrinsics.areEqual(this.LIZ, c1018760cVb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1018760cVb.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        JsonObject jsonObject = this.LIZIZ;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionInfo(actionType=");
        sb.append(this.LIZ);
        sb.append(", actionParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1018760cVb() {
        this(null, null);
    }

    public C1018760cVb(String str, JsonObject jsonObject) {
        this.LIZ = str;
        this.LIZIZ = jsonObject;
    }
}
