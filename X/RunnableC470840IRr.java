package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC470840IRr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ JSONObject c;

    public RunnableC470840IRr(String str, String str2, JSONObject jSONObject) {
        this.a = str;
        this.b = str2;
        this.c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject;
        try {
            Lazy<Keva> lazy = MetricManager.LJIJ;
            String string = C473740IbB.LIZIZ().getString(this.a, null);
            if (string != null && string.length() != 0) {
                jSONObject = new JSONObject(string);
            } else {
                jSONObject = new JSONObject();
            }
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open_action_data_");
            sb.append(str);
            jSONObject.putOpt(StringBuilderCache.release(sb), this.c);
            C473740IbB.LIZIZ().storeString(this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.MetricManager$Companion$save$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
