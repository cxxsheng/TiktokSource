package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.live.MixedStreamPushMode;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0OyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641020OyP extends Config {
    public String LJJJLIIL;
    public InterfaceC641520OzD LJJJLL;
    public String LJJJLZIJ;
    public String LJJJZ;
    public boolean LJJL;
    public boolean LJJLIIIIJ;
    public String LJJLIIIJ;
    public boolean LJJLIIIJILLIZJL;
    public int LJJLIIIJJI;
    public boolean LJJLIIIJJIZ;
    public boolean LJJLIIIJL;
    public boolean LJJLIIIJLJLI;
    public boolean LJJLIIJ;
    public boolean LJJLIL;
    public int LJJLL;
    public boolean LJJLI = true;
    public int LJJLIIIJLLLLLLLZ = 18;
    public MixedStreamPushMode LJJLJ = MixedStreamPushMode.ON_STREAM;
    public int LJJLJLI = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
    public int LJJZ = 10;
    public String LJJZZI = "";
    public final Map<String, C0CCD> LJJZZIII = new ConcurrentHashMap();
    public boolean LJL = false;
    public boolean LJLI = false;
    public boolean LJLIIIL = false;

    public final int LJIIL() {
        if (!TextUtils.isEmpty(this.LJJJLZIJ)) {
            if (this.LJJJLZIJ.startsWith("#")) {
                this.LJJJLZIJ = this.LJJJLZIJ.substring(1);
            }
            try {
                return Integer.valueOf(this.LJJJLZIJ, 16).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.mo.InteractConfig", "getBackgroundColorValue", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return 0;
            }
        }
        return 0;
    }

    public final void LJIILIIL(String str) {
        this.LJJJLIIL = str;
    }

    public final void LJIILJJIL(C642360P1j c642360P1j) {
        this.LJJJLL = c642360P1j;
    }
}
