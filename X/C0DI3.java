package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DI3, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DI3 {

    @SerializedName("lynx_schema")
    public final String LIZ;

    @SerializedName("predict_height")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DI3)) {
            return false;
        }
        C0DI3 c0di3 = (C0DI3) obj;
        return Intrinsics.areEqual(this.LIZ, c0di3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0di3.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxConfig(lynxSchema=");
        sb.append(this.LIZ);
        sb.append(", predictHeight=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C0DI3() {
        this(null, null);
    }

    public C0DI3(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
