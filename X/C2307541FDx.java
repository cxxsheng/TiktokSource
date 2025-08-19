package X;

import Y.ARunnableS181S0200000_50;
import Y.ARunnableS386S0100000_50;
import com.GlobalProxyLancet;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1FDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307541FDx {
    public static volatile C2307541FDx LIZIZ;
    public TransmitHandler LIZ;

    public final void finalize() throws Throwable {
        QmiHandler.removeCallbacksAndMessages2(this.LIZ, null);
        this.LIZ = null;
        super.finalize();
    }

    public C2307541FDx() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EEBlockUtils_<init>_mainLooperHandler");
        this.LIZ = transmitHandler;
    }

    public static C2307541FDx LIZJ() {
        if (LIZIZ != null) {
            return LIZIZ;
        }
        synchronized (C2307541FDx.class) {
            if (LIZIZ != null) {
                return LIZIZ;
            }
            LIZIZ = new C2307541FDx();
            return LIZIZ;
        }
    }

    public static void LIZIZ(C1FE2 c1fe2) {
        if (c1fe2 == null) {
            C1FE8.LIZ("EEBlockUtils: success interface is null");
        } else {
            LIZJ().LIZ.post(new ARunnableS386S0100000_50(c1fe2, 21));
        }
    }

    public static void LIZ(C1FE1 c1fe1, UIAnnotationErrorCode uIAnnotationErrorCode) {
        if (c1fe1 == null) {
            C1FE8.LIZ("EEBlockUtils: error interface is null");
        } else {
            LIZJ().LIZ.post(new ARunnableS181S0200000_50(c1fe1, uIAnnotationErrorCode, 18));
        }
    }
}
