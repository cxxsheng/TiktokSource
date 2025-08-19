package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import org.json.JSONObject;

/* renamed from: X.19kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21668119kK implements InterfaceC466540IBd, InterfaceC466550IBe {
    public final InterfaceC466540IBd LIZ;
    public final InterfaceC21673519lC LIZIZ;
    public JSONObject LIZJ;
    public C466030I9e LIZLLL;
    public boolean LJ;

    public final void LIZJ() {
        synchronized (this) {
            if (this.LJ) {
                InterfaceC21673519lC interfaceC21673519lC = this.LIZIZ;
                JSONObject jSONObject = this.LIZJ;
                C21673119l8 c21673119l8 = (C21673119l8) interfaceC21673519lC;
                c21673119l8.LIZ.v |= 4;
                C21664819jn c21664819jn = c21673119l8.LIZ;
                c21664819jn.h.LJII(jSONObject);
                if ((c21664819jn.v & 8) == 0) {
                    QmiHandler.removeMessages2(c21664819jn.f4543m, 2);
                    c21664819jn.f4543m.sendEmptyMessage(2);
                }
                c21673119l8.LIZ.c.LJJLIL.LIZLLL(0, C21664819jn.y, "bdinstall onUpdate", new Object[0]);
            } else {
                JSONObject jSONObject2 = this.LIZJ;
                if (jSONObject2 != null && this.LIZLLL != null) {
                    this.LJ = true;
                    C21673119l8 c21673119l82 = (C21673119l8) this.LIZIZ;
                    c21673119l82.LIZ.v |= 2;
                    C21664819jn c21664819jn2 = c21673119l82.LIZ;
                    c21664819jn2.h.LJII(jSONObject2);
                    if ((c21664819jn2.v & 8) == 0) {
                        QmiHandler.removeMessages2(c21664819jn2.f4543m, 2);
                        c21664819jn2.f4543m.sendEmptyMessage(2);
                    }
                    c21673119l82.LIZ.c.LJJLIL.LIZLLL(0, C21664819jn.y, "bdinstall onLoad", new Object[0]);
                }
            }
        }
    }

    @Override // X.InterfaceC466550IBe
    public final void LIZIZ(JSONObject jSONObject) {
        this.LIZJ = jSONObject;
        LIZJ();
    }

    @Override // X.InterfaceC466540IBd
    public final void LIZ(C466030I9e c466030I9e) {
        this.LIZ.LIZ(c466030I9e);
        this.LIZLLL = c466030I9e;
        LIZJ();
    }

    public C21668119kK(C21667719kG c21667719kG, C21673119l8 c21673119l8) {
        this.LIZ = c21667719kG;
        this.LIZIZ = c21673119l8;
    }
}
