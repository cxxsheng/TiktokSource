package X;

import O.O;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0aO1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937180aO1 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        PublishSubject.create();
    }

    public static JSONObject LIZIZ() {
        try {
            SettingCacheV2.LIZ.getClass();
            return new JSONObject(SettingCacheV2.LIZJ());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.SettingCache", "gabtes", "java/lang/Exception", ProfileManager.VERSION);
            C937090aNs.LIZ("SettingCache#getABTest", e);
            return null;
        }
    }

    public static Context LIZJ() {
        if (C937090aNs.LIZIZ() == null) {
            try {
                return (Application) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]), null, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.SettingCache", "getApplicationUsingReflection", "java/lang/Exception", ProfileManager.VERSION);
                C936970aNg.LIZ("reflection application failed", e);
                return null;
            }
        }
        return C937090aNs.LIZIZ();
    }

    public static Object LIZLLL(String str) {
        Gson gson = C937190aO2.LIZ;
        SettingCacheV2.LIZ.getClass();
        return LIZ(SettingCacheV2.LJ(str), str);
    }

    public static Object LIZ(Object obj, String str) {
        try {
            Object objLJ = SettingCacheV2.LJ(O.C("__origin_Type__", str));
            if ((objLJ instanceof Integer) && (obj instanceof String)) {
                int iIntValue = ((Integer) objLJ).intValue();
                if (iIntValue == 0) {
                    return new JSONObject(String.valueOf(obj));
                }
                if (iIntValue == 1) {
                    return new JSONArray(String.valueOf(obj));
                }
            }
            return obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.SettingCache", "convertJsonRawValue", "java/lang/Exception", ProfileManager.VERSION);
            C937090aNs.LIZ("SettingCache", e);
            return obj;
        }
    }

    public static Object LJ(String str, Type type, Object obj, boolean z) {
        SettingCacheV2 settingCacheV2 = SettingCacheV2.LIZ;
        boolean z2 = C937100aNt.LIZIZ;
        settingCacheV2.getClass();
        return SettingCacheV2.LJIIIZ(str, obj, type, z, z2, false);
    }
}
