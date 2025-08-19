package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748060TFx {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C748060TFx)) {
            return false;
        }
        C748060TFx c748060TFx = (C748060TFx) obj;
        return Intrinsics.areEqual(this.LIZ, c748060TFx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c748060TFx.LIZIZ) && this.LIZJ == c748060TFx.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppBindRequest(platformName=");
        sb.append(this.LIZ);
        sb.append(", bindKey=");
        sb.append(this.LIZIZ);
        sb.append(", actionBool=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C748060TFx(String platformName, boolean z) {
        Intrinsics.checkNotNullParameter(platformName, "platformName");
        this.LIZ = platformName;
        this.LIZIZ = null;
        this.LIZJ = z;
    }
}
