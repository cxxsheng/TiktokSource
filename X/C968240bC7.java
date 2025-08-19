package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bC7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968240bC7 {

    @SerializedName("query")
    public final JsonObject LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    @SerializedName("sdk")
    public final Number LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968240bC7)) {
            return false;
        }
        C968240bC7 c968240bC7 = (C968240bC7) obj;
        return Intrinsics.areEqual(this.LIZ, c968240bC7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968240bC7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968240bC7.LIZJ);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Number number = this.LIZJ;
        return iHashCode2 + (number != null ? number.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(query=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", sdk=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZ;
    }

    public final Number LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C968240bC7(JsonObject jsonObject, String str, Number number) {
        this.LIZ = jsonObject;
        this.LIZIZ = str;
        this.LIZJ = number;
    }
}
