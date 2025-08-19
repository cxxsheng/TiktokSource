package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.network.NetUtil;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.14x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class RunnableC20472914x2 implements Runnable {
    public static final RunnableC20472914x2 a = new RunnableC20472914x2();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        JSONArray jSONArrayOptJSONArray;
        try {
            String strBody = NetworkWrapper.executePostAddTag("https://polaris.zijieapi.com/luckycat/crossover/v:version/general_get_time_token/", new JSONObject(), true).body();
            if (!TextUtils.isEmpty(strBody)) {
                LuckyDogLogger.i("LuckyTimerNetworkManager", "doSilentTimerRequest，request success");
                JSONObject jSONObject = new JSONObject(strBody);
                if (NetUtil.isApiSuccess(jSONObject)) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("cross_tokens")) != null && jSONArrayOptJSONArray.length() != 0) {
                        StringBuffer stringBuffer = new StringBuffer();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            stringBuffer.append(jSONArrayOptJSONArray.get(i));
                            if (i < jSONArrayOptJSONArray.length() - 1) {
                                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                        }
                        SharePrefHelper.getInstance().setPref("general_silent_time_token", stringBuffer.toString());
                        LuckyDogLogger.i("LuckyTimerNetworkManager", jSONArrayOptJSONArray.toString());
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            InterfaceC20473014x3 interfaceC20473014x3 = (InterfaceC20473014x3) C1127650fLE.LIZ(InterfaceC20473014x3.class);
                            if (interfaceC20473014x3 != null) {
                                interfaceC20473014x3.LIZIZ("silent", JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i2), null, null);
                            }
                        }
                        return;
                    }
                    LuckyDogLogger.i("LuckyTimerNetworkManager", "doSilentTimerRequest，request success but data is null");
                    return;
                }
                C20473214x5.c.getClass();
                C20473214x5.LJJ();
                return;
            }
            C20473214x5.c.getClass();
            C20473214x5.LJJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.n.LuckyTimerNetworkManager$silentReport$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyTimerNetworkManager", th.getMessage());
        }
    }
}
