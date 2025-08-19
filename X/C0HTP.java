package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HTP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTP {
    public static final TransmitHandler LIZ;
    public static boolean LIZIZ;
    public static final C0HTO LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SecShareDataReadManager_<clinit>_handler");
        LIZ = transmitHandler;
        LIZJ = new Runnable() { // from class: X.0HTO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0HTY c0hty = new C0HTY();
                c0hty.LIZIZ("share_sdk_read_time_out");
                c0hty.LIZJ();
                C0HTN c0htn = new C0HTN("", "time out", false, 8);
                if (!C0HTP.LIZIZ) {
                    C0HTP.LIZIZ = true;
                    QmiHandler.removeCallbacks2(C0HTP.LIZ, C0HTP.LIZJ);
                    C0HTY c0hty2 = new C0HTY();
                    c0hty2.LIZIZ("share_sdk_read_result");
                    c0hty2.LIZ(Boolean.valueOf(c0htn.LIZLLL), "is_succ");
                    c0hty2.LIZ(c0htn.LJ, "err_msg");
                    c0hty2.LIZ(Integer.valueOf(c0htn.LJFF), "query_type");
                    c0hty2.LIZ("", "pkg_name");
                    c0hty2.LIZJ();
                }
            }
        };
    }
}
