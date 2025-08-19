package X;

import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VK7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VK7 implements WeakHandler.IHandler, C0VEP {
    public static volatile C0VK7 c;
    public final C0V0G a = C798630VEk.LIZ();
    public final WeakHandler b;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public C0VK7() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "AccountShareImpl_<init>_mHandler");
        this.b = weakHandler;
    }

    @Override // X.C0VEP
    public final void LIZ(String str, InterfaceC461280HwB interfaceC461280HwB) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            ThreadPlus.submitRunnable(new RunnableC461260Hw9(this, str, interfaceC461280HwB));
        } else {
            onQueryShareAccountEvent(false, "param invalid");
        }
    }

    public void onQueryShareAccountEvent(boolean z, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!z) {
                jSONObject.put("result", 0);
                jSONObject.put("errorMsg", str);
            } else {
                jSONObject.put("result", 1);
            }
            C804750Vao.LIZ("passport_query_share_account", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.AccountShareImpl", "onQueryShareAccountEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
