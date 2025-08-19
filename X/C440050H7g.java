package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440050H7g {
    public static Boolean LIZIZ;
    public static final C440050H7g LIZJ = new C440050H7g();
    public static String LIZ = "";

    public static String LIZIZ(Context context) throws JSONException {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128).processName;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.uti.pro28", "getPackageProcessName", "java/lang/Throwable", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(e)");
            KProperty[] kPropertyArr = TicketGuardEventHelper.LIZ;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stacktrace", stackTraceString);
            TicketGuardEventHelper.onEvent("bd_ticket_guard_get_package_process_name_error", jSONObject);
            return null;
        }
    }

    public final boolean LIZJ(Context context) {
        if (C440580H9h.LIZ()) {
            return C709802j7.LIZJ(context);
        }
        if (LIZIZ == null) {
            synchronized (this) {
                if (LIZIZ == null) {
                    String strLIZ = LIZ(context);
                    String strLIZIZ = LIZIZ(context);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("curProcessName=");
                    sb.append(strLIZ);
                    sb.append(", packageProcessName=");
                    sb.append(strLIZIZ);
                    C812910Vny.LIZ("ProcessUtils", StringBuilderCache.release(sb));
                    LIZIZ = Boolean.valueOf(TextUtils.equals(strLIZ, strLIZIZ));
                }
            }
        }
        return Intrinsics.areEqual(LIZIZ, Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C440050H7g.LIZ(android.content.Context):java.lang.String");
    }
}
