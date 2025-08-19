package X;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0VIR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VIR {
    public static int LIZ = 10000;
    public static final HashMap<String, Integer> LIZIZ = new HashMap<>();
    public static final HashMap<String, String> LIZJ = new HashMap<>();
    public static final HashMap<String, SoftReference<C0VIV>> LIZLLL = new HashMap<>();
    public static final TransmitHandler LJ;
    public static final HashMap<String, C0VIW> LJFF;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AccountGroupAuthService_<clinit>_mH");
        LJ = transmitHandler;
        LJFF = new HashMap<>();
    }

    public static void LIZIZ(int i, int i2, Intent intent) {
        String key;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActivityResult, requestCode=");
        sb.append(i);
        sb.append(", resultCode=");
        sb.append(i2);
        C0VYC.LIZLLL("AccountGroupAuthService", StringBuilderCache.release(sb));
        if (intent == null || (key = intent.getStringExtra("challenge")) == null) {
            key = "";
        }
        if (TextUtils.isEmpty(key)) {
            Iterator<Map.Entry<String, Integer>> it = LIZIZ.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, Integer> next = it.next();
                if (i == next.getValue().intValue()) {
                    key = next.getKey();
                    break;
                }
            }
        }
        if (TextUtils.isEmpty(key)) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        if (i2 != -1) {
            z = true;
        } else {
            z = false;
        }
        LIZ(intent, key, z);
    }

    public static void LIZ(Intent intent, String str, boolean z) {
        C0VIV c0viv;
        long jCurrentTimeMillis = System.currentTimeMillis();
        QmiHandler.removeCallbacksAndMessages2(LJ, null);
        String strRemove = LIZJ.remove(str);
        SoftReference<C0VIV> softReferenceRemove = LIZLLL.remove(str);
        LIZIZ.remove(str);
        C0VIW c0viwRemove = LJFF.remove(str);
        if (softReferenceRemove != null && (c0viv = softReferenceRemove.get()) != null) {
            int intExtra = intent.getIntExtra("code", -1);
            String stringExtra = intent.getStringExtra("auth_token");
            long j = 0;
            if (intExtra == 0 && stringExtra != null && stringExtra.length() != 0) {
                Bundle bundle = new Bundle();
                bundle.putString("auth_token", stringExtra);
                bundle.putString("token_verifier", strRemove);
                bundle.putBundle("server_app_original_result", intent.getExtras());
                if (c0viwRemove != null) {
                    j = c0viwRemove.LIZ;
                }
                bundle.putLong("monitor_start_activity_time", j);
                bundle.putLong("monitor_server_app_callback_time", jCurrentTimeMillis);
                c0viv.LIZ(bundle);
                return;
            }
            String stringExtra2 = intent.getStringExtra("message");
            Bundle extras = intent.getExtras();
            if (extras != null && extras.isEmpty()) {
                stringExtra2 = "result intent is empty";
            }
            if (z) {
                intExtra = -10;
                stringExtra2 = "user cancel";
            }
            C0V1C c0v1c = new C0V1C(intExtra, stringExtra2);
            c0v1c.LIZIZ = z;
            Bundle bundle2 = new Bundle();
            bundle2.putBundle("server_app_original_result", intent.getExtras());
            if (c0viwRemove != null) {
                j = c0viwRemove.LIZ;
            }
            bundle2.putLong("monitor_start_activity_time", j);
            bundle2.putLong("monitor_server_app_callback_time", jCurrentTimeMillis);
            c0v1c.LJFF = bundle2;
            c0viv.LJ(c0v1c);
        }
    }
}
