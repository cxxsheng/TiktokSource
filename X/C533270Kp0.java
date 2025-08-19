package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533270Kp0 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C533270Kp0)) {
            return false;
        }
        C533270Kp0 c533270Kp0 = (C533270Kp0) obj;
        return this.LIZ == c533270Kp0.LIZ && this.LIZIZ == c533270Kp0.LIZIZ && this.LIZJ == c533270Kp0.LIZJ && Intrinsics.areEqual(this.LIZLLL, c533270Kp0.LIZLLL) && this.LJ == c533270Kp0.LJ;
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericEffectMessage(messageId=");
        sb.append(this.LIZ);
        sb.append(", arg1=");
        sb.append(this.LIZIZ);
        sb.append(", arg2=");
        sb.append(this.LIZJ);
        sb.append(", arg3=");
        sb.append(this.LIZLLL);
        sb.append(", isGlobal=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C533270Kp0(int i, int i2, int i3, String str, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = z;
    }
}
