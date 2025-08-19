package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.mangguo.IMMangoPlusSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0uqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723810uqm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str) {
        if (!((C1725540utZ) IMMangoPlusSettings.LIZIZ.getValue()).LJ()) {
            return;
        }
        ImThreadManager.LJFF().execute(new Runnable() { // from class: X.0Khz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str2 = str;
                if (str2 != null && str2.length() != 0) {
                    try {
                        HashMap map = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
                        C1866710yZG.LJFF("click_link_message", c1849320y7D.builder());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.hlg.MangoCardReporter$reportCardClick$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }
}
