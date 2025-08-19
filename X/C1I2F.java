package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1I2F, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I2F implements C0Z98 {
    public C1I2E LIZ = C1I2H.LIZ;
    public final TransmitHandler LIZIZ;
    public String LIZJ;
    public InterfaceC897920Z4h LIZLLL;

    @Override // X.C0Z98
    public final void J2() {
    }

    @Override // X.C0Z98
    public final void G2() throws JSONException {
        LIZ();
    }

    public C1I2F() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoadMoreShowMonitor_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
    }

    @Override // X.C0Z98
    public final void F2() {
        if (Intrinsics.areEqual(this.LIZ, C1I2H.LIZ)) {
            return;
        }
        this.LIZIZ.post(new Runnable() { // from class: X.1I2G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1I2E c1i2e = this.a.LIZ;
                c1i2e.LIZ();
                C1I2E c1i2e2 = C1I2H.LIZ;
                if (!Intrinsics.areEqual(c1i2e, c1i2e2)) {
                    c1i2e.LJI = 0;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (c1i2e.LIZLLL <= 0) {
                    c1i2e.LIZLLL = (int) (jCurrentTimeMillis - c1i2e.LIZIZ);
                    if (c1i2e.LJFF > 0) {
                        c1i2e.LIZIZ();
                        this.a.LIZ = c1i2e2;
                    }
                }
            }
        });
    }

    @Override // X.C0Z98
    public final void I2() throws JSONException {
        C1I2E c1i2e = this.LIZ;
        c1i2e.getClass();
        if (!Intrinsics.areEqual(c1i2e, C1I2H.LIZ) && c1i2e.LIZJ == 0) {
            c1i2e.LIZJ = System.currentTimeMillis();
        }
        LIZ();
    }

    @Override // X.C0Z98
    public final void E2() throws JSONException {
        C1I2E c1i2e = this.LIZ;
        C1I2E c1i2e2 = C1I2H.LIZ;
        if (Intrinsics.areEqual(c1i2e, c1i2e2)) {
            return;
        }
        C1I2E c1i2e3 = this.LIZ;
        c1i2e3.getClass();
        if (!Intrinsics.areEqual(c1i2e3, c1i2e2)) {
            c1i2e3.LJI = 1;
        }
        c1i2e3.LIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1i2e3.LIZLLL <= 0) {
            c1i2e3.LIZLLL = (int) (jCurrentTimeMillis - c1i2e3.LIZIZ);
            if (c1i2e3.LJFF > 0) {
                c1i2e3.LIZIZ();
                this.LIZ = c1i2e2;
            }
        }
    }

    @Override // X.C0Z98
    public final void H2() {
        String searchId;
        String str = this.LIZJ;
        if (str == null) {
            str = "";
        }
        this.LIZ = new C1I2E(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1I2E c1i2e = this.LIZ;
        c1i2e.LIZIZ = jCurrentTimeMillis;
        InterfaceC897920Z4h interfaceC897920Z4h = this.LIZLLL;
        if (interfaceC897920Z4h != null) {
            searchId = interfaceC897920Z4h.getSearchId();
        } else {
            searchId = null;
        }
        c1i2e.LJII = searchId;
    }

    public final void LIZ() throws JSONException {
        C1I2E c1i2e = this.LIZ;
        C1I2E c1i2e2 = C1I2H.LIZ;
        if (Intrinsics.areEqual(c1i2e, c1i2e2)) {
            return;
        }
        C1I2E c1i2e3 = this.LIZ;
        c1i2e3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1i2e3.LJFF <= 0) {
            c1i2e3.LJFF = (int) (jCurrentTimeMillis - c1i2e3.LIZIZ);
            if (c1i2e3.LIZLLL > 0) {
                c1i2e3.LIZIZ();
                this.LIZ = c1i2e2;
            }
        }
    }

    @Override // X.C0Z98
    public final void K2(String labelName) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        this.LIZJ = labelName;
    }
}
