package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISK, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("recovery_config")
    public final List<C19547911Te> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ISK)) {
            return false;
        }
        C0ISK c0isk = (C0ISK) obj;
        return this.LIZ == c0isk.LIZ && Intrinsics.areEqual(this.LIZIZ, c0isk.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C19547911Te> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDownloadRecoveryConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", configs=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C19547911Te> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0ISK() {
        this(true, new ArrayList());
    }

    public C0ISK(boolean z, List<C19547911Te> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
