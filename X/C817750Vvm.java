package X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.collection.RenamedArraySet;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.BridgeMethodInfo;
import com.bytedance.sdk.bridge.auth.AbsBridgeAuthFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0Vvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817750Vvm extends AbsBridgeAuthFilter<String> {
    public static final String[] LIZIZ = {"second_verify.fetch", "second_verify.close", "second_verify.toast", "second_verify.hideLoading", "second_verify.showLoading", "second_verify.isSmsAvailable", "second_verify.openSms", "second_verify.copy"};
    public static volatile C817750Vvm LIZJ;
    public volatile boolean LIZ;

    public C817750Vvm() {
        new RenamedArraySet(Arrays.asList(LIZIZ));
    }

    public static C817750Vvm LIZ() {
        if (LIZJ == null) {
            synchronized (C817750Vvm.class) {
                if (LIZJ == null) {
                    LIZJ = new C817750Vvm();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.sdk.bridge.auth.AbsBridgeAuthFilter
    public final boolean auth(String str, BridgeMethodInfo bridgeMethodInfo) {
        String host;
        String str2 = str;
        String strHost = null;
        if (!TextUtils.isEmpty(str2)) {
            try {
                host = Uri.parse(str2).getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.twice_verify.js.TwiceVerifyBridgeAuthFilter", "parseHost", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            host = null;
        }
        if (!TextUtils.isEmpty(host)) {
            C811140Vl7 c811140Vl7LIZJ = C811140Vl7.LIZJ();
            if (c811140Vl7LIZJ.LJ == null) {
                c811140Vl7LIZJ.LJ = new ArrayList();
            }
            InterfaceC811170VlA interfaceC811170VlA = c811140Vl7LIZJ.LIZIZ;
            if (interfaceC811170VlA != null) {
                strHost = interfaceC811170VlA.host();
            }
            if (!TextUtils.isEmpty(strHost)) {
                try {
                    if (!TextUtils.isEmpty(strHost)) {
                        String host2 = Uri.parse(strHost).getHost();
                        if (host2 != null && !((ArrayList) c811140Vl7LIZJ.LJ).contains(host2)) {
                            ((ArrayList) c811140Vl7LIZJ.LJ).add(host2);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sd.ac.twice_verify.twi3", "parseHost", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            List<String> list = c811140Vl7LIZJ.LJ;
            if (list != null && ((ArrayList) list).contains(host)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
