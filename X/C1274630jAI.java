package X;

import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatUtils;
import com.ss.android.ugc.aweme.legoImp.dex2oat.ab.EnableUploadOatResultExp;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274630jAI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, String command) {
        boolean z;
        Intrinsics.checkNotNullParameter(command, "command");
        Lazy lazy = EnableUploadOatResultExp.LIZ;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy2 = EnableUploadOatResultExp.LIZ;
        if (((Number) lazy2.getValue()).intValue() != 0) {
            if (((Number) lazy2.getValue()).intValue() == 2 || (((Number) lazy2.getValue()).intValue() == 1 && !z)) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MiPushCommandMessage.KEY_COMMAND, command);
                    jSONObject.put("time", jCurrentTimeMillis);
                    jSONObject.put("result", i);
                    int i2 = Dex2oatUtils.LIZ;
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    jSONObject.put("odex_exist", Dex2oatUtils.LJII(appContextManager.getApplicationContext()));
                    Object systemService = appContextManager.getApplicationContext().getSystemService("activity");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                    jSONObject.put("memory", memoryInfo.availMem);
                    jSONObject.put("profile_size", Dex2oatUtils.LJFF(appContextManager.getApplicationContext()));
                    Context applicationContext = appContextManager.getApplicationContext();
                    C1281970jM8 c1281970jM8 = new C1281970jM8();
                    c1281970jM8.LJII = true;
                    c1281970jM8.LIZJ = true;
                    C1281950jM6 c1281950jM6LIZIZ = C1282060jMH.LIZIZ(applicationContext, c1281970jM8);
                    c1281950jM6LIZIZ.start();
                    c1281950jM6LIZIZ.LJIIJJI();
                    jSONObject.put("cpu_status", c1281950jM6LIZIZ.LJI());
                    c1281950jM6LIZIZ.LJIILL();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.dex2.Dex2oatLogger", "rres", "java/lang/Throwable", ProfileManager.VERSION);
                }
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_dex2oat_process_result", jSONObject, "com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatLogger", "com.ss.android.ugc.aweme.legoImp.dex2oat.Dex2oatLogger", "reportResult", "(JLjava/lang/String;I)V", "0");
            }
        }
    }
}
