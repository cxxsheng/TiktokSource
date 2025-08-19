package X;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423610n2a {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final Context context) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "WebSettingManager_showToast");
        transmitHandler.post(new Runnable() { // from class: X.0AmZ
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = R.string.__res_0x7f110606;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, this.b, 0));
            }
        });
    }

    public static Map LIZ(String str, String str2) {
        LinkedHashMap linkedHashMap;
        if (str != null) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(((InterfaceC1429010nBI) Annie.LJIIIZ(InterfaceC1429010nBI.class, "host")).M2(str));
            Iterator it = ((CopyOnWriteArrayList) C1482410oZQ.LIZJ).iterator();
            while (it.hasNext()) {
                linkedHashMap.putAll(((InterfaceC1423620n2b) it.next()).provide());
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        if (str2 == null || TextUtils.isEmpty(str2)) {
            return linkedHashMap;
        }
        JSONObject jSONObject = new JSONObject(str2);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys != null && itKeys.hasNext()) {
            try {
                String key = itKeys.next();
                String value = jSONObject.optString(key);
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    linkedHashMap.put(key, value);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.ba.web12", "ghea", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return linkedHashMap;
    }
}
