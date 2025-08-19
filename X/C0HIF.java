package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HIF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HIF {
    public static final String LIZ;
    public static final C0HIG LIZIZ;
    public static String LIZJ;
    public static boolean LIZLLL;
    public static final JSONObject LJ;
    public static Boolean LJFF;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0HIG] */
    static {
        String str = Build.VERSION.SDK;
        str.toString();
        LIZ = str;
        LIZIZ = new Object() { // from class: X.0HIG
        };
        LJ = new JSONObject();
    }

    public static String LIZ() {
        if (StringUtils.isEmpty(LIZJ)) {
            LIZJ = LIZIZ("ro.build.version.emui");
        }
        if (StringUtils.isEmpty(LIZJ)) {
            LIZJ = LIZIZ("ro.build.version.magic");
        }
        if (!StringUtils.isEmpty(LIZJ)) {
            return String.valueOf(LIZJ);
        }
        return LIZ;
    }

    public static void LIZJ() {
        if (LIZLLL) {
            return;
        }
        try {
            if (LIZLLL()) {
                String strLIZIZ = LIZIZ("hw_sc.build.os.apiversion");
                String strLIZIZ2 = LIZIZ("hw_sc.build.os.releasetype");
                String strLIZIZ3 = LIZIZ("hw_sc.build.platform.version");
                JSONObject jSONObject = LJ;
                jSONObject.put("api_version", strLIZIZ);
                jSONObject.put("release_type", strLIZIZ2);
                jSONObject.put("version", strLIZIZ3);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha10.UgRomVersionUtils", "initHarmonyOsVersion", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        LIZLLL = true;
    }

    public static boolean LIZLLL() {
        try {
            Boolean bool = LJFF;
            if (bool != null) {
                return bool.booleanValue();
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
            Method method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual("harmony", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0])));
            LJFF = boolValueOf;
            if (boolValueOf == null) {
                return false;
            }
            return boolValueOf.booleanValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha10.UgRomVersionUtils", "ishar1os", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static String LIZIZ(String str) {
        LIZIZ.getClass();
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
        return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }

    public static boolean LJ(List list, List list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i >= list2.size()) {
                return true;
            }
            ArrayList arrayList = (ArrayList) list;
            if (((Number) arrayList.get(i)).intValue() > ((Number) list2.get(i)).intValue()) {
                return true;
            }
            if (((Number) arrayList.get(i)).intValue() < ((Number) list2.get(i)).intValue()) {
                return false;
            }
        }
        if (((ArrayList) list).size() < list2.size()) {
            return false;
        }
        return true;
    }

    public static boolean LJFF(List list, List list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i >= list2.size()) {
                return false;
            }
            ArrayList arrayList = (ArrayList) list;
            if (((Number) arrayList.get(i)).intValue() < ((Number) list2.get(i)).intValue()) {
                return true;
            }
            if (((Number) arrayList.get(i)).intValue() > ((Number) list2.get(i)).intValue()) {
                return false;
            }
        }
        if (((ArrayList) list).size() > list2.size()) {
            return false;
        }
        return true;
    }
}
