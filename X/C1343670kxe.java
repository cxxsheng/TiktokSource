package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343670kxe {
    public final int LIZ;
    public final int LIZIZ;
    public final Effect LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1343670kxe)) {
            return false;
        }
        C1343670kxe c1343670kxe = (C1343670kxe) obj;
        return this.LIZ == c1343670kxe.LIZ && this.LIZIZ == c1343670kxe.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1343670kxe.LIZJ) && this.LIZLLL == c1343670kxe.LIZLLL;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Effect effect = this.LIZJ;
        int iHashCode = effect == null ? 0 : effect.hashCode();
        long j = this.LIZLLL;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicAndEffectProgress(type=");
        sb.append(this.LIZ);
        sb.append(", progress=");
        sb.append(this.LIZIZ);
        sb.append(", effect=");
        sb.append(this.LIZJ);
        sb.append(", effectTotalSize=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1343670kxe(int i, int i2, long j, Effect effect) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = effect;
        this.LIZLLL = j;
    }

    public /* synthetic */ C1343670kxe(int i, int i2, Effect effect, int i3) {
        this(i, (i3 & 2) != 0 ? 0 : i2, 0L, (i3 & 4) != 0 ? null : effect);
    }
}
