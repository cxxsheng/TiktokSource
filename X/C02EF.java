package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.datacenter.storage.ConfigCacheManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02EF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EF {
    public static final ConcurrentHashMap<String, Object> LIZ;
    public static final Keva LIZIZ;
    public static final List<String> LIZJ;
    public static final Map<String, String> LIZLLL;
    public static final Map<String, String> LJ;
    public static final Set<String> LJFF;
    public static final int LJI;
    public static Set<String> LJII;
    public static final C02EF LJIIIIZZ = new C02EF();

    public static void LIZ() {
        C02EL c02elLJFF = C02EL.LJFF();
        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
        if (!c02elLJFF.LJIIJ().LJII()) {
            return;
        }
        String strLIZJ = LIZJ();
        C02EL c02elLJFF2 = C02EL.LJFF();
        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF2, "DataProvider.getInstance()");
        if (c02elLJFF2.LJIIJ() != null) {
            C02EL c02elLJFF3 = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF3, "DataProvider.getInstance()");
            c02elLJFF3.LJIIJ().LJI(strLIZJ);
        }
    }

    public static String LIZLLL() {
        String strLIZ;
        C02EL c02elLJFF = C02EL.LJFF();
        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
        C02EK c02ekLJIIJ = c02elLJFF.LJIIJ();
        if (c02ekLJIIJ == null || (strLIZ = c02ekLJIIJ.LIZ()) == null) {
            strLIZ = "";
        }
        if (TextUtils.isEmpty(strLIZ) || Intrinsics.areEqual("0", strLIZ)) {
            return "";
        }
        return strLIZ;
    }

    static {
        Set<String> setEmptySet;
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        LIZ = concurrentHashMap;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("precise_exposure_repo", 1);
        if (C02F1.LIZ()) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.buildNewMap(concurrentHashMap);
        }
        LIZIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync;
        LIZJ = new ArrayList();
        LIZLLL = new LinkedHashMap();
        LJ = new LinkedHashMap();
        LJFF = new LinkedHashSet();
        LJI = C02F1.LIZLLL();
        if (C02F1.LJFF()) {
            String[] stringArray = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync.getStringArray("__useless_vids", new String[0]);
            Intrinsics.checkExpressionValueIsNotNull(stringArray, "preciseExposureRepo.getS…_USELESS_VIDS, arrayOf())");
            setEmptySet = ArraysKt___ArraysKt.toSet(stringArray);
        } else {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        LJII = setEmptySet;
    }

    public static String LIZJ() {
        Keva keva = LIZIZ;
        String[] stringArray = keva.getStringArray("__client_exp_vids", new String[0]);
        Intrinsics.checkExpressionValueIsNotNull(stringArray, "preciseExposureRepo.getS…_VIDS, arrayOf<String>())");
        String[] exposureVids = keva.getStringArray("__exposed_vids", new String[0]);
        ArrayList arrayList = new ArrayList();
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, stringArray);
        Intrinsics.checkExpressionValueIsNotNull(exposureVids, "exposureVids");
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, exposureVids);
        C02EL c02elLJFF = C02EL.LJFF();
        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
        if (c02elLJFF.LJIIJ() != null) {
            String strLIZLLL = LIZLLL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{__exposed_vids_for_current_user}_{");
            sb.append(strLIZLLL);
            sb.append('}');
            String[] exposureVidsForCurrentUser = keva.getStringArray(StringBuilderCache.release(sb), new String[0]);
            Intrinsics.checkExpressionValueIsNotNull(exposureVidsForCurrentUser, "exposureVidsForCurrentUser");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, exposureVidsForCurrentUser);
        }
        String[] unregisteredExposureVids = keva.getStringArray("__unregistered_exposed_vids", new String[0]);
        Intrinsics.checkExpressionValueIsNotNull(unregisteredExposureVids, "unregisteredExposureVids");
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, unregisteredExposureVids);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!C02F1.LJFF() || !LJII.contains(next)) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public static void LJFF(String str) {
        boolean z;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            Keva keva = LIZIZ;
            Object[] array = listSplit$default.toArray(new String[0]);
            if (array != null) {
                keva.storeStringArray("__client_exp_vids", (String[]) array);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        LIZIZ.storeStringArray("__client_exp_vids", new String[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Pair pair) {
        String str;
        C02EL c02elLJFF = C02EL.LJFF();
        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
        if (!c02elLJFF.LJIIJ().LIZIZ()) {
            return;
        }
        if (pair != null) {
            Object first = pair.getFirst();
            Set<String> set = LJFF;
            if (set.contains(first)) {
                return;
            } else {
                set.add(first);
            }
        }
        String strLIZJ = LIZJ();
        C02EL c02elLJFF2 = C02EL.LJFF();
        Intrinsics.checkExpressionValueIsNotNull(c02elLJFF2, "DataProvider.getInstance()");
        if (c02elLJFF2.LJIIJ() != null) {
            C02EL c02elLJFF3 = C02EL.LJFF();
            Intrinsics.checkExpressionValueIsNotNull(c02elLJFF3, "DataProvider.getInstance()");
            C02EK c02ekLJIIJ = c02elLJFF3.LJIIJ();
            if (pair != null) {
                pair.getFirst();
                str = (String) pair.getSecond();
            } else {
                str = null;
            }
            c02ekLJIIJ.LJFF(str, strLIZJ);
        }
    }

    public static void LJIIIZ(String str) {
        boolean zContains;
        if (C02F1.LIZ()) {
            zContains = LIZ.containsKey(str);
        } else {
            zContains = LIZIZ.contains(str);
        }
        String str2 = "";
        if (zContains) {
            String strLIZLLL = LIZLLL();
            if (((ArrayList) LIZJ).contains(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("{__exposed_vids_for_current_user}_{");
                sb.append(strLIZLLL);
                sb.append('}');
                String strRelease = StringBuilderCache.release(sb);
                String string = LIZIZ.getString(str, "");
                Intrinsics.checkExpressionValueIsNotNull(string, "preciseExposureRepo.getString(key, \"\")");
                LJIIIIZZ(strRelease, str, string);
                return;
            }
            String string2 = LIZIZ.getString(str, "");
            Intrinsics.checkExpressionValueIsNotNull(string2, "preciseExposureRepo.getString(key, \"\")");
            LJIIIIZZ("__exposed_vids", str, string2);
            return;
        }
        Map<String, String> map = LJ;
        if (!map.containsKey(str)) {
            return;
        }
        String str3 = (String) ((LinkedHashMap) map).get(str);
        if (str3 != null) {
            str2 = str3;
        }
        LJIIIIZZ("__unregistered_exposed_vids", str, str2);
    }

    public static void LJII(JsonObject jsonObject, String str) {
        JsonPrimitive asJsonPrimitive;
        String asString;
        try {
            JsonObject asJsonObject = jsonObject.getAsJsonObject(str);
            if (asJsonObject != null && (asJsonPrimitive = asJsonObject.getAsJsonPrimitive("vid")) != null && (asString = asJsonPrimitive.getAsString()) != null) {
                LIZIZ.storeString(str, asString);
                LIZLLL.put(asString, str);
                if (C02F1.LIZ()) {
                    LIZ.put(str, asString);
                    return;
                }
                return;
            }
            Keva keva = LIZIZ;
            if (keva.contains(str)) {
                keva.erase(str);
                if (C02F1.LIZ()) {
                    LIZ.remove(str);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveKeyVid", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionMonitor.ensureNotReachHere("PreciseExposureManager saveKeyVid failed, " + th + " , key: " + str);
        }
    }

    public static void LJIIIIZZ(String str, String str2, String str3) {
        Keva keva = LIZIZ;
        String[] exposedVids = keva.getStringArray(str, new String[0]);
        if (str3.length() > 0) {
            Intrinsics.checkExpressionValueIsNotNull(exposedVids, "exposedVids");
            if (!ArraysKt___ArraysKt.contains(exposedVids, str3)) {
                List mutableList = ArraysKt___ArraysKt.toMutableList(exposedVids);
                mutableList.add(str3);
                Object[] array = mutableList.toArray(new String[0]);
                if (array != null) {
                    keva.storeStringArray(str, (String[]) array);
                    LIZ();
                    LIZIZ(TuplesKt.to(str2, str3));
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
    }

    public static boolean LJ(Map map, String str, boolean z, boolean z2) {
        if (!C02F1.LIZ()) {
            return false;
        }
        if (!z) {
            if (LJI >= 0 && z2 && ConfigCacheManager.LIZIZ(str) == C02EL.LIZ) {
                return false;
            }
            return true;
        }
        if (((ConcurrentHashMap) ConfigCacheManager.LIZJ).containsKey(str)) {
            return false;
        }
        if (!C02F1.LIZIZ() || map == null) {
            return true;
        }
        Set setEmptySet = (Set) map.get(str);
        if (setEmptySet == null) {
            setEmptySet = SetsKt__SetsKt.emptySet();
        }
        if ((setEmptySet instanceof Collection) && setEmptySet.isEmpty()) {
            return true;
        }
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            if (((ConcurrentHashMap) ConfigCacheManager.LIZJ).containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static void LJI(JsonObject jsonObject, String str, boolean z, Map map) {
        JsonElement jsonElement;
        try {
            LJII(jsonObject, str);
            JsonObject asJsonObject = jsonObject.getAsJsonObject(str);
            if (asJsonObject != null) {
                jsonElement = asJsonObject.get("val");
            } else {
                jsonElement = null;
            }
            boolean zLJ = LJ(map, str, z, true);
            if (jsonElement != null) {
                C02EL c02elLJFF = C02EL.LJFF();
                Intrinsics.checkExpressionValueIsNotNull(c02elLJFF, "DataProvider.getInstance()");
                String string = (String) c02elLJFF.LJIIIZ().LIZ(str, jsonElement, String.class);
                if (string == null) {
                    string = jsonElement.toString();
                }
                C02F2.INSTANCE.storeStringValue(str, string);
                if (zLJ) {
                    ConfigCacheManager.LIZLLL(string, str);
                    return;
                }
                return;
            }
            if (jsonObject.has(str)) {
                C02F2.INSTANCE.storeStringValue(str, null);
                if (zLJ) {
                    ConfigCacheManager.LIZLLL(null, str);
                    return;
                }
                return;
            }
            C02F2.INSTANCE.erase(str);
            if (zLJ) {
                ConfigCacheManager.LIZJ(str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.abm.datacenter.precise.PreciseExposureManager", "saveCustomTypeValue", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PreciseExposureManager ");
            sb.append(th);
            sb.append("  , key: ");
            sb.append(str);
            ExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }
}
