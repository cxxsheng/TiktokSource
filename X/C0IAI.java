package X;

import android.accounts.Account;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;

/* renamed from: X.0IAI, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAI {
    public static InterfaceC465730I8a LIZ;
    public static String LIZIZ;
    public static Account LIZJ;

    public static InterfaceC465730I8a LIZ(Context context) {
        C0IB8 c0ib8;
        if (DeviceRegisterManager.hasInit()) {
            if (LIZ == null) {
                synchronized (C0IAI.class) {
                    if (LIZ == null) {
                        if (context != null) {
                            if (TextUtils.isEmpty(LIZIZ)) {
                                LIZIZ = C466210I9w.LIZ;
                            }
                            if ("local_test".equals(LIZIZ) && (c0ib8 = (C0IB8) C467250IDw.LIZ(C0IB8.class)) != null && c0ib8.LIZLLL()) {
                                try {
                                    C0IB8 c0ib82 = (C0IB8) C467250IDw.LIZ(C0IB8.class);
                                    if (c0ib82.LIZJ()) {
                                        c0ib82.clearCache();
                                    }
                                    LIZ = c0ib82.LJFF();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.DeviceRegisterParameterFactory", "getProvider", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            if (LIZ == null) {
                                C0I8W c0i8w = new C0I8W(context, DeviceRegisterManager.isLocalTest());
                                LIZ = c0i8w;
                                Account account = LIZJ;
                                if (account != null) {
                                    c0i8w.LIZLLL(account);
                                }
                            }
                        } else {
                            throw new IllegalArgumentException("context == null");
                        }
                    }
                }
            }
            return LIZ;
        }
        throw new IllegalStateException("please init TeaAgent first");
    }
}
