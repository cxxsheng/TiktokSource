package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.interaction.clonex.compose.AvatarComposeLayoutManager;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;

/* renamed from: X.1AUZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AUZ {
    public int LIZ;
    public int LIZIZ;
    public float LIZLLL;
    public final /* synthetic */ AvatarComposeLayoutManager LJFF;
    public final Rect LIZJ = new Rect();
    public final int LJ = (int) FunctoolsKt.LIZJ(100);

    public final void LIZ() {
        AvatarComposeLayoutManager avatarComposeLayoutManager = this.LJFF;
        Rect rect = avatarComposeLayoutManager.r.LIZJ;
        int i = this.LJ;
        rect.set(-i, -i, avatarComposeLayoutManager.c + i, avatarComposeLayoutManager.d + i);
        C1AUZ c1auz = this.LJFF.r;
        c1auz.LIZJ.offset(c1auz.LIZ, c1auz.LIZIZ);
    }

    public C1AUZ(AvatarComposeLayoutManager avatarComposeLayoutManager) {
        this.LJFF = avatarComposeLayoutManager;
    }
}
