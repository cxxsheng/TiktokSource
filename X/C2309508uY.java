package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2309508uY extends AbstractC2309208uV {
    public final CharSequence LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309508uY)) {
            return false;
        }
        C2309508uY c2309508uY = (C2309508uY) obj;
        return Intrinsics.areEqual(this.LIZ, c2309508uY.LIZ) && this.LIZIZ == c2309508uY.LIZIZ && this.LIZJ == c2309508uY.LIZJ && this.LIZLLL == c2309508uY.LIZLLL;
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        return ((((((charSequence == null ? 0 : charSequence.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnTextChangedEvent(text=");
        sb.append((Object) this.LIZ);
        sb.append(", start=");
        sb.append(this.LIZIZ);
        sb.append(", before=");
        sb.append(this.LIZJ);
        sb.append(", count=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2309508uY(int i, int i2, int i3, CharSequence charSequence) {
        this.LIZ = charSequence;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
