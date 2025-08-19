package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02aX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C656602aX {

    @SerializedName("first_party_domain_config")
    public final JsonObject LIZ;

    @SerializedName("first_party_domain_block_list_config")
    public final JsonObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C656602aX)) {
            return false;
        }
        C656602aX c656602aX = (C656602aX) obj;
        return Intrinsics.areEqual(this.LIZ, c656602aX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c656602aX.LIZIZ);
    }

    public final int hashCode() {
        JsonObject jsonObject = this.LIZ;
        int iHashCode = (jsonObject == null ? 0 : jsonObject.hashCode()) * 31;
        JsonObject jsonObject2 = this.LIZIZ;
        return iHashCode + (jsonObject2 != null ? jsonObject2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenForGoodH5Config(firstPartyDomainConfig=");
        sb.append(this.LIZ);
        sb.append(", firstPartyDomainBlockListConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZ;
    }

    public C656602aX() {
        this(null, null);
    }

    public C656602aX(JsonObject jsonObject, JsonObject jsonObject2) {
        this.LIZ = jsonObject;
        this.LIZIZ = jsonObject2;
    }
}
