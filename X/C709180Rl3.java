package X;

import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.infoSticker.StickerChallengeManager;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709180Rl3 {
    public final int LIZ;
    public final boolean LIZIZ;
    public final AVMusic LIZJ;
    public final boolean LIZLLL;
    public final Intent LJ;
    public final InterfaceC716300RwX LJFF;
    public final StickerChallengeManager LJI;
    public final Workspace LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C709180Rl3)) {
            return false;
        }
        C709180Rl3 c709180Rl3 = (C709180Rl3) obj;
        return this.LIZ == c709180Rl3.LIZ && this.LIZIZ == c709180Rl3.LIZIZ && Intrinsics.areEqual(this.LIZJ, c709180Rl3.LIZJ) && this.LIZLLL == c709180Rl3.LIZLLL && Intrinsics.areEqual(this.LJ, c709180Rl3.LJ) && Intrinsics.areEqual(this.LJFF, c709180Rl3.LJFF) && Intrinsics.areEqual(this.LJI, c709180Rl3.LJI) && Intrinsics.areEqual(this.LJII, c709180Rl3.LJII);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        AVMusic aVMusic = this.LIZJ;
        int iHashCode = (((i + (aVMusic == null ? 0 : aVMusic.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Intent intent = this.LJ;
        int iHashCode2 = (iHashCode + (intent == null ? 0 : intent.hashCode())) * 31;
        InterfaceC716300RwX interfaceC716300RwX = this.LJFF;
        int iHashCode3 = (iHashCode2 + (interfaceC716300RwX == null ? 0 : interfaceC716300RwX.hashCode())) * 31;
        StickerChallengeManager stickerChallengeManager = this.LJI;
        int iHashCode4 = (iHashCode3 + (stickerChallengeManager == null ? 0 : stickerChallengeManager.hashCode())) * 31;
        Workspace workspace = this.LJII;
        return iHashCode4 + (workspace != null ? workspace.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdvancedEditDraftCompat(draftToEditFrom=");
        sb.append(this.LIZ);
        sb.append(", isFromImageMode=");
        sb.append(this.LIZIZ);
        sb.append(", mOldMusicModel=");
        sb.append(this.LIZJ);
        sb.append(", quitByBackKeyPressed=");
        sb.append(this.LIZLLL);
        sb.append(", fullIntent=");
        sb.append(this.LJ);
        sb.append(", editPreviewApi=");
        sb.append(this.LJFF);
        sb.append(", stickerChallengeManager=");
        sb.append(this.LJI);
        sb.append(", workspace=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C709180Rl3() {
        this(0, false, null, false, null, null, null, null);
    }

    public C709180Rl3(int i, boolean z, AVMusic aVMusic, boolean z2, Intent intent, InterfaceC716300RwX interfaceC716300RwX, StickerChallengeManager stickerChallengeManager, Workspace workspace) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = aVMusic;
        this.LIZLLL = z2;
        this.LJ = intent;
        this.LJFF = interfaceC716300RwX;
        this.LJI = stickerChallengeManager;
        this.LJII = workspace;
    }
}
