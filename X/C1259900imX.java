package X;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;

/* renamed from: X.0imX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259900imX {
    public static Set LIZJ(Context context, String str) {
        return new ConcurrentSkipListSet(LIZIZ(context, "SP_EXPERIMENT_CACHE").getStringSet(str, new ConcurrentSkipListSet()));
    }

    public static Map<String, String> LIZ(Context context, String str) {
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ(context, str);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<String, ?> entry : sharedPreferencesLIZIZ.getAll().entrySet()) {
            if (entry.getValue() instanceof String) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }

    public static SharedPreferences LIZIZ(Context context, String str) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.dataplatform.cac2", "gsha1pre36", "java/lang/Exception", ProfileManager.VERSION);
            if (Build.VERSION.SDK_INT >= 24) {
                return KevaSpAopHook.getSharedPreferences(context.createDeviceProtectedStorageContext(), str, 0);
            }
            throw new RuntimeException(O.C("abtest SharedPreferences :", str));
        }
    }
}
