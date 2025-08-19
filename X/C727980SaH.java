package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727980SaH extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final String LIZIZ;
    public final C0SX1 LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C727980SaH)) {
            return false;
        }
        C727980SaH c727980SaH = (C727980SaH) obj;
        return Intrinsics.areEqual(this.LIZ, c727980SaH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c727980SaH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c727980SaH.LIZJ) && this.LIZLLL == c727980SaH.LIZLLL && this.LJ == c727980SaH.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0SX1 c0sx1 = this.LIZJ;
        return ((((iHashCode + (c0sx1 == null ? 0 : c0sx1.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProbTimeSetEvent(configure=");
        sb.append(this.LIZ);
        sb.append(", propId=");
        sb.append(this.LIZIZ);
        sb.append(", selectView=");
        sb.append(this.LIZJ);
        sb.append(", isStoryVideo=");
        sb.append(this.LIZLLL);
        sb.append(", isCustomSticker=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C727980SaH(String propId, EditInfoStickerConfigure configure, C0SX1 c0sx1, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(propId, "propId");
        this.LIZ = configure;
        this.LIZIZ = propId;
        this.LIZJ = c0sx1;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
