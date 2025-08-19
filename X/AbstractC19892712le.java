package X;

import com.ss.android.ugc.aweme.player.PlayerHelper;

/* renamed from: X.12le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC19892712le {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final String toString() {
        return this.LIZIZ;
    }

    public boolean LIZ() {
        if (C787870Uog.LJ == 0 || !this.LJ || !this.LIZJ) {
            return false;
        }
        return true;
    }

    public boolean LIZIZ() {
        int i = C787870Uog.LIZLLL;
        if (i > -1) {
            if (i == 1) {
                return true;
            }
            return false;
        }
        return this.LJFF;
    }

    public AbstractC19892712le(String str, boolean z, boolean z2, int i) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
        PlayerHelper.LIZ.getClass();
        this.LJ = PlayerHelper.LIZJ();
        this.LJFF = ((Boolean) PlayerHelper.LJIIIZ.getValue()).booleanValue();
    }
}
