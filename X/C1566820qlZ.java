package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.settings.SettingsManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.lynx.BuildConfig;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0qlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566820qlZ {
    public static final Gson LJ = new Gson();
    public static volatile C1566820qlZ LJFF;
    public SharedPreferences LIZ;
    public HashMap<String, Object> LIZIZ;
    public final ReadWriteLock LIZJ = new ReentrantReadWriteLock();
    public Context LIZLLL = null;

    public static C1566820qlZ LIZJ() {
        if (LJFF == null) {
            synchronized (C1566820qlZ.class) {
                if (LJFF == null) {
                    LJFF = new C1566820qlZ();
                }
            }
        }
        return LJFF;
    }

    public final String LJFF() {
        SharedPreferences sharedPreferences = this.LIZ;
        String string = null;
        if (sharedPreferences == null) {
            LLog.e("LynxSettingsManager", "please call initialize first");
            return null;
        }
        if (!sharedPreferences.contains("settings")) {
            LLog.i("LynxSettingsManager", "Lynx load local cached settings: no cached.");
            return null;
        }
        try {
            string = this.LIZ.getString("settings", "");
            return string;
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.LynxSettingsManager", "tryToLoadLocalCachedSettingsString", "java/lang/ClassCastException", ProfileManager.VERSION);
            LLog.e("LynxSettingsManager", "Lynx load local cached settings exception " + e);
            return string;
        }
    }

    public final void LIZIZ(Context context) {
        String strLJFF;
        if (context != null && this.LIZ == null) {
            TraceEvent.beginSection("LynxSettingsManager.initialize");
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZLLL = context;
                    this.LIZ = KevaSpAopHook.getSharedPreferences(context, "lynx_settings_manager_sp", 0);
                    strLJFF = LJFF();
                } else {
                    strLJFF = null;
                }
            }
            HashMap<String, Object> mapLIZ = LIZ(strLJFF);
            if (mapLIZ != null) {
                LJI(mapLIZ);
            }
            TraceEvent.endSection("LynxSettingsManager.initialize");
        }
    }

    public static HashMap LIZ(String str) {
        HashMap map;
        if (str != null) {
            try {
                Gson gson = LJ;
                JsonElement jsonElement = (JsonElement) gson.fromJson(str, JsonElement.class);
                if (jsonElement != null) {
                    map = (HashMap) gson.fromJson((JsonElement) jsonElement.getAsJsonObject(), HashMap.class);
                    try {
                        LLog.i("LynxSettingsManager", "Lynx load local cached settings success");
                        return map;
                    } catch (JsonParseException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.LynxSettingsManager", "convertCachedStringToMap", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                        LLog.e("LynxSettingsManager", "Lynx settings initialize exception " + e);
                        return map;
                    } catch (IllegalStateException e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.LynxSettingsManager", "convertCachedStringToMap", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                        LLog.e("LynxSettingsManager", "Lynx settings initialize exception " + e);
                        return map;
                    } catch (Throwable th) {
                        th = th;
                        CatcherTrace.reportThrowable(th, "c.b.ly.se.set1.LynxSettingsManager", "convertCachedStringToMap", "java/lang/Throwable", ProfileManager.VERSION);
                        LLog.e("LynxSettingsManager", "Lynx settings unexpected exception " + th);
                        return map;
                    }
                }
            } catch (JsonParseException e3) {
                e = e3;
                map = null;
                CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.LynxSettingsManager", "convertCachedStringToMap", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                LLog.e("LynxSettingsManager", "Lynx settings initialize exception " + e);
                return map;
            } catch (IllegalStateException e4) {
                e = e4;
                map = null;
                CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.LynxSettingsManager", "convertCachedStringToMap", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                LLog.e("LynxSettingsManager", "Lynx settings initialize exception " + e);
                return map;
            } catch (Throwable th2) {
                th = th2;
                map = null;
            }
        }
        return null;
    }

    public final void LJI(HashMap<String, Object> map) {
        boolean z;
        ((ReentrantReadWriteLock) this.LIZJ).readLock().lock();
        HashMap<String, Object> map2 = this.LIZIZ;
        if (map2 != null && map2.equals(map)) {
            z = false;
        } else {
            z = true;
        }
        ((ReentrantReadWriteLock) this.LIZJ).readLock().unlock();
        if (z) {
            ((ReentrantReadWriteLock) this.LIZJ).writeLock().lock();
            this.LIZIZ = map;
            ((ReentrantReadWriteLock) this.LIZJ).writeLock().unlock();
            LynxEnv.inst().setSettings(this.LIZIZ);
            return;
        }
        LLog.i("LynxSettingsManager", "settings hash not changed");
    }

    public final void LIZLLL(JsonObject jsonObject, long j) {
        String string = jsonObject.toString();
        if (!BuildConfig.enable_lite.booleanValue()) {
            SettingsManager.inst().setSettingsWithTime(string, Integer.valueOf((int) j), this.LIZLLL);
        }
        synchronized (this) {
            SharedPreferences sharedPreferences = this.LIZ;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString("settings", string).putLong("settings_time", j).apply();
            }
        }
        LJI((HashMap) GsonProtectorUtils.fromJson(LJ, (JsonElement) jsonObject, HashMap.class));
    }

    public final void LJ(String str, long j) {
        LLog.i("LynxSettingsManager", "Lynx setSettings " + str);
        try {
            JsonObject jsonObject = (JsonObject) LJ.fromJson(str, JsonObject.class);
            if (jsonObject != null && jsonObject.isJsonObject()) {
                LIZLLL(jsonObject, j);
            }
        } catch (JsonParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.se.set1.LynxSettingsManager", "setSettingsWithTime", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            LLog.e("LynxSettingsManager", "Lynx set settings exception " + e);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.se.set1.LynxSettingsManager", "setSettingsWithTime", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.e("LynxSettingsManager", "Lynx settings unexpected exception " + th);
        }
    }
}
