package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409460Fun {
    public final boolean LIZ;
    public final C409450Fum LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409460Fun)) {
            return false;
        }
        C409460Fun c409460Fun = (C409460Fun) obj;
        return this.LIZ == c409460Fun.LIZ && Intrinsics.areEqual(this.LIZIZ, c409460Fun.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C409450Fum c409450Fum = this.LIZIZ;
        return i + (c409450Fum == null ? 0 : c409450Fum.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuSwitchChangeInfo(defaultSwitch=");
        sb.append(this.LIZ);
        sb.append(", recentCloseVideoInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409460Fun(boolean z, C409450Fum c409450Fum) {
        this.LIZ = z;
        this.LIZIZ = c409450Fum;
    }
}
