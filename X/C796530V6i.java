package X;

import Y.ACallableS114S0200000_19;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.user.verify.CertificationStep;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C796530V6i {
    public static boolean LIZ;

    @JvmStatic
    public static final int LIZ() {
        String str = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        Keva repo = Keva.getRepo("aweme_verify_info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append("_verify_status");
        return repo.getInt(StringBuilderCache.release(sb), -1);
    }

    @JvmStatic
    public static final void LIZIZ(final InterfaceC796550V6k interfaceC796550V6k) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IdVerificationManager_queryVerifyStatus_mainHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        if (LIZ) {
            String str = UserManager.c;
            final String strLIZJ = C0VMX.LIZ.LIZJ();
            Keva repo = Keva.getRepo("aweme_verify_info");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZJ);
            sb.append("_verify_status");
            if (repo.getInt(StringBuilderCache.release(sb), -1) == 2) {
                transmitHandler2.post(new Runnable() { // from class: X.0V6j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC796550V6k interfaceC796550V6k2 = interfaceC796550V6k;
                        if (interfaceC796550V6k2 != null) {
                            Keva repo2 = Keva.getRepo("aweme_verify_info");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strLIZJ);
                            sb2.append("_verify_result_page_uniform_url");
                            interfaceC796550V6k2.LLJ(2, repo2.getString(StringBuilderCache.release(sb2), null));
                        }
                    }
                });
                return;
            }
        } else {
            LIZ = true;
        }
        Task.callInBackground(new ACallableS114S0200000_19(interfaceC796550V6k, transmitHandler2, 10));
    }

    @JvmStatic
    public static final int LIZJ(Boolean bool, Integer num, String str) {
        int i;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            i = 2;
        } else {
            int type = CertificationStep.REVIEWING.getType();
            if (num != null && num.intValue() == type) {
                i = 1;
            } else {
                int type2 = CertificationStep.UNREVIEWED.getType();
                if (num != null && num.intValue() == type2) {
                    i = 0;
                } else {
                    i = 4;
                }
            }
        }
        String str2 = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        Keva repo = Keva.getRepo("aweme_verify_info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append("_verify_status");
        repo.storeInt(StringBuilderCache.release(sb), i);
        Keva repo2 = Keva.getRepo("aweme_verify_info");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZJ);
        sb2.append("_verify_result_page_uniform_url");
        repo2.storeString(StringBuilderCache.release(sb2), str);
        return i;
    }
}
