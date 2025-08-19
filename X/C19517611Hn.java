package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19517611Hn {
    public static final /* synthetic */ int LIZJ = 0;
    public final C19522211Jh LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19517611Hn)) {
            return false;
        }
        C19517611Hn c19517611Hn = (C19517611Hn) obj;
        return Intrinsics.areEqual(this.LIZ, c19517611Hn.LIZ) && this.LIZIZ == c19517611Hn.LIZIZ;
    }

    public final int hashCode() {
        C19522211Jh c19522211Jh = this.LIZ;
        return ((c19522211Jh == null ? 0 : c19522211Jh.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashAdShakeSensitivity(schedule=");
        sb.append(this.LIZ);
        sb.append(", sensitivity=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19517611Hn(C19522211Jh c19522211Jh, int i) {
        this.LIZ = c19522211Jh;
        this.LIZIZ = i;
    }
}
