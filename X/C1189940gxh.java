package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189940gxh {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189940gxh)) {
            return false;
        }
        C1189940gxh c1189940gxh = (C1189940gxh) obj;
        return Intrinsics.areEqual(this.LIZ, c1189940gxh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1189940gxh.LIZIZ) && this.LIZJ == c1189940gxh.LIZJ && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        return (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(path=");
        sb.append(this.LIZ);
        sb.append(", host=");
        sb.append(this.LIZIZ);
        sb.append(", timeout=");
        sb.append(this.LIZJ);
        sb.append(", retryParamsProvider=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1189940gxh(String path, String str, long j, int i) {
        str = (i & 2) != 0 ? null : str;
        j = (i & 4) != 0 ? ImSdkSlowDbOpCostLimitSettings.DEFAULT : j;
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
