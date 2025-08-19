package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603660NfF {

    @SerializedName("allow_list")
    public final JsonObject LIZ;

    @SerializedName("default")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C603660NfF)) {
            return false;
        }
        C603660NfF c603660NfF = (C603660NfF) obj;
        return Intrinsics.areEqual(this.LIZ, c603660NfF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c603660NfF.LIZIZ);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabSetting(allowList=");
        sb.append(this.LIZ);
        sb.append(", default=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C603660NfF() {
        this(null, null);
    }

    public C603660NfF(JsonObject jsonObject, Integer num) {
        this.LIZ = jsonObject;
        this.LIZIZ = num;
    }
}
