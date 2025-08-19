package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02SK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02SK {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("status")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02SK)) {
            return false;
        }
        C02SK c02sk = (C02SK) obj;
        return Intrinsics.areEqual(this.LIZ, c02sk.LIZ) && this.LIZIZ == c02sk.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FPPTaskStruct(name=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C02SK() {
        this(null, 0);
    }

    public C02SK(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
