package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02iU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C705902iU {
    public static final C705902iU LIZJ = new C705902iU("__invalid__", "");
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C705902iU)) {
            return false;
        }
        C705902iU c705902iU = (C705902iU) obj;
        return Intrinsics.areEqual(this.LIZ, c705902iU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c705902iU.LIZIZ);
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

    public C705902iU(String str, String configString) {
        Intrinsics.checkNotNullParameter(configString, "configString");
        this.LIZ = str;
        this.LIZIZ = configString;
    }
}
