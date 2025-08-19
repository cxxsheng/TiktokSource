package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742270SxK {
    public final Effect LIZ;
    public final Effect LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C742270SxK)) {
            return false;
        }
        C742270SxK c742270SxK = (C742270SxK) obj;
        return Intrinsics.areEqual(this.LIZ, c742270SxK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c742270SxK.LIZIZ);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (effect == null ? 0 : effect.hashCode()) * 31;
        Effect effect2 = this.LIZIZ;
        return iHashCode + (effect2 != null ? effect2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpecialPoiStyleInfoBundle(shape=");
        sb.append(this.LIZ);
        sb.append(", word=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C742270SxK(Effect effect, Effect effect2) {
        this.LIZ = effect;
        this.LIZIZ = effect2;
    }
}
