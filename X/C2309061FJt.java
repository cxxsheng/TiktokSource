package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309061FJt {

    @SerializedName("enable_v2")
    public boolean LIZ;

    @SerializedName("v2_params")
    public C2309031FJq LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309061FJt)) {
            return false;
        }
        C2309061FJt c2309061FJt = (C2309061FJt) obj;
        return this.LIZ == c2309061FJt.LIZ && Intrinsics.areEqual(this.LIZIZ, c2309061FJt.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C2309031FJq c2309031FJq = this.LIZIZ;
        return i + (c2309031FJq == null ? 0 : c2309031FJq.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("V2Config(enableV2=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final C2309031FJq LIZIZ() {
        return this.LIZIZ;
    }

    public C2309061FJt() {
        this(false, new C2309031FJq(2, 8, 3, 6, null, 20, null));
    }

    public C2309061FJt(boolean z, C2309031FJq c2309031FJq) {
        this.LIZ = z;
        this.LIZIZ = c2309031FJq;
    }
}
