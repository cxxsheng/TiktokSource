package X;

import android.content.Context;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.aweme.storage.disk.DiskTraceABConfig;
import com.bytedance.applog.AppLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.disktracing.DiskAccessKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1296120jix {
    @JvmStatic
    public static final String LJI() throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = (SystemClock.elapsedRealtime() + AppLog.getDid()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                sb.append(str);
            }
            String string = sb.toString();
            Intrinsics.checkNotNull(string);
            return string;
        } catch (NoSuchAlgorithmException e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.dis4.dis14", "geemiid", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return SystemClock.elapsedRealtime() + AppLog.getDid();
        }
    }

    @JvmStatic
    public static final JSONObject LJFF(JSONObject oldJson) throws JSONException {
        Intrinsics.checkNotNullParameter(oldJson, "oldJson");
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = oldJson.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int i = JSONObjectProtectorUtils.getInt(oldJson, next);
            Intrinsics.checkNotNull(next);
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) next, new String[]{"/"}, false, 0, 6, (Object) null);
            int size = listSplit$default.size();
            JSONObject jSONObject2 = jSONObject;
            for (int i2 = 0; i2 < size; i2++) {
                String str = (String) listSplit$default.get(i2);
                if (i2 == listSplit$default.size() - 1) {
                    if (jSONObject2.has(str)) {
                        JSONObjectProtectorUtils.getJSONObject(jSONObject2, str).put("size", i);
                    } else {
                        jSONObject2.put(str, new JSONObject().put("size", i));
                    }
                } else {
                    if (!jSONObject2.has(str)) {
                        jSONObject2.put(str, new JSONObject());
                    }
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, str);
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                }
            }
        }
        return jSONObject;
    }

    @JvmStatic
    public static final List<JSONObject> LJIIIZ(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        int i = 0;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                Object obj = jSONObject.get(next);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj).intValue();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(next, iIntValue);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.dis4.dis14", "splj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                int length = bytes.length;
                if (i + length > 204390) {
                    arrayList.add(jSONObject2);
                    jSONObject2 = new JSONObject();
                    i = 0;
                }
                try {
                    jSONObject2.put(next, iIntValue);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.aw.sto1.dis4.dis14", "splj", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                i += length;
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.aw.sto1.dis4.dis14", "splj", "org/json/JSONException", ProfileManager.VERSION);
                throw new RuntimeException(e3);
            }
        }
        if (i > 0) {
            arrayList.add(jSONObject2);
        }
        return arrayList;
    }

    public static void LJII(File file, List list) {
        LIZ(file, list);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2.isDirectory()) {
                    Intrinsics.checkNotNull(file2);
                    LJII(file2, list);
                } else if (file2.isFile()) {
                    Intrinsics.checkNotNull(file2);
                    LIZ(file2, list);
                }
            }
        }
    }

    @JvmStatic
    public static final List LJIIJ(int i, String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        int i2 = i * 1024;
        ArrayList arrayList = new ArrayList();
        int length = jsonString.length();
        int i3 = 0;
        while (i3 < length) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3 + i2, length);
            String strSubstring = jsonString.substring(i3, iCoerceAtMost);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            arrayList.add(strSubstring);
            i3 = iCoerceAtMost;
        }
        return arrayList;
    }

    public static void LIZ(File file, List list) {
        String absolutePath = file.getAbsolutePath();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((DiskAccessKey) it.next()).getPath(), absolutePath)) {
                    return;
                }
            }
        }
        try {
            list.add(new DiskAccessKey(absolutePath, file.lastModified() / 1000, -1L));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.aw.sto1.dis4.dis14", "akifabs2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LIZIZ(Context applicationContext, List<DiskAccessKey> keys) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(keys, "keys");
        File parentFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getParentFile();
        Intrinsics.checkNotNull(parentFile);
        String absolutePath2 = parentFile.getAbsolutePath();
        String absolutePath3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
        String absolutePath4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(applicationContext).getAbsolutePath();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null) {
            absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath();
        } else {
            absolutePath = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath3);
        sb.append("/offlineX");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absolutePath3);
        sb2.append("/luckycat_gecko_root_dir");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath3);
        sb3.append("/keva/repo");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(absolutePath4);
        sb4.append("/cjpayWebData");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(absolutePath4);
        sb5.append("/cachev2");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(absolutePath);
        sb6.append("/cachev2");
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(absolutePath);
        sb7.append("/picture/fresco_cache");
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(absolutePath2);
        sb8.append("/app_webviewbytedance_com.ss.android.ugc.aweme");
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(absolutePath2);
        sb9.append("/databases");
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append(absolutePath2);
        sb10.append("/shared_prefs");
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append(absolutePath3);
        sb11.append("/dflsof.db");
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(absolutePath3);
        sb12.append("/logs");
        Iterator it = new ArrayList(Arrays.asList(new File(StringBuilderCache.release(sb)), new File(StringBuilderCache.release(sb2)), new File(StringBuilderCache.release(sb3)), new File(StringBuilderCache.release(sb4)), new File(StringBuilderCache.release(sb5)), new File(StringBuilderCache.release(sb6)), new File(StringBuilderCache.release(sb7)), new File(StringBuilderCache.release(sb8)), new File(StringBuilderCache.release(sb9)), new File(StringBuilderCache.release(sb10)), new File(StringBuilderCache.release(sb11)), new File(StringBuilderCache.release(sb12)))).iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (file.isDirectory()) {
                String absolutePath5 = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath5, "getAbsolutePath(...)");
                if (!StringsKt__StringsJVMKt.endsWith$default(absolutePath5, "files/offlineX", false, 2, null)) {
                    String absolutePath6 = file.getAbsolutePath();
                    Intrinsics.checkNotNullExpressionValue(absolutePath6, "getAbsolutePath(...)");
                    if (!StringsKt__StringsJVMKt.endsWith$default(absolutePath6, "files/luckycat_gecko_root_dir", false, 2, null)) {
                        LJII(file, keys);
                    }
                }
                LJIIIIZZ(file, keys, 0);
            } else if (file.isFile()) {
                LIZ(file, keys);
            }
        }
    }

    public static final Map LJ(String str, List list, Map map) {
        String strRelease;
        String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(list);
        if (str2 == null) {
            return map;
        }
        if (str.length() == 0) {
            strRelease = str2;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        }
        Object objMutableMapOf = map.get(str2);
        if (objMutableMapOf == null) {
            objMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("--del-path", strRelease));
            map.put(str2, objMutableMapOf);
        }
        Intrinsics.checkNotNull(objMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        return LJ(strRelease, CollectionsKt___CollectionsKt.drop(list, 1), TypeIntrinsics.asMutableMap(objMutableMapOf));
    }

    public static void LJIIIIZZ(File dir, List keys, int i) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(keys, "keys");
        LIZ(dir, keys);
        if (i < 2 && (fileArrListFiles = dir.listFiles()) != null) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                if (file.isDirectory()) {
                    Intrinsics.checkNotNull(file);
                    LJIIIIZZ(file, keys, i + 1);
                } else if (file.isFile()) {
                    Intrinsics.checkNotNull(file);
                    LIZ(file, keys);
                }
            }
        }
    }

    public static void LJIIJJI(int i, int i2, Map map) {
        int i3;
        Intrinsics.checkNotNullParameter(map, "map");
        if (i2 > i) {
            map.clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (TypeIntrinsics.isMutableMap(value) && !Intrinsics.areEqual(str, "-dz-")) {
                if (!str.equals("cachev2") && !str.equals("app_webviewbytedance_com.ss.android.ugc.aweme") && !str.equals("cprf")) {
                    i3 = i;
                } else {
                    i3 = 3;
                }
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                LJIIJJI(i3, i2 + 1, TypeIntrinsics.asMutableMap(value));
                if (i2 == i3 || "runnableCache".equals(str)) {
                    arrayList.add(str);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
    }

    @JvmStatic
    public static final JSONObject LIZJ(Context applicationContext, List<? extends DiskAccessKey> accessKeys, HashMap<String, Long> sizeMap) {
        String absolutePath;
        String strRelease;
        File parentFile;
        String absolutePath2;
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(accessKeys, "accessKeys");
        Intrinsics.checkNotNullParameter(sizeMap, "sizeMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        File parentFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getParentFile();
        String str = "null";
        if (parentFile2 == null || (absolutePath = parentFile2.getAbsolutePath()) == null) {
            absolutePath = "null";
        }
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(applicationContext);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && (parentFile = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getParentFile()) != null && (absolutePath2 = parentFile.getAbsolutePath()) != null) {
            str = absolutePath2;
        }
        for (DiskAccessKey diskAccessKey : accessKeys) {
            String path = diskAccessKey.getPath();
            if (path != null) {
                int length = absolutePath.length();
                int length2 = str.length();
                if (StringsKt__StringsJVMKt.startsWith$default(path, absolutePath, false, 2, null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("internal");
                    String strSubstring = path.substring(length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    strRelease = StringBuilderCache.release(sb);
                } else if (StringsKt__StringsJVMKt.startsWith$default(path, str, false, 2, null)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("external");
                    String strSubstring2 = path.substring(length2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    sb2.append(strSubstring2);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = path;
                }
                Map mapLJ = LJ("", StringsKt__StringsKt.split$default((CharSequence) strRelease, new String[]{"/"}, false, 0, 6, (Object) null), linkedHashMap);
                Object linkedHashMap2 = mapLJ.get("-dz-");
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                    mapLJ.put("-dz-", linkedHashMap2);
                }
                Map mapAsMutableMap = TypeIntrinsics.asMutableMap(linkedHashMap2);
                if (sizeMap.containsKey(strRelease)) {
                    Long l = sizeMap.get(strRelease);
                    Intrinsics.checkNotNull(l);
                    mapAsMutableMap.put("sz", l);
                } else {
                    mapAsMutableMap.put("sz", Long.valueOf(C1296150jj0.LIZIZ.LIZLLL(path) / 1024));
                }
                mapAsMutableMap.put("fac", Long.valueOf(diskAccessKey.getFirst_access_count()));
                mapAsMutableMap.put("at", Long.valueOf(diskAccessKey.getAccess_time()));
            }
        }
        LIZLLL(absolutePath, str, sizeMap, linkedHashMap);
        LJIIJJI(((Number) DiskTraceABConfig.LIZJ.getValue()).intValue(), 0, linkedHashMap);
        return new JSONObject(linkedHashMap);
    }

    public static final Map LIZLLL(String str, String str2, HashMap map, Map map2) {
        long jLongValue;
        Long l;
        long jLongValue2;
        Long l2;
        String strRelease;
        long jLongValue3;
        long jLongValue4;
        Map map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map2.entrySet()) {
            Object value = entry.getValue();
            if (TypeIntrinsics.isMutableMap(value) && !Intrinsics.areEqual(value, map2.get("-dz-"))) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        long jMax = -1;
        long jLongValue5 = 0;
        long jLongValue6 = 0;
        long jLongValue7 = 0;
        long jLongValue8 = 0;
        while (true) {
            str = str;
            if (!it.hasNext()) {
                break;
            }
            Map map4 = (Map) ((Map.Entry) it.next()).getValue();
            LIZLLL(str, str2, map, map4);
            Object obj = map4.get("-dz-");
            if (TypeIntrinsics.isMutableMap(obj) && (map3 = (Map) obj) != null && map3.containsKey(ProfileManager.VERSION)) {
                Object obj2 = map3.get(ProfileManager.VERSION);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue5 += ((Long) obj2).longValue();
                Object obj3 = map3.get("3");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Long");
                jLongValue6 += ((Long) obj3).longValue();
                Object obj4 = map3.get("7");
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue7 += ((Long) obj4).longValue();
                Object obj5 = map3.get("14");
                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Long");
                jLongValue8 += ((Long) obj5).longValue();
                Object obj6 = map3.get("fac");
                Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Long");
                jMax = Math.max(jMax, ((Long) obj6).longValue());
            }
        }
        Object linkedHashMap2 = map2.get("-dz-");
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            map2.put("-dz-", linkedHashMap2);
        }
        Map mapAsMutableMap = TypeIntrinsics.asMutableMap(linkedHashMap2);
        if (!linkedHashMap.isEmpty() && !mapAsMutableMap.containsKey("sz")) {
            Object obj7 = map2.get("--del-path");
            if (obj7 instanceof String) {
                strRelease = (String) obj7;
            } else {
                strRelease = null;
            }
            if (strRelease != null) {
                if (map.containsKey(strRelease)) {
                    Object obj8 = map.get(strRelease);
                    Intrinsics.checkNotNull(obj8);
                    mapAsMutableMap.put("sz", obj8);
                } else {
                    if (StringsKt__StringsJVMKt.startsWith$default(strRelease, "internal", false, 2, null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        String strSubstring = strRelease.substring(8);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        strRelease = StringBuilderCache.release(sb);
                    } else if (StringsKt__StringsJVMKt.startsWith$default(strRelease, "external", false, 2, null)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str2);
                        String strSubstring2 = strRelease.substring(8);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb2.append(strSubstring2);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    mapAsMutableMap.put("sz", Long.valueOf(C1296150jj0.LIZIZ.LIZLLL(strRelease) / 1024));
                }
            } else {
                Long l3 = (Long) map.get("internal");
                if (l3 != null) {
                    jLongValue3 = l3.longValue();
                } else {
                    jLongValue3 = -1;
                }
                Long l4 = (Long) map.get("external");
                if (l4 != null) {
                    jLongValue4 = l4.longValue();
                } else {
                    jLongValue4 = -1;
                }
                mapAsMutableMap.put("sz", Long.valueOf(jLongValue3 + jLongValue4));
            }
        }
        if (linkedHashMap.isEmpty()) {
            Object obj9 = mapAsMutableMap.get("sz");
            if ((obj9 instanceof Long) && (l2 = (Long) obj9) != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Object obj10 = mapAsMutableMap.get("at");
            Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue9 = (jCurrentTimeMillis - ((Long) obj10).longValue()) / 86400;
            if (jLongValue9 >= 1) {
                jLongValue5 += jLongValue2;
            }
            if (jLongValue9 >= 3) {
                jLongValue6 += jLongValue2;
            }
            if (jLongValue9 >= 7) {
                jLongValue7 += jLongValue2;
            }
            if (jLongValue9 >= 14) {
                jLongValue8 += jLongValue2;
            }
        }
        mapAsMutableMap.put(ProfileManager.VERSION, Long.valueOf(jLongValue5));
        mapAsMutableMap.put("3", Long.valueOf(jLongValue6));
        mapAsMutableMap.put("7", Long.valueOf(jLongValue7));
        mapAsMutableMap.put("14", Long.valueOf(jLongValue8));
        Object obj11 = mapAsMutableMap.get("fac");
        if ((obj11 instanceof Long) && (l = (Long) obj11) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        mapAsMutableMap.put("fac", Long.valueOf(Math.max(jLongValue, jMax)));
        map2.remove("--del-path");
        mapAsMutableMap.remove("at");
        return map2;
    }
}
