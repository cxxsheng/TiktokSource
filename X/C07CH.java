package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.07CH, reason: invalid class name */
/* loaded from: classes34.dex */
public final /* synthetic */ class C07CH implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ C07CH(String str, int i, String str2, String str3) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final String str = this.a;
        final int i = this.b;
        final String str2 = this.c;
        final String str3 = this.d;
        return ((CallScope) obj).onDefault(new Runnable() { // from class: X.07CI
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String str4 = str;
                int i2 = i;
                String str5 = str2;
                String str6 = str3;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("entrance_type", str4);
                    if (i2 == 0) {
                        jSONObject.put("error_status", str5);
                        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str6);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.bu.dou1.dou33", "lam93plu1mon7", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                ((ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)).douPlusMonitor("douplus_live_entry", i2, jSONObject);
            }
        });
    }
}
