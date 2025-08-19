package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505710Jle {

    @SerializedName("capability_key")
    public final JsonArray LIZ;

    @SerializedName("capability_extra_v2")
    public final JsonElement LIZIZ;

    @SerializedName("template_id")
    public final String LIZJ;

    @SerializedName("request_source")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505710Jle)) {
            return false;
        }
        C505710Jle c505710Jle = (C505710Jle) obj;
        return Intrinsics.areEqual(this.LIZ, c505710Jle.LIZ) && Intrinsics.areEqual(this.LIZIZ, c505710Jle.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c505710Jle.LIZJ) && this.LIZLLL == c505710Jle.LIZLLL;
    }

    public final int hashCode() {
        JsonArray jsonArray = this.LIZ;
        int iHashCode = (jsonArray == null ? 0 : jsonArray.hashCode()) * 31;
        JsonElement jsonElement = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str = this.LIZJ;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XtShareIdReq(capabilities=");
        sb.append(this.LIZ);
        sb.append(", anchorExtra=");
        sb.append(this.LIZIZ);
        sb.append(", templateId=");
        sb.append(this.LIZJ);
        sb.append(", requestSource=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C505710Jle() {
        this(null, null, null, 2);
    }

    public C505710Jle(JsonArray jsonArray, JsonElement jsonElement, String str, int i) {
        this.LIZ = jsonArray;
        this.LIZIZ = jsonElement;
        this.LIZJ = str;
        this.LIZLLL = i;
    }
}
