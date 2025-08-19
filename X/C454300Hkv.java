package X;

import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hkv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454300Hkv {
    public static C454300Hkv LJFF;
    public static InterfaceC454330Hky LJI;
    public final Context LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public boolean LJ;

    public final C454320Hkx LIZ() {
        Context context = this.LIZ;
        if (C454310Hkw.LIZJ == null) {
            synchronized (C454310Hkw.class) {
                if (C454310Hkw.LIZJ == null) {
                    C454310Hkw.LIZJ = new C454310Hkw(context);
                }
            }
        }
        List<C454320Hkx> listLIZ = C454310Hkw.LIZJ.LIZ();
        Logger.debug();
        if (!listLIZ.isEmpty()) {
            return (C454320Hkx) ((LinkedList) listLIZ).get(0);
        }
        return null;
    }

    public final boolean LIZJ() {
        Context context;
        if (this.LIZJ && (context = this.LIZ) != null) {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService("appops");
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                String packageName = context.getApplicationContext().getPackageName();
                int i = applicationInfo.uid;
                Reflect reflectOn = Reflect.on(appOpsManager);
                Class<?> cls = Integer.TYPE;
                if (((Integer) reflectOn.call("checkOpNoThrow", new Class[]{cls, cls, String.class}, Integer.valueOf(((Integer) reflectOn.field(NotificationManagerCompat.OP_POST_NOTIFICATION, cls).get()).intValue()), Integer.valueOf(i), packageName).get()).intValue() != 0) {
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.pus.wi.opp.PushUtil", "are2not6ena2", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return false;
    }

    public final void LIZLLL() {
        boolean z;
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            try {
                JSONObject jSONObject = new JSONObject(this.LIZIZ);
                boolean z2 = false;
                if (jSONObject.optInt("is_show", 0) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZJ = z;
                if (jSONObject.optInt("is_cache_message", 1) == 1) {
                    z2 = true;
                }
                this.LJ = z2;
                jSONObject.optInt("show_time_mill", 5000);
                jSONObject.optInt("is_auto_dismiss", 1);
                this.LIZLLL = jSONObject.optInt("cache_size", 2);
                jSONObject.optInt("type", 2005);
                jSONObject.optInt("flag", 1160);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.pus.wi.opp.OppoPushWindowManager", "parsePushPopWindow", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C454300Hkv(Context context) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OppoPushWindowManager_<init>_mHandler");
        this.LIZJ = false;
        this.LIZLLL = 2;
        this.LIZ = context.getApplicationContext();
        context.getSystemService("window");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0Hku
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZJ()) {
                    C454300Hkv c454300Hkv = this.a;
                    if (c454300Hkv.LJ && C454300Hkv.LIZIZ(c454300Hkv.LIZ).LIZ() != null) {
                        C454300Hkv.LJI.LIZIZ();
                    }
                }
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public static synchronized C454300Hkv LIZIZ(Context context) {
        if (LJI != null) {
            if (LJFF == null) {
                LJFF = new C454300Hkv(context);
            }
        } else {
            throw new RuntimeException("should call init(context, pushWindowDepend) in Application");
        }
        return LJFF;
    }

    public static void onEvent(Context context, String str, long j, long j2, boolean z, JSONObject... jSONObjectArr) {
        if (z) {
            if (jSONObjectArr != null && jSONObjectArr.length > 0) {
                LJI.onEvent(context, "umeng", "client_apn", str, j, j2, jSONObjectArr[0]);
                return;
            } else {
                LJI.onEvent(context, "umeng", "client_apn", str, j, j2, null);
                return;
            }
        }
        if (jSONObjectArr != null && jSONObjectArr.length > 0) {
            LJI.onEvent(context, "umeng", "apn", str, j, j2, jSONObjectArr[0]);
        } else {
            LJI.onEvent(context, "umeng", "apn", str, j, j2, null);
        }
    }
}
