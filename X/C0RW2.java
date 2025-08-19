package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RW2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RW2 {
    public final Effect LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C0RW2() {
        this((Effect) null, 0, (int) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), (boolean) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RW2)) {
            return false;
        }
        C0RW2 c0rw2 = (C0RW2) obj;
        return Intrinsics.areEqual(this.LIZ, c0rw2.LIZ) && this.LIZIZ == c0rw2.LIZIZ && this.LIZJ == c0rw2.LIZJ && this.LIZLLL == c0rw2.LIZLLL && this.LJ == c0rw2.LJ && Intrinsics.areEqual(this.LJFF, c0rw2.LJFF);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (((((((((effect == null ? 0 : effect.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickStickerEvent(effect=");
        sb.append(this.LIZ);
        sb.append(", tabIndex=");
        sb.append(this.LIZIZ);
        sb.append(", myPosition=");
        sb.append(this.LIZJ);
        sb.append(", isCancelSelect=");
        sb.append(this.LIZLLL);
        sb.append(", isChildSticker=");
        sb.append(this.LJ);
        sb.append(", tabName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0RW2(Effect effect, int i, int i2, boolean z, boolean z2, String str) {
        this.LIZ = effect;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = str;
    }

    public /* synthetic */ C0RW2(Effect effect, int i, int i2, boolean z, boolean z2, int i3) {
        this((i3 & 1) != 0 ? null : effect, (i3 & 2) != 0 ? -1 : i, (i3 & 4) != 0 ? -1 : i2, (i3 & 8) != 0 ? true : z, (i3 & 16) != 0 ? false : z2, (String) null);
    }
}
