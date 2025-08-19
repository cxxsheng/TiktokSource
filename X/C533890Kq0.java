package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533890Kq0 {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C533890Kq0)) {
            return false;
        }
        C533890Kq0 c533890Kq0 = (C533890Kq0) obj;
        return this.LIZ == c533890Kq0.LIZ && this.LIZIZ == c533890Kq0.LIZIZ && this.LIZJ == c533890Kq0.LIZJ && Intrinsics.areEqual(this.LIZLLL, c533890Kq0.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectSDKMessage(messageType=");
        sb.append(this.LIZ);
        sb.append(", arg1=");
        sb.append(this.LIZIZ);
        sb.append(", arg2=");
        sb.append(this.LIZJ);
        sb.append(", arg3=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C533890Kq0(int i, int i2, int i3, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
    }
}
