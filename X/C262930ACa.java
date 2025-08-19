package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ACa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262930ACa {

    @SerializedName("image_id")
    public final Integer LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C262930ACa) && Intrinsics.areEqual(this.LIZ, ((C262930ACa) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetCharacterRequest(imageId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C262930ACa() {
        this(null);
    }

    public C262930ACa(Integer num) {
        this.LIZ = num;
    }
}
