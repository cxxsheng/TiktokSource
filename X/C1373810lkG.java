package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373810lkG {
    public final boolean LIZ;
    public final UIEvent<Integer> LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1373810lkG)) {
            return false;
        }
        C1373810lkG c1373810lkG = (C1373810lkG) obj;
        return this.LIZ == c1373810lkG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1373810lkG.LIZIZ) && this.LIZJ == c1373810lkG.LIZJ && this.LIZLLL == c1373810lkG.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        UIEvent<Integer> uIEvent = this.LIZIZ;
        return ((((i + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiEnhanceStates(isLoading=");
        sb.append(this.LIZ);
        sb.append(", adjustBarValue=");
        sb.append(this.LIZIZ);
        sb.append(", surfaceViewVisible=");
        sb.append(this.LIZJ);
        sb.append(", defaultValue=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1373810lkG(boolean z, UIEvent<Integer> uIEvent, boolean z2, int i) {
        this.LIZ = z;
        this.LIZIZ = uIEvent;
        this.LIZJ = z2;
        this.LIZLLL = i;
    }

    public static C1373810lkG LIZ(C1373810lkG c1373810lkG, boolean z, UIEvent uIEvent, boolean z2, int i) {
        int i2;
        if ((i & 1) != 0) {
            z = c1373810lkG.LIZ;
        }
        if ((i & 2) != 0) {
            uIEvent = c1373810lkG.LIZIZ;
        }
        if ((i & 4) != 0) {
            z2 = c1373810lkG.LIZJ;
        }
        if ((i & 8) != 0) {
            i2 = c1373810lkG.LIZLLL;
        } else {
            i2 = 0;
        }
        c1373810lkG.getClass();
        return new C1373810lkG(z, uIEvent, z2, i2);
    }
}
