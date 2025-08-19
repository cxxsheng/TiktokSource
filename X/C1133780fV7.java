package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133780fV7 {

    @SerializedName("color")
    public final String LIZ;

    @SerializedName("alpha")
    public final Float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133780fV7)) {
            return false;
        }
        C1133780fV7 c1133780fV7 = (C1133780fV7) obj;
        return Intrinsics.areEqual(this.LIZ, c1133780fV7.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1133780fV7.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Float f = this.LIZIZ;
        return iHashCode + (f != null ? f.hashCode() : 0);
    }

    public final Float LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1133780fV7() {
        this(null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundStroke(color=");
        sb.append(this.LIZ);
        sb.append(", alpha=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1133780fV7(String str, Float f) {
        this.LIZ = str;
        this.LIZIZ = f;
    }
}
