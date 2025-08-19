package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OuV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638600OuV {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C638600OuV)) {
            return false;
        }
        C638600OuV c638600OuV = (C638600OuV) obj;
        return this.LIZ == c638600OuV.LIZ && this.LIZIZ == c638600OuV.LIZIZ && this.LIZJ == c638600OuV.LIZJ && Intrinsics.areEqual(this.LIZLLL, c638600OuV.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectMsg(messageType=");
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

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C638600OuV(int i, int i2, int i3, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
    }
}
