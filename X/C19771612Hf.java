package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.12Hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19771612Hf {
    public static final C19771612Hf LIZIZ = C19771712Hg.LIZ;
    public boolean LIZ;

    public final void LIZ(final InterfaceC19771812Hh interfaceC19771812Hh) {
        if (SettingsManager.getInstance().getIntValue("check_lark_inhouse_net", 0) != 1) {
            if (interfaceC19771812Hh != null) {
                interfaceC19771812Hh.LIZ();
            }
        } else {
            final boolean z = true;
            Task.callInBackground(new Callable() { // from class: X.12I8
                @Override // java.util.concurrent.Callable
                public final Object call() throws IOException {
                    if (z) {
                        try {
                            Socket socket = new Socket();
                            socket.connect(new InetSocketAddress("aweme-beta.bytedance.net", 80), 5000);
                            this.LIZ = socket.isConnected();
                            if (this.LIZ) {
                                TrackerAttributionWrapper.LIZLLL("in_house_event", "com.ss.android.ugc.aweme.update.InHouseHelper", "com.ss.android.ugc.aweme.update.InHouseHelper$startInHouseCheckTask$1", "call", "()Lkotlin/Unit;", "0");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.upd.InHouseHelper$startInHouseCheckTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    InterfaceC19771812Hh interfaceC19771812Hh2 = interfaceC19771812Hh;
                    if (interfaceC19771812Hh2 != null) {
                        interfaceC19771812Hh2.LIZ();
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            });
        }
    }
}
