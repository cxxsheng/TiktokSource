package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC20060013Ud implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC20059713Ua a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC20059713Ua interfaceC20059713Ua = this.a;
        final boolean z = this.b;
        final String str = this.c;
        final int i = this.d;
        final int i2 = this.e;
        final String str2 = this.f;
        final C13UT c13ut = (C13UT) interfaceC20059713Ua;
        c13ut.getClass();
        if (!PlayerSettingCenter.getDisableRedundantMonitor()) {
            C20059413Tx.LIZIZ().isDebug();
            C20059413Tx.LIZLLL.execute(new Runnable() { // from class: X.13Ub
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C13UT c13ut2 = c13ut;
                    boolean z2 = z;
                    String str3 = str;
                    int i3 = i;
                    int i4 = i2;
                    String str4 = str2;
                    c13ut2.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("disableAutoDiskCacheManagement", z2);
                        jSONObject.put("key", str3);
                        jSONObject.put("oldContentLength", i3);
                        jSONObject.put("newContentLength", i4);
                        jSONObject.put("previousInfo", str4);
                        c13ut2.LIZ.LJ.getPlayerCommonParamManager().LIZIZ(jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.VideoCachePreloader$11", "lambda$onContentLengthNotMatch$1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C20059413Tx.LJII().monitorCommonLog("aweme_play_content_length_not_match", jSONObject);
                }
            });
        }
    }

    public RunnableC20060013Ud(InterfaceC20059713Ua interfaceC20059713Ua, boolean z, String str, int i, int i2, String str2, String str3) {
        this.a = interfaceC20059713Ua;
        this.b = z;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = str3;
    }
}
