package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkExceptionUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.AppActivateManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14xD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class RunnableC20474014xD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ AppActivateManager b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int iCheckApiException;
        String localizedMessage;
        String simpleName;
        try {
            String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/ack_install/", new JSONObject(), true).body();
            if (!TextUtils.isEmpty(strBody)) {
                JSONObject jSONObject = new JSONObject(strBody);
                if (NetUtil.isApiSuccess(jSONObject)) {
                    this.b.a = true;
                    SharePrefHelper.getInstance("luckydog_task_union.prefs").setPref("key_is_reported", true);
                    iCheckApiException = -2;
                    localizedMessage = "";
                    simpleName = "";
                } else {
                    iCheckApiException = jSONObject.optInt("err_no", -1);
                    localizedMessage = "";
                    simpleName = "";
                }
            } else {
                iCheckApiException = -2;
                localizedMessage = "";
                simpleName = "";
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.AppActivateManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("AppActivateManager", th.getMessage());
            iCheckApiException = NetworkExceptionUtil.checkApiException(LuckyDogApiConfigManager.INSTANCE.getAppContext(), th);
            localizedMessage = th.getLocalizedMessage();
            simpleName = th.getClass().getSimpleName();
        }
        LuckyDogEventHelper.onInstallEvent(this.b.a, iCheckApiException, localizedMessage, simpleName);
        if (!this.b.a && !this.a) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AppActivateManager$2_run");
            transmitHandler.postDelayed(new Runnable() { // from class: X.14xE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.LJFF(true);
                }
            }, 1000L);
        }
    }

    public RunnableC20474014xD(AppActivateManager appActivateManager, boolean z) {
        this.b = appActivateManager;
        this.a = z;
    }
}
