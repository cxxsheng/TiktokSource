package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;

/* renamed from: X.0Z75, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z75 {
    public final int LIZ;
    public final C0Z73 LIZIZ;
    public final RecyclerView LIZJ;
    public int LIZLLL;
    public final C0Z7G LJ;
    public int LJFF = Integer.MIN_VALUE;
    public int LJI;
    public int LJII;
    public final boolean LJIIIIZZ;
    public int LJIIIZ;
    public final C0Z7I LJIIJ;
    public int LJIIJJI;
    public final C0Z7B LJIIL;

    public final boolean LIZ() {
        if (this.LIZIZ.isShowFooter()) {
            int i = this.LIZIZ.a;
            if (i == -1 || i == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C0Z75(int i, int i2, C0ZF3 c0zf3, C0Z73 c0z73, FeedRecyclerView feedRecyclerView, C0Z7I c0z7i, C0Z7B c0z7b) {
        this.LJII = 1;
        this.LIZ = i;
        this.LJIIIZ = i;
        this.LIZLLL = i;
        this.LJ = c0zf3;
        this.LIZIZ = c0z73;
        this.LIZJ = feedRecyclerView;
        this.LJIIJ = c0z7i;
        this.LJIIL = c0z7b;
        if (i2 > 0) {
            this.LJII = i2;
            this.LJIIIIZZ = true;
        }
    }
}
