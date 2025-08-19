package X;

import android.content.Context;
import android.os.Looper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.13mY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20153113mY {
    public static C20153113mY LJIIIIZZ;
    public final boolean LIZ;
    public boolean LIZIZ;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public HandlerC20156013n1 LJ;
    public C20156313n4 LJFF;
    public Context LJI;
    public C199976136d LJII;

    public C20153113mY() throws NumberFormatException {
        boolean z;
        if (C5737025k.LIZ == null) {
            C5737025k.LIZIZ();
        }
        String str = C5737025k.LIZ;
        if (str != null && !str.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZ = z;
    }

    public static C20153113mY LIZ() {
        if (LJIIIIZZ == null) {
            synchronized (C20153113mY.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C20153113mY();
                }
            }
        }
        return LJIIIIZZ;
    }

    public final void LIZIZ(Looper looper) {
        if (!this.LIZ || this.LIZIZ) {
            return;
        }
        if (C5737025k.LIZ == null) {
            C5737025k.LIZIZ();
        }
        if (C5737025k.LIZJ != null) {
            if (C5737025k.LIZ == null) {
                C5737025k.LIZIZ();
            }
            if (C5737025k.LIZLLL != null) {
                this.LJI = AppContextManager.INSTANCE.getApplicationContext();
                if (C5737025k.LIZ == null) {
                    C5737025k.LIZIZ();
                }
                this.LIZJ = C5737025k.LIZJ.longValue() * 1000;
                if (C5737025k.LIZ == null) {
                    C5737025k.LIZIZ();
                }
                this.LIZLLL = C5737025k.LIZLLL.longValue() * 1000;
                if (C5737025k.LIZ == null) {
                    C5737025k.LIZIZ();
                }
                C5737025k.LJ.longValue();
                HandlerC20156013n1 handlerC20156013n1 = new HandlerC20156013n1(this, looper);
                QmiHandler.setName2(handlerC20156013n1, "PowerSessionReport_init_mHandler");
                this.LJ = handlerC20156013n1;
                this.LJFF = new C20156313n4(this);
                C20152713mU.LJI().LJIIIIZZ(this.LJ);
                this.LJII = C199978136f.LIZJ(this.LJI).LIZ(new InterfaceC199983136k() { // from class: X.136a
                    @Override // X.InterfaceC199983136k
                    public final void LIZ(C199979136g c199979136g) {
                    }

                    @Override // X.InterfaceC199983136k
                    public final C199975136c getConfig() {
                        C136X c136x = new C136X(60000, false);
                        c136x.LIZJ = true;
                        c136x.LIZLLL = true;
                        c136x.LJ = true;
                        c136x.LJFF = true;
                        return c136x.LIZ();
                    }
                });
                this.LIZIZ = true;
            }
        }
    }
}
