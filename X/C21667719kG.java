package X;

import com.bytedance.applog.AppLog;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667719kG implements InterfaceC21661619jH, InterfaceC466540IBd {
    public static volatile boolean LJIIJ = true;
    public volatile C466050I9g LIZIZ;
    public volatile C0IEF LIZJ;
    public final C21664919jo LIZLLL;
    public volatile C466190I9u LJ;
    public C466030I9e LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public volatile C466060I9h LIZ = new C466060I9h();
    public final ConcurrentHashMap<String, Object> LJFF = new ConcurrentHashMap<>();

    public final C466030I9e LIZJ() {
        if (this.LJI == null) {
            this.LJI = ((C466190I9u) LIZIZ()).LJFF();
        }
        return this.LJI;
    }

    public final InterfaceC466660IBp LIZIZ() {
        if (this.LJ == null) {
            synchronized (this) {
                if (this.LJ == null) {
                    if (AppLog.getInstance() == this.LIZLLL) {
                        this.LJ = C0IAF.LIZIZ;
                    } else {
                        C466290IAe c466290IAe = C0IAF.LIZ;
                        this.LJ = new C466190I9u();
                    }
                }
            }
        }
        return this.LJ;
    }

    @Override // X.InterfaceC466540IBd
    public final void LIZ(C466030I9e c466030I9e) {
        this.LJI = c466030I9e;
    }

    public C21667719kG(C21664919jo c21664919jo) {
        this.LIZLLL = c21664919jo;
    }
}
