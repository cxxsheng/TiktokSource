package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742320SxP {
    public final Effect LIZ;
    public final Effect LIZIZ;
    public final Effect LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C742320SxP)) {
            return false;
        }
        C742320SxP c742320SxP = (C742320SxP) obj;
        return Intrinsics.areEqual(this.LIZ, c742320SxP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c742320SxP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c742320SxP.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Effect effect = this.LIZIZ;
        int iHashCode2 = (iHashCode + (effect == null ? 0 : effect.hashCode())) * 31;
        Effect effect2 = this.LIZJ;
        return iHashCode2 + (effect2 != null ? effect2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiStickerStyleEffectBundle(styleEffect=");
        sb.append(this.LIZ);
        sb.append(", shapeEffect=");
        sb.append(this.LIZIZ);
        sb.append(", wordEffect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C742320SxP(Effect styleEffect, Effect effect, Effect effect2) {
        Intrinsics.checkNotNullParameter(styleEffect, "styleEffect");
        this.LIZ = styleEffect;
        this.LIZIZ = effect;
        this.LIZJ = effect2;
    }
}
