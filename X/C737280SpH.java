package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737280SpH {
    public final Effect LIZ;
    public final String LIZIZ;
    public final StickerMobParams LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C737280SpH)) {
            return false;
        }
        C737280SpH c737280SpH = (C737280SpH) obj;
        return Intrinsics.areEqual(this.LIZ, c737280SpH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c737280SpH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c737280SpH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c737280SpH.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        StickerMobParams stickerMobParams = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (stickerMobParams == null ? 0 : stickerMobParams.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerChooseParams(effect=");
        sb.append(this.LIZ);
        sb.append(", extras=");
        sb.append(this.LIZIZ);
        sb.append(", stickerMobParams=");
        sb.append(this.LIZJ);
        sb.append(", curPackUuid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C737280SpH(Effect effect, String str, StickerMobParams stickerMobParams, String str2) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = effect;
        this.LIZIZ = str;
        this.LIZJ = stickerMobParams;
        this.LIZLLL = str2;
    }
}
