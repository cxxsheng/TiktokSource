package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C646702Xm {
    public static final C646702Xm LIZJ = new C646702Xm("__invalid__", "");
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C646702Xm)) {
            return false;
        }
        C646702Xm c646702Xm = (C646702Xm) obj;
        return Intrinsics.areEqual(this.LIZ, c646702Xm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c646702Xm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChanneledConfig(channel=");
        sb.append(this.LIZ);
        sb.append(", configString=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C646702Xm(String str, String configString) {
        Intrinsics.checkNotNullParameter(configString, "configString");
        this.LIZ = str;
        this.LIZIZ = configString;
    }
}
