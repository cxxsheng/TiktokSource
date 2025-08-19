package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.zip.CRC32;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21657919ig {
    public static C21654119i4 LIZJ(Context context, String str) {
        C21654119i4 c21654119i4 = new C21654119i4();
        if (TextUtils.isEmpty(str)) {
            str = "sampling_list";
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str, 0);
        c21654119i4.LIZ = sharedPreferences.getInt("version", 0);
        c21654119i4.LIZIZ = sharedPreferences.getInt("capability", 0);
        String string = sharedPreferences.getString("config_ids", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                c21654119i4.LIZLLL = new JSONArray(string);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.sampling.EventSamplingLoader", "parseEventSamplingFromLocal", "java/lang/Throwable", ProfileManager.VERSION);
                C21668519kO.LJIJJ().LJI(12, "parseEventSamplingFromLocal config ids error", th, new Object[0]);
            }
        }
        String string2 = sharedPreferences.getString("samplings", null);
        if (!TextUtils.isEmpty(string2)) {
            try {
                LIZ(c21654119i4, new JSONArray(string2));
                return c21654119i4;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.app1.sampling.EventSamplingLoader", "parseEventSamplingFromLocal", "java/lang/Throwable", ProfileManager.VERSION);
                C21668519kO.LJIJJ().LJI(12, "parseEventSamplingFromLocal sampling config", th2, new Object[0]);
            }
        }
        return c21654119i4;
    }

    public static void LIZ(C21654119i4 c21654119i4, JSONArray jSONArray) {
        final int iOptInt;
        AbstractC21667619kF abstractC21667619kF;
        JSONArray jSONArrayOptJSONArray;
        Object objOpt;
        JSONArray jSONArrayOptJSONArray2;
        if (jSONArray != null && jSONArray.length() > 0) {
            c21654119i4.LIZJ = jSONArray;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (iOptInt = jSONObjectOptJSONObject.optInt("sampling_rate")) < 10000) {
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("sampling_method");
                        final HashSet hashSet = new HashSet();
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("events");
                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                                String strOptString = jSONArrayOptJSONArray3.optString(i2);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    hashSet.add(strOptString);
                                }
                            }
                        }
                        final HashMap map = new HashMap();
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("param_keys");
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!TextUtils.isEmpty(next) && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(next)) != null && jSONArrayOptJSONArray2.length() > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                        JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray2.optJSONArray(i3);
                                        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                                            HashSet hashSet2 = new HashSet();
                                            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                                                String strOptString2 = jSONArrayOptJSONArray4.optString(i4);
                                                if (!TextUtils.isEmpty(strOptString2)) {
                                                    hashSet2.add(strOptString2);
                                                }
                                            }
                                            arrayList.add(hashSet2);
                                        }
                                    }
                                    map.put(next, arrayList);
                                }
                            }
                        }
                        final HashMap map2 = new HashMap();
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("param_key_values");
                        if (jSONObjectOptJSONObject3 != null) {
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                if (!TextUtils.isEmpty(next2) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(next2)) != null && jSONArrayOptJSONArray.length() > 0) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i5);
                                        if (jSONObjectOptJSONObject4 != null) {
                                            HashMap map3 = new HashMap();
                                            Iterator<String> itKeys3 = jSONObjectOptJSONObject4.keys();
                                            while (itKeys3.hasNext()) {
                                                String next3 = itKeys3.next();
                                                if (!TextUtils.isEmpty(next3) && (objOpt = jSONObjectOptJSONObject4.opt(next3)) != null) {
                                                    map3.put(next3, objOpt);
                                                }
                                            }
                                            arrayList2.add(map3);
                                        }
                                    }
                                    map2.put(next2, arrayList2);
                                }
                            }
                        }
                        if (iOptInt2 != 1) {
                            if (iOptInt2 != 2) {
                                if (iOptInt2 != 3) {
                                    if (iOptInt2 != 4) {
                                        if (iOptInt2 == 6) {
                                            abstractC21667619kF = new AbstractC21667619kF(iOptInt, hashSet, map, map2) { // from class: X.19kY
                                                @Override // X.AbstractC21667619kF
                                                public final boolean LIZJ(InterfaceC21672719l4 interfaceC21672719l4) {
                                                    int iLIZ = LIZ();
                                                    if (iLIZ < 0) {
                                                        return true;
                                                    }
                                                    if (iLIZ > 0 || interfaceC21672719l4 == null) {
                                                        return false;
                                                    }
                                                    String strLIZLLL = interfaceC21672719l4.LIZLLL();
                                                    if (TextUtils.isEmpty(strLIZLLL)) {
                                                        return false;
                                                    }
                                                    String strLIZJ = interfaceC21672719l4.LIZJ();
                                                    if (TextUtils.isEmpty(strLIZJ)) {
                                                        return false;
                                                    }
                                                    String strLIZ = interfaceC21672719l4.LIZ();
                                                    if (TextUtils.isEmpty(strLIZ)) {
                                                        return false;
                                                    }
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(strLIZLLL);
                                                    sb.append(Constants.COLON_SEPARATOR);
                                                    sb.append(strLIZ);
                                                    sb.append("_");
                                                    sb.append(strLIZJ);
                                                    return !C2318511FiQ.LIZ(this.LIZ, StringBuilderCache.release(sb));
                                                }
                                            };
                                        }
                                    } else {
                                        abstractC21667619kF = new AbstractC21667619kF(iOptInt, hashSet, map, map2) { // from class: X.19kX
                                            @Override // X.AbstractC21667619kF
                                            public final boolean LIZJ(InterfaceC21672719l4 interfaceC21672719l4) {
                                                int iLIZ = LIZ();
                                                if (iLIZ < 0) {
                                                    return true;
                                                }
                                                if (iLIZ > 0 || interfaceC21672719l4 == null || TextUtils.isEmpty(interfaceC21672719l4.LIZLLL()) || TextUtils.isEmpty(interfaceC21672719l4.LIZIZ())) {
                                                    return false;
                                                }
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(interfaceC21672719l4.LIZLLL());
                                                sb.append(Constants.COLON_SEPARATOR);
                                                sb.append(interfaceC21672719l4.LIZIZ());
                                                return !C2318511FiQ.LIZ(this.LIZ, StringBuilderCache.release(sb));
                                            }
                                        };
                                    }
                                } else {
                                    abstractC21667619kF = new AbstractC21667619kF(iOptInt, hashSet, map, map2) { // from class: X.19kM
                                        @Override // X.AbstractC21667619kF
                                        public final boolean LIZJ(InterfaceC21672719l4 interfaceC21672719l4) {
                                            int iLIZ = LIZ();
                                            if (iLIZ < 0) {
                                                return true;
                                            }
                                            if (iLIZ <= 0 && interfaceC21672719l4 != null && !TextUtils.isEmpty(interfaceC21672719l4.LIZIZ())) {
                                                try {
                                                    if (Long.parseLong(interfaceC21672719l4.LIZIZ()) % ImSdkSlowDbOpCostLimitSettings.DEFAULT >= this.LIZ) {
                                                        return true;
                                                    }
                                                    return false;
                                                } catch (NumberFormatException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.app1.sampling.SamplingModDid", "isHitSamplingDrop", "java/lang/NumberFormatException", ProfileManager.VERSION);
                                                }
                                            }
                                            return false;
                                        }
                                    };
                                }
                            } else {
                                abstractC21667619kF = new AbstractC21667619kF(iOptInt, hashSet, map, map2) { // from class: X.19kk
                                    @Override // X.AbstractC21667619kF
                                    public final boolean LIZJ(InterfaceC21672719l4 interfaceC21672719l4) {
                                        int iLIZ = LIZ();
                                        if (iLIZ < 0) {
                                            return true;
                                        }
                                        if (iLIZ > 0 || interfaceC21672719l4 == null || TextUtils.isEmpty(interfaceC21672719l4.LIZIZ())) {
                                            return false;
                                        }
                                        CRC32 crc32 = new CRC32();
                                        crc32.update(interfaceC21672719l4.LIZIZ().getBytes());
                                        if (crc32.getValue() % ImSdkSlowDbOpCostLimitSettings.DEFAULT >= this.LIZ) {
                                            return true;
                                        }
                                        return false;
                                    }
                                };
                            }
                        } else {
                            abstractC21667619kF = new AbstractC21667619kF(iOptInt, hashSet, map, map2) { // from class: X.19kj
                                @Override // X.AbstractC21667619kF
                                public final boolean LIZJ(InterfaceC21672719l4 interfaceC21672719l4) {
                                    int iLIZ = LIZ();
                                    if (iLIZ < 0) {
                                        return true;
                                    }
                                    if (iLIZ <= 0 && new Random().nextInt(10000) >= this.LIZ) {
                                        return true;
                                    }
                                    return false;
                                }
                            };
                        }
                        ((ArrayList) c21654119i4.LJ).add(abstractC21667619kF);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.app1.sampling.EventSamplingLoader", "loadSamplingMapFromJsonArray", "java/lang/Throwable", ProfileManager.VERSION);
                    C21668519kO.LJIJJ().LJI(12, "loadSamplingMapFromJsonArray error", th, new Object[0]);
                    return;
                }
            }
        }
    }

    public static C21654119i4 LIZIZ(Context context, String str, JSONObject jSONObject, C21654119i4 c21654119i4) {
        if (jSONObject == null) {
            return c21654119i4;
        }
        try {
            C21654119i4 c21654119i42 = new C21654119i4();
            c21654119i42.LIZ = jSONObject.optInt("event_sampling_version", 0);
            c21654119i42.LIZIZ = jSONObject.optInt("capability", 0);
            c21654119i42.LIZLLL = jSONObject.optJSONArray("config_ids");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("samplings");
            LIZ(c21654119i42, jSONArrayOptJSONArray);
            if (TextUtils.isEmpty(str)) {
                str = "sampling_list";
            }
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
            editorEdit.putInt("capability", c21654119i42.LIZIZ);
            editorEdit.putInt("version", c21654119i42.LIZ);
            if (jSONArrayOptJSONArray != null) {
                editorEdit.putString("samplings", jSONArrayOptJSONArray.toString());
            }
            JSONArray jSONArray = c21654119i42.LIZLLL;
            if (jSONArray != null) {
                editorEdit.putString("config_ids", jSONArray.toString());
            }
            editorEdit.apply();
            return c21654119i42;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.sampling.EventSamplingLoader", "parseEventSamplingFromJson", "java/lang/Throwable", ProfileManager.VERSION);
            C21668519kO.LJIJJ().LJI(12, "parseEventSamplingFromServer", th, new Object[0]);
            return c21654119i4;
        }
    }
}
