package X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.PowerManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450550Hes implements InterfaceC450610Hey {
    public final Context LIZ;
    public final C450580Hev LIZIZ = new C0HBJ<String>() { // from class: X.0Hev
        @Override // X.C0HBJ
        public final String create(Object[] objArr) {
            return UUID.randomUUID().toString();
        }
    };
    public final InterfaceC450600Hex LIZJ;
    public final C0HK3 LIZLLL;
    public long LJ;

    public final boolean LIZJ() {
        try {
            return ((PowerManager) this.LIZ.getSystemService("power")).isInteractive();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.sta1.ProcessStatsConfigProvider", "isscro", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final String LIZIZ() {
        String strLJIIIIZZ = ToolUtils.LJIIIIZZ(this.LIZ);
        if (strLJIIIIZZ != null && strLJIIIIZZ.contains(Constants.COLON_SEPARATOR)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_");
            sb.append(strLJIIIIZZ.split(Constants.COLON_SEPARATOR)[1]);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final boolean LIZLLL() {
        try {
            Intent intentRegisterReceiver = PushCommonSupport.getInstance().getIPushCommonConfiguration().registerReceiver(this.LIZ, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                if (intentRegisterReceiver.getIntExtra("plugged", -1) == 2) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.sta1.ProcessStatsConfigProvider", "isUsbCharging", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    public final void LIZ(C450570Heu c450570Heu) throws JSONException {
        boolean z;
        Object obj;
        Object obj2;
        try {
            if (TextUtils.isEmpty(LIZIZ())) {
                return;
            }
            if ((c450570Heu.LIZJ - c450570Heu.LIZIZ) - c450570Heu.LJI <= TimeUnit.SECONDS.toMillis(5L)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                C0HRI c0hri = (C0HRI) C0HKM.LIZ(C0HRI.class);
                String strLIZIZ = LIZIZ();
                JSONObject jSONObject = new JSONObject();
                String str = "0";
                if (!c450570Heu.LJII) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                jSONObject.put("foreground", obj);
                if (!c450570Heu.LJIIIIZZ) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                jSONObject.put("screenOn", obj2);
                if (c450570Heu.LJIIIZ) {
                    str = ProfileManager.VERSION;
                }
                jSONObject.put("usbCharging", str);
                jSONObject.put("blockTimeStamp", this.LJ + c450570Heu.LJI);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("push_block_stats");
                sb.append(strLIZIZ);
                c0hri.monitorStatusAndDuration(StringBuilderCache.release(sb), 0, jSONObject, null);
                this.LJ = 0L;
                return;
            }
            if (!C441120HBj.LIZIZ().LIZLLL() && !LIZJ() && !LIZLLL()) {
                this.LJ += c450570Heu.LJI;
            } else {
                this.LJ = 0L;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.sta1.ProcessStatsConfigProvider", "calcBlockDuration", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJ(boolean z) throws JSONException {
        String key;
        Context context = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttpush_statistics_");
        sb.append(ToolUtils.LJIIIIZZ(this.LIZ));
        int i = 0;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, StringBuilderCache.release(sb), 0);
        C0HRI c0hri = (C0HRI) C0HKM.LIZ(C0HRI.class);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Map<String, ?> all = sharedPreferences.getAll();
        if (all == null) {
            return;
        }
        String strLIZIZ = LIZIZ();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            try {
                key = entry.getKey();
            } catch (Exception e) {
                e = e;
            }
            if (key != null && key.startsWith("push_stats_")) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject((String) value);
                    String strOptString = jSONObject2.optString("session");
                    if (!TextUtils.isEmpty(strOptString) && (z || !TextUtils.equals(strOptString, get(new Object[i])))) {
                        long jOptLong = jSONObject2.optLong("bg_duration");
                        try {
                            long jOptLong2 = jSONObject2.optLong("fg_duration");
                            jSONObject.put("bg_duration", jOptLong);
                            jSONObject.put("fg_duration", jOptLong2);
                            InterfaceC450600Hex interfaceC450600Hex = this.LIZJ;
                            try {
                                StringBuilder sb2 = StringBuilderCache.get();
                                try {
                                    sb2.append("save to monitor: ");
                                    sb2.append(jSONObject2);
                                    interfaceC450600Hex.d(StringBuilderCache.release(sb2));
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("push_alive_stats");
                                    sb3.append(strLIZIZ);
                                    try {
                                        c0hri.monitorStatusAndDuration(StringBuilderCache.release(sb3), 0, jSONObject, jSONObject2);
                                        try {
                                            editorEdit.remove(key);
                                            if (this.LIZLLL != null) {
                                                JSONObject jSONObject3 = new JSONObject();
                                                jSONObject3.put("process", ToolUtils.LJIIIIZZ(this.LIZ));
                                                jSONObject3.put("session", strOptString);
                                                jSONObject.put("bg_duration", jOptLong);
                                                try {
                                                    jSONObject.put("fg_duration", jOptLong2);
                                                    this.LIZLLL.onEventV3("pushsdk_alive_stats", jSONObject3);
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    CatcherTrace.reportThrowable(e, "c.b.pus.sta1.ProcessStatsConfigProvider", "submitAndUploadSync", "java/lang/Exception", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                    i = 0;
                                                }
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                }
                            } catch (Exception e6) {
                                e = e6;
                            }
                        } catch (Exception e7) {
                            e = e7;
                        }
                    }
                }
                i = 0;
            } else {
                return;
            }
        }
        editorEdit.apply();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Hev] */
    public C450550Hes(Context context, C447270HZa c447270HZa, C0HK3 c0hk3) {
        this.LIZ = context;
        this.LIZJ = c447270HZa;
        this.LIZLLL = c0hk3;
    }
}
