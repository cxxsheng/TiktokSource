package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0VUV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VUV {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static void LIZ() {
        if (!LIZIZ) {
            synchronized (C0VUV.class) {
                if (!LIZIZ) {
                    LIZJ(new InterfaceC801840VQt() { // from class: X.0VQo
                        @Override // X.InterfaceC801840VQt
                        public final void LIZ(C0VUT c0vut) {
                            String str = UserManager.c;
                            C0VMX.LIZ.getClass();
                            c0vut.LIZIZ(UserManager.LIZLLL().LIZ());
                        }
                    });
                    LIZIZ = true;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0VUa] */
    public static void LIZJ(final InterfaceC801840VQt interfaceC801840VQt) {
        if (!LIZ) {
            synchronized (C0VUV.class) {
                if (!LIZ) {
                    C0VUT.h.LJIIIZ(new InterfaceC802720VUd() { // from class: X.0VUa
                        @Override // X.InterfaceC802720VUd
                        public final void LIZ() {
                            interfaceC801840VQt.LIZ(C0VUT.h);
                        }
                    });
                    return;
                }
            }
        }
        interfaceC801840VQt.LIZ(C0VUT.h);
    }

    public static void LIZIZ(InterfaceC801860VQv interfaceC801860VQv) {
        C0VUT c0vut = C0VUT.h;
        C802710VUc c802710VUc = new C802710VUc(interfaceC801860VQv);
        if (!c0vut.g) {
            c0vut.d = c802710VUc;
            Context applicationContext = TTAccountInit.getConfig().getApplicationContext();
            c0vut.c = applicationContext;
            C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(applicationContext);
            c0vut.b = c810020VjJLJIILJJIL;
            c0vut.e = c810020VjJLJIILJJIL.isLogin();
            c0vut.b.LJIIJ(c0vut);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AccountSync_init_mHandler");
            c0vut.getClass();
            transmitHandler.postDelayed(new C0VUZ(c0vut), TimeUnit.SECONDS.toMillis(8L));
            c0vut.g = true;
            List<InterfaceC802720VUd> list = c0vut.a;
            if (list != null && ((ArrayList) list).size() > 0) {
                Iterator it = new ArrayList(c0vut.a).iterator();
                while (it.hasNext()) {
                    ((InterfaceC802720VUd) it.next()).LIZ();
                }
            }
        }
        C0VUT.h.f = true;
    }
}
