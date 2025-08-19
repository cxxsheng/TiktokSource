package X;

import android.app.ActivityManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12ZC, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12ZC {
    public static String LIZ;

    public static List LIZLLL(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(301475535);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    public static boolean LJII(String str) {
        return !LJIIIIZZ(str);
    }

    public static boolean LJIIIIZZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.uti.Utils", "closeSafely", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.uti.Utils", "closeSafely", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static boolean LIZ(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str) || "unknown".equalsIgnoreCase(str) || "Null".equalsIgnoreCase(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            if (i < str.length()) {
                if (str.charAt(i) != '0') {
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        return !z;
    }

    public static void LJI(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            try {
                if (sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.endTransaction();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.uti.Utils", "endDbTransactionSafely", "java/lang/Throwable", ProfileManager.VERSION);
                C21668519kO.LJIJJ().LJIILL("end transaction failed", th, new Object[0]);
            }
        }
    }

    public static JSONObject LJFF(JSONObject jSONObject) {
        Iterator<String> itKeys;
        if (jSONObject == null || (itKeys = jSONObject.keys()) == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        while (itKeys.hasNext()) {
            linkedList.add(itKeys.next());
        }
        try {
            return new JSONObject(jSONObject, (String[]) linkedList.toArray(new String[0]));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.uti.Utils", "copyJson", "java/lang/Exception", ProfileManager.VERSION);
            C21668519kO.LJIJJ().LJIILL("copyJson failed", e, new Object[0]);
            return jSONObject;
        }
    }

    public static long LJIIIZ(JSONObject jSONObject, String str) {
        try {
            return Long.parseLong(jSONObject.optString(str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.uti.Utils", "optlon", "java/lang/Throwable", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static void LJ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.app1.uti.Utils", "cop", "org/json/JSONException", ProfileManager.VERSION);
                C21668519kO.LJIJJ().LJIILL("copy failed", e, new Object[0]);
            }
        }
    }
}
