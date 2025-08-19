package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20988083z {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("scene_config")
    public final C20985083w LIZIZ;

    @SerializedName("post_check_delay")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20988083z)) {
            return false;
        }
        C20988083z c20988083z = (C20988083z) obj;
        return this.LIZ == c20988083z.LIZ && Intrinsics.areEqual(this.LIZIZ, c20988083z.LIZIZ) && this.LIZJ == c20988083z.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C20985083w c20985083w = this.LIZIZ;
        int iHashCode = c20985083w == null ? 0 : c20985083w.hashCode();
        long j = this.LIZJ;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextViewOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", sceneConfig=");
        sb.append(this.LIZIZ);
        sb.append(", postCheckDelay=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final C20985083w LIZJ() {
        return this.LIZIZ;
    }

    public C20988083z() {
        this(1, new C20985083w(1, new ArrayList()), 0L);
    }

    public C20988083z(int i, C20985083w c20985083w, long j) {
        this.LIZ = i;
        this.LIZIZ = c20985083w;
        this.LIZJ = j;
    }
}
