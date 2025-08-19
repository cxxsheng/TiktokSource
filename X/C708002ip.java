package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C708002ip {
    public static final C708002ip LIZJ = new C708002ip("__invalid__", "");
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C708002ip)) {
            return false;
        }
        C708002ip c708002ip = (C708002ip) obj;
        return Intrinsics.areEqual(this.LIZ, c708002ip.LIZ) && Intrinsics.areEqual(this.LIZIZ, c708002ip.LIZIZ);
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

    public C708002ip(String str, String configString) {
        Intrinsics.checkNotNullParameter(configString, "configString");
        this.LIZ = str;
        this.LIZIZ = configString;
    }
}
