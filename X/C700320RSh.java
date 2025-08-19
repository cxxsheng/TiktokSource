package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700320RSh extends C0R8K {
    public final Effect LIZ;
    public final int LIZIZ;
    public final RequestSource LIZJ;
    public final boolean LIZLLL;
    public final Bundle LJ;
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C700320RSh)) {
            return false;
        }
        C700320RSh c700320RSh = (C700320RSh) obj;
        return Intrinsics.areEqual(this.LIZ, c700320RSh.LIZ) && this.LIZIZ == c700320RSh.LIZIZ && this.LIZJ == c700320RSh.LIZJ && this.LIZLLL == c700320RSh.LIZLLL && Intrinsics.areEqual(this.LJ, c700320RSh.LJ) && Intrinsics.areEqual(this.LJFF, c700320RSh.LJFF);
    }

    public final int hashCode() {
        Effect effect = this.LIZ;
        int iHashCode = (((((((effect == null ? 0 : effect.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Bundle bundle = this.LJ;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnselectedStickerHandleSession(sticker=");
        sb.append(this.LIZ);
        sb.append(", clickPosition=");
        sb.append(this.LIZIZ);
        sb.append(", requestSource=");
        sb.append(this.LIZJ);
        sb.append(", interceptLoad=");
        sb.append(this.LIZLLL);
        sb.append(", extraData=");
        sb.append(this.LJ);
        sb.append(", keepEffectIcon=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0R8K
    public final Effect LIZ() {
        return this.LIZ;
    }

    @Override // X.C0R8K
    public final String LIZIZ() {
        String effectId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnselectedStickerHandleSession id:");
        Effect effect = this.LIZ;
        String name = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        sb.append(" name:");
        Effect effect2 = this.LIZ;
        if (effect2 != null) {
            name = effect2.getName();
        }
        sb.append(name);
        sb.append(" clickPosition:");
        sb.append(this.LIZIZ);
        sb.append(" requestSource:");
        sb.append(this.LIZJ);
        sb.append(" interceptLoad:");
        sb.append(this.LIZLLL);
        sb.append(" keepEffectIcon: ");
        sb.append(this.LJFF);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public C700320RSh(Effect effect, int i, RequestSource requestSource, Bundle bundle, Boolean bool, int i2) {
        bundle = (i2 & 16) != 0 ? null : bundle;
        bool = (i2 & 32) != 0 ? Boolean.FALSE : bool;
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.LIZ = effect;
        this.LIZIZ = i;
        this.LIZJ = requestSource;
        this.LIZLLL = false;
        this.LJ = bundle;
        this.LJFF = bool;
    }
}
