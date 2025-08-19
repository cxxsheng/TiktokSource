package X;

import Y.ACallableS224S0000000_31;
import Y.AConsumerS188S0000000_31;
import Y.AFunctionS236S0000000_31;
import android.app.Application;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564490qho {
    public static final Map<String, JSONObject> LIZ = new ConcurrentHashMap();
    public static final Map<String, Map<String, Object>> LIZIZ = new ConcurrentHashMap();
    public static final String LIZJ = "annie_setting_from_server_key";
    public static SharedPreferences LIZLLL;
    public static SharedPreferences LJ;

    public static SharedPreferences LIZ() {
        if (LJ == null) {
            Application application = null;
            if (!C1482800oa3.LJI || C1482800oa3.LIZ == null) {
                return null;
            }
            if (C1482800oa3.LJI) {
                application = C1482800oa3.LIZ;
            }
            LJ = KevaSpAopHook.getSharedPreferences(application, "annie_setting_sp_local_test", 0);
        }
        return LJ;
    }

    static {
        LIZIZ();
        boolean z = C1564510qhq.LIZ;
        C1564510qhq.LIZIZ.observeOn(Schedulers.io()).map(new AFunctionS236S0000000_31(0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS188S0000000_31(0), new AConsumerS188S0000000_31(1));
        C1564510qhq.LIZJ.map(new AFunctionS236S0000000_31(1)).subscribe(new AConsumerS188S0000000_31(2), new AConsumerS188S0000000_31(3));
    }

    public static SharedPreferences LIZIZ() {
        Application application;
        SharedPreferences sharedPreferences = LIZLLL;
        if (sharedPreferences == null) {
            sharedPreferences = null;
            Application application2 = null;
            if (C1482800oa3.LJI) {
                application = C1482800oa3.LIZ;
            } else {
                application = null;
            }
            if (application != null) {
                if (C1482800oa3.LJI) {
                    application2 = C1482800oa3.LIZ;
                }
                LIZLLL = KevaSpAopHook.getSharedPreferences(application2, "annie_setting_sp", 0);
                if (IConditionCallKt.enableJsonOpt()) {
                    Observable.fromCallable(new ACallableS224S0000000_31(1)).subscribeOn(Schedulers.io()).subscribe();
                } else {
                    try {
                        SharedPreferences sharedPreferences2 = LIZLLL;
                        String str = LIZJ;
                        ((ConcurrentHashMap) LIZ).put(str, new JSONObject(sharedPreferences2.getString(str, "")));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.se.set.ann2", "gorinlocsetsp", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init e: ");
                        sb.append(e);
                        C1484260ocP.LIZ("AnnieSettingCache", StringBuilderCache.release(sb));
                        ((ConcurrentHashMap) LIZ).put(LIZJ, new JSONObject());
                    }
                }
                return LIZLLL;
            }
        }
        return sharedPreferences;
    }

    public static Boolean LIZLLL(String str) {
        boolean z;
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ.LIZ.LIZ && LIZ() != null && LIZ().contains(str)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static Object LIZJ(Type type, Object obj, String str) throws NumberFormatException {
        SharedPreferences sharedPreferences;
        Object objFromJson;
        SharedPreferences sharedPreferences2;
        SharedPreferences sharedPreferences3;
        SharedPreferences sharedPreferences4;
        SharedPreferences sharedPreferences5;
        SharedPreferences sharedPreferences6;
        SharedPreferences sharedPreferences7;
        if (!(Annie.LJIIIIZZ(InterfaceC1547170qFs.class) instanceof C1482480oZX)) {
            return ((InterfaceC1547170qFs) Annie.LJIIIIZZ(InterfaceC1547170qFs.class)).LJLZ(type, obj, str);
        }
        LIZIZ();
        if (type == Boolean.class) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (LIZLLL(str).booleanValue() && (sharedPreferences7 = LJ) != null) {
                zBooleanValue = sharedPreferences7.getBoolean(str, zBooleanValue);
            } else {
                JSONObject jSONObject = (JSONObject) ((ConcurrentHashMap) LIZ).get("annie_setting_from_server_key");
                if (jSONObject != null) {
                    try {
                        zBooleanValue = JSONObjectProtectorUtils.getBoolean(jSONObject, str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.se.set.ann2", "gboo", "java/lang/Exception", ProfileManager.VERSION);
                        try {
                            if (JSONObjectProtectorUtils.getInt(jSONObject, str) != 0) {
                                zBooleanValue = true;
                            } else {
                                zBooleanValue = false;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.ann.se.set.ann2", "gboo", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }
        if (type != Integer.class && type != Short.class) {
            if (type == Float.class) {
                float fFloatValue = ((Float) obj).floatValue();
                if (LIZLLL(str).booleanValue() && (sharedPreferences6 = LJ) != null) {
                    fFloatValue = sharedPreferences6.getFloat(str, fFloatValue);
                } else {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZ;
                    if (concurrentHashMap.get("annie_setting_from_server_key") != null) {
                        fFloatValue = (float) ((JSONObject) concurrentHashMap.get("annie_setting_from_server_key")).optDouble(str, fFloatValue);
                    }
                }
                return Float.valueOf(fFloatValue);
            }
            if (type == Long.class) {
                long jLongValue = ((Long) obj).longValue();
                if (LIZLLL(str).booleanValue() && (sharedPreferences5 = LJ) != null) {
                    jLongValue = sharedPreferences5.getLong(str, jLongValue);
                } else {
                    ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZ;
                    if (concurrentHashMap2.get("annie_setting_from_server_key") != null) {
                        jLongValue = ((JSONObject) concurrentHashMap2.get("annie_setting_from_server_key")).optLong(str, jLongValue);
                    }
                }
                return Long.valueOf(jLongValue);
            }
            if (type == Double.class) {
                double dDoubleValue = ((Double) obj).doubleValue();
                if (LIZLLL(str).booleanValue() && (sharedPreferences4 = LJ) != null) {
                    try {
                        dDoubleValue = Double.parseDouble(sharedPreferences4.getString(str, String.valueOf(dDoubleValue)));
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.ann.se.set.ann2", "gdou1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                } else {
                    ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) LIZ;
                    if (concurrentHashMap3.get("annie_setting_from_server_key") != null) {
                        dDoubleValue = ((JSONObject) concurrentHashMap3.get("annie_setting_from_server_key")).optDouble(str, dDoubleValue);
                    }
                }
                return Double.valueOf(dDoubleValue);
            }
            if (type == String.class) {
                String str2 = (String) obj;
                if (LIZLLL(str).booleanValue() && (sharedPreferences3 = LJ) != null) {
                    return sharedPreferences3.getString(str, str2);
                }
                ConcurrentHashMap concurrentHashMap4 = (ConcurrentHashMap) LIZ;
                if (concurrentHashMap4.get("annie_setting_from_server_key") == null) {
                    return str2;
                }
                return ((JSONObject) concurrentHashMap4.get("annie_setting_from_server_key")).optString(str, str2);
            }
            try {
                Map<String, Map<String, Object>> map = LIZIZ;
                if (((ConcurrentHashMap) map).get("annie_setting_from_server_key") == null) {
                    ((ConcurrentHashMap) map).put("annie_setting_from_server_key", new ConcurrentHashMap());
                }
                if (((Map) ((ConcurrentHashMap) map).get("annie_setting_from_server_key")).containsKey(str)) {
                    try {
                        objFromJson = ((Map) ((ConcurrentHashMap) map).get("annie_setting_from_server_key")).get(str);
                        if (objFromJson == null) {
                            return obj;
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.ann.se.set.ann2", "gob", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    }
                } else {
                    Map<String, JSONObject> map2 = LIZ;
                    String string = "";
                    if (((ConcurrentHashMap) map2).get("annie_setting_from_server_key") != null) {
                        string = ((JSONObject) ((ConcurrentHashMap) map2).get("annie_setting_from_server_key")).optString(str, "");
                    }
                    if (LIZLLL(str).booleanValue() && (sharedPreferences2 = LJ) != null) {
                        string = sharedPreferences2.getString(str, string);
                    }
                    objFromJson = GsonProtectorUtils.fromJson(new GsonBuilder().create(), string, type);
                    if (objFromJson == null) {
                        ((Map) ((ConcurrentHashMap) LIZIZ).get("annie_setting_from_server_key")).remove(str);
                        return obj;
                    }
                    ((Map) ((ConcurrentHashMap) LIZIZ).get("annie_setting_from_server_key")).put(str, objFromJson);
                }
                return objFromJson;
            } catch (JsonSyntaxException e5) {
                CatcherTrace.reportThrowable(e5, "c.b.a.ann.se.set.ann2", "gob", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                return obj;
            }
        }
        int iIntValue = ((Integer) obj).intValue();
        if (LIZLLL(str).booleanValue() && (sharedPreferences = LJ) != null) {
            iIntValue = sharedPreferences.getInt(str, iIntValue);
        } else {
            ConcurrentHashMap concurrentHashMap5 = (ConcurrentHashMap) LIZ;
            if (concurrentHashMap5.get("annie_setting_from_server_key") != null) {
                iIntValue = ((JSONObject) concurrentHashMap5.get("annie_setting_from_server_key")).optInt(str, iIntValue);
            }
        }
        return Integer.valueOf(iIntValue);
    }
}
