package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18W1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18W1 {
    public static volatile C18W1 LJIILJJIL;
    public volatile List<C18YD> LIZ;
    public volatile List<C18YD> LIZJ;
    public List<String> LJFF;
    public volatile boolean LJIIIZ;
    public volatile C1251860iZZ LJIIJ;
    public volatile List<C18YD> LJIILIIL;
    public volatile boolean LIZIZ = true;
    public long LIZLLL = 1800000;
    public long LJ = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public volatile long LJI = -1;
    public volatile long LJII = -1;
    public String LJIIIIZZ = "";
    public String LJIIL = "{}";
    public final List<String> LJIIJJI = new ArrayList();

    public static C18W1 LIZIZ() {
        if (LJIILJJIL == null) {
            synchronized (C18W1.class) {
                if (LJIILJJIL == null) {
                    LJIILJJIL = new C18W1();
                }
            }
        }
        return LJIILJJIL;
    }

    public final String LIZJ() {
        if (!TextUtils.isEmpty(this.LJIIIIZZ) && !this.LJIIIZ) {
            synchronized (this) {
                if (!this.LJIIIZ) {
                    if (C18WZ.LIZLLL().LJJIIZI) {
                        this.LJIIL = C20464714vi.LIZ(this.LJIIL, this.LJIIIIZZ);
                        this.LJIIIZ = true;
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(this.LJIIL);
                            jSONObject.put("vid", this.LJIIIIZZ);
                            this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            this.LJIIIZ = true;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.SplashAdCacheManager", "getLogExtraSubstitute", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
        }
        return this.LJIIL;
    }

    public final void LIZ(int i, long j) {
        List<String> list = this.LJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        ((ArrayList) list).add(StringBuilderCache.release(sb));
    }
}
