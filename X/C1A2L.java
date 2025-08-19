package X;

import android.os.Build;
import androidx.emoji2.text.EmojiCompat;
import java.util.Set;

/* renamed from: X.1A2L, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A2L extends C1A29 {
    public final /* synthetic */ C1A2M LIZ;

    public C1A2L(C1A2M c1a2m) {
        this.LIZ = c1a2m;
    }

    @Override // X.C1A29
    public final void LIZ(Throwable th) {
        this.LIZ.LIZ.LIZLLL(th);
    }

    @Override // X.C1A29
    public final void LIZIZ(C2297251EpE c2297251EpE) {
        Set<int[]> setLIZ;
        C1A2M c1a2m = this.LIZ;
        c1a2m.LIZJ = c2297251EpE;
        C2297251EpE c2297251EpE2 = c1a2m.LIZJ;
        EmojiCompat emojiCompat = c1a2m.LIZ;
        C1A2O c1a2o = emojiCompat.LJI;
        C1A2H c1a2h = emojiCompat.LJIIIIZZ;
        if (Build.VERSION.SDK_INT >= 34) {
            setLIZ = C450701iQ.LIZ();
        } else {
            setLIZ = C450601iP.LIZ();
        }
        c1a2m.LIZIZ = new C2297271EpG(c2297251EpE2, c1a2o, c1a2h, setLIZ);
        c1a2m.LIZ.LJ();
    }
}
