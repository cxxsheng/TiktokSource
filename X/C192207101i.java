package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192207101i {

    @SerializedName("diff_version_count")
    public final int LIZ;

    @SerializedName("unconsumed_cool_down")
    public final C192206101h LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192207101i)) {
            return false;
        }
        C192207101i c192207101i = (C192207101i) obj;
        return this.LIZ == c192207101i.LIZ && Intrinsics.areEqual(this.LIZIZ, c192207101i.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C192206101h c192206101h = this.LIZIZ;
        return i + (c192206101h == null ? 0 : c192206101h.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateDotStrategy(diffVersion=");
        sb.append(this.LIZ);
        sb.append(", coolDownStrategy=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C192206101h LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C192207101i() {
        this(3, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ > 0) {
            C192206101h c192206101h = this.LIZIZ;
            if (c192206101h == null || c192206101h.LIZLLL()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C192207101i(int i, C192206101h c192206101h) {
        this.LIZ = i;
        this.LIZIZ = c192206101h;
    }
}
