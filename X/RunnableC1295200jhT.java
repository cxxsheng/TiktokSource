package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.ttsetting.TTSettingDataManager;
import com.bytedance.ies.ugc.aweme.ttsetting.model.TTSettingData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0jhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1295200jhT implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public RunnableC1295200jhT(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TTSettingDataManager tTSettingDataManager = TTSettingDataManager.INSTANCE;
        GsonProtectorUtils.fromJson(new Gson(), this.a, TTSettingData.class);
        TTSettingDataManager tTSettingDataManager2 = TTSettingDataManager.INSTANCE;
        TTSettingDataManager.LIZIZ = new JSONObject(this.a);
        if (TTSettingDataManager.LIZLLL) {
            TTSettingDataManager.INSTANCE.getClass();
            TTSettingDataManager.LJFF();
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "TTSettingDataManager$loadFromLocal$1_run");
            transmitHandler.post(new Runnable() { // from class: X.0jhV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TTSettingDataManager.INSTANCE.getClass();
                    TTSettingDataManager.LJFF();
                }
            });
        }
    }
}
