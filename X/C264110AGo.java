package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264110AGo {

    @SerializedName("item_type")
    public final Integer LIZ;

    @SerializedName(alternate = {"inner_flow_product", "inner_flow_video"}, value = "")
    public final JsonElement LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C264110AGo)) {
            return false;
        }
        C264110AGo c264110AGo = (C264110AGo) obj;
        return Intrinsics.areEqual(this.LIZ, c264110AGo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c264110AGo.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        JsonElement jsonElement = this.LIZIZ;
        return iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcShopInnerFlowMixFullItem(itemType=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonElement LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C264110AGo() {
        this(null, null);
    }

    public C264110AGo(Integer num, JsonElement jsonElement) {
        this.LIZ = num;
        this.LIZIZ = jsonElement;
    }
}
