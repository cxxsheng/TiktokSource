package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.api.comment.event.OpenInputSource;

/* renamed from: X.0qzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1575390qzO {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public C1575430qzS LJ;
    public String LJFF;
    public long LJI;
    public int LJII;
    public final long LJIIIIZZ;
    public IBaseUser LJIIIZ;
    public long LJIIJ;
    public OpenInputSource LJIIJJI;
    public int LJIIL;
    public long LJIILIIL;

    public final int hashCode() {
        return super.hashCode();
    }

    public C1575390qzO() {
        this.LJI = -1L;
        this.LJII = 2;
        this.LJIIJJI = OpenInputSource.Unknow;
        this.LJIIIIZZ = System.currentTimeMillis();
    }

    public C1575390qzO(String str) {
        this();
        this.LIZ = 1;
        this.LIZIZ = str;
    }

    public C1575390qzO(int i, boolean z, OpenInputSource openInputSource) {
        this();
        this.LIZ = i;
        this.LIZJ = z;
        this.LJIIJJI = openInputSource;
    }
}
