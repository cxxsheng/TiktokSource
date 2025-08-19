package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727290SYa extends AbstractC727990SaI {
    public final EditInfoStickerConfigure LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final StickerMobParams LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C727290SYa)) {
            return false;
        }
        C727290SYa c727290SYa = (C727290SYa) obj;
        return Intrinsics.areEqual(this.LIZ, c727290SYa.LIZ) && this.LIZIZ == c727290SYa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c727290SYa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c727290SYa.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31;
        StickerMobParams stickerMobParams = this.LIZLLL;
        return iHashCode + (stickerMobParams == null ? 0 : stickerMobParams.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteStickerEvent(configure=");
        sb.append(this.LIZ);
        sb.append(", isStoryVideo=");
        sb.append(this.LIZIZ);
        sb.append(", stickerId=");
        sb.append(this.LIZJ);
        sb.append(", stickerMobParams=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C727290SYa(EditInfoStickerConfigure configure, boolean z, String stickerId, StickerMobParams stickerMobParams) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        this.LIZ = configure;
        this.LIZIZ = z;
        this.LIZJ = stickerId;
        this.LIZLLL = stickerMobParams;
    }
}
