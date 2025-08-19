package X;

import android.webkit.JavascriptInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C823320WBj {
    public final InterfaceC823360WBn LIZ;
    public final /* synthetic */ C0WBV LIZIZ;

    @JavascriptInterface
    public void offMethodParams(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JS called method ======= offMethodParams(");
        sb.append(str);
        sb.append(")");
        StringBuilderCache.release(sb);
    }

    @JavascriptInterface
    public void onMethodParams(String str) {
        try {
            JSONObjectProtectorUtils.getString(new JSONObject(str), "__callback_id");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.met1.JsBridgeModule$AndroidJsInterface", "onMethodParams", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @JavascriptInterface
    public void callMethodParams(final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JS called method ======= callMethodParams(");
        sb.append(str);
        sb.append(")");
        StringBuilderCache.release(sb);
        TransmitHandler transmitHandler = this.LIZIZ.LIZIZ;
        if (transmitHandler == null) {
            return;
        }
        transmitHandler.post(new Runnable() { // from class: X.0WBl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LIZ.LIZ(new C0WC0(this.b.LIZIZ, str));
            }
        });
    }

    public C823320WBj(C0WBV c0wbv, InterfaceC823360WBn interfaceC823360WBn) {
        this.LIZIZ = c0wbv;
        this.LIZ = interfaceC823360WBn;
    }
}
