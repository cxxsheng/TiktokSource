package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DI2, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DI2 {

    @SerializedName("lynx_config")
    public final C0DI3 LIZ;

    @SerializedName("lynx_data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DI2)) {
            return false;
        }
        C0DI2 c0di2 = (C0DI2) obj;
        return Intrinsics.areEqual(this.LIZ, c0di2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0di2.LIZIZ);
    }

    public final int hashCode() {
        C0DI3 c0di3 = this.LIZ;
        int iHashCode = (c0di3 == null ? 0 : c0di3.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxCommonCard(lynxConfig=");
        sb.append(this.LIZ);
        sb.append(", lynxData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0DI3 LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0DI2() {
        this(null, null);
    }

    public C0DI2(C0DI3 c0di3, String str) {
        this.LIZ = c0di3;
        this.LIZIZ = str;
    }
}
