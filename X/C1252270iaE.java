package X;

import android.os.Message;
import android.os.SystemClock;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0iaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252270iaE {
    public static final byte[] LJIIJ = new byte[0];
    public static C1252270iaE LJIIJJI;
    public static int LJIIL;
    public Message LIZ;
    public QmiHandler LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public Runnable LJFF;
    public Object LJI;
    public long LJII;
    public C1252270iaE LJIIIIZZ;
    public int LJIIIZ;

    public final void LIZ() {
        this.LJIIIZ = 1;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJI = null;
        this.LJII = 0L;
        this.LIZIZ = null;
        this.LJFF = null;
        synchronized (LJIIJ) {
            int i = LJIIL;
            if (i < 50) {
                this.LJIIIIZZ = LJIIJJI;
                LJIIJJI = this;
                LJIIL = i + 1;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{ when=");
        long jUptimeMillis = this.LJII - SystemClock.uptimeMillis();
        synchronized (C1252330iaK.LIZ) {
            sb.append(C1252330iaK.LIZIZ, 0, C1252330iaK.LIZIZ(jUptimeMillis));
        }
        if (this.LIZIZ != null) {
            if (this.LJFF != null) {
                sb.append(" ");
                sb.append(this.LJFF.getClass().getName());
            } else {
                sb.append(" what=");
                sb.append(this.LIZJ);
            }
            if (this.LIZLLL != 0) {
                sb.append(" arg1=");
                sb.append(this.LIZLLL);
            }
            if (this.LJ != 0) {
                sb.append(" arg2=");
                sb.append(this.LJ);
            }
            if (this.LJI != null) {
                sb.append(" obj=");
                sb.append(this.LJI);
            }
            sb.append(" level=0 ");
            sb.append(this.LIZIZ.getName());
            sb.append("#");
            sb.append(this.LIZIZ.mLevel);
            sb.append("#");
            sb.append(this.LIZIZ.getClass().getName());
        } else {
            sb.append(" barrier=");
            sb.append(this.LIZLLL);
        }
        sb.append("}");
        return sb.toString();
    }
}
