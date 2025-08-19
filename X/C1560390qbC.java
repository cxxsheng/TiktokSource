package X;

import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.IGeckoLowStorageConfig;
import com.bytedance.geckox.model.Resources;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.bytedance.iesgurd.settings.GlobalSettingsManager;
import com.bytedance.iesgurd.settings.SettingsExtra;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560390qbC {
    public static boolean LIZLLL;
    public static List<String> LJII;
    public static final C1560390qbC LJIIIIZZ = new C1560390qbC();
    public static final Map<String, Map<String, List<String>>> LIZ = new ConcurrentHashMap();
    public static final Map<String, Resources> LIZIZ = new ConcurrentHashMap();
    public static final Map<String, Resources> LIZJ = new ConcurrentHashMap();
    public static boolean LJ = true;
    public static int LJFF = -1;
    public static int LJI = -1;

    public final synchronized List<String> LIZJ() {
        List<String> list = LJII;
        if (list != null) {
            return list;
        }
        GlobalConfigSettings globalConfigSettings = GlobalSettingsManager.LIZ;
        SettingsExtra settingsExtra = GlobalSettingsManager.LJIIJ;
        if (settingsExtra != null) {
            LJII = settingsExtra.getNoLocalAk();
        }
        return LJII;
    }

    public final synchronized Pair<Integer, Integer> LIZLLL() {
        IGeckoLowStorageConfig iGeckoLowStorageConfig;
        Set<Map.Entry<String, Resources>> setEntrySet;
        String[] strArr;
        String[] strArr2;
        List<String> channels;
        List<String> groups;
        Set<Map.Entry<String, Resources>> setEntrySet2;
        String[] strArr3;
        String[] strArr4;
        List<String> channels2;
        List<String> groups2;
        if (LIZLLL) {
            return new Pair<>(Integer.valueOf(LJFF), Integer.valueOf(LJI));
        }
        if (LJ && (iGeckoLowStorageConfig = (IGeckoLowStorageConfig) ServiceManager.get().getServiceForReal(IGeckoLowStorageConfig.class)) != null) {
            LJFF = iGeckoLowStorageConfig.getLowStorageAvailable();
            LJI = iGeckoLowStorageConfig.getSensitiveStorageAvailable();
            if (LJFF != -1) {
                LIZLLL = true;
                Map<String, Resources> lowStorageWhiteList = iGeckoLowStorageConfig.getLowStorageWhiteList();
                if (lowStorageWhiteList != null && (setEntrySet2 = lowStorageWhiteList.entrySet()) != null) {
                    Iterator<T> it = setEntrySet2.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str = (String) entry.getKey();
                        Resources resources = (Resources) entry.getValue();
                        if (resources != null && (groups2 = resources.getGroups()) != null) {
                            Object[] array = groups2.toArray(new String[0]);
                            if (array != null) {
                                strArr3 = (String[]) array;
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        } else {
                            strArr3 = null;
                        }
                        Resources resources2 = (Resources) entry.getValue();
                        if (resources2 != null && (channels2 = resources2.getChannels()) != null) {
                            Object[] array2 = channels2.toArray(new String[0]);
                            if (array2 != null) {
                                strArr4 = (String[]) array2;
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        } else {
                            strArr4 = null;
                        }
                        LIZ(str, strArr3, strArr4);
                    }
                }
            }
            if (LJI != -1) {
                LIZLLL = true;
                Map<String, Resources> sensitiveStorageBlockList = iGeckoLowStorageConfig.getSensitiveStorageBlockList();
                if (sensitiveStorageBlockList != null && (setEntrySet = sensitiveStorageBlockList.entrySet()) != null) {
                    Iterator<T> it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        String str2 = (String) entry2.getKey();
                        Resources resources3 = (Resources) entry2.getValue();
                        if (resources3 != null && (groups = resources3.getGroups()) != null) {
                            Object[] array3 = groups.toArray(new String[0]);
                            if (array3 != null) {
                                strArr = (String[]) array3;
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        } else {
                            strArr = null;
                        }
                        Resources resources4 = (Resources) entry2.getValue();
                        if (resources4 != null && (channels = resources4.getChannels()) != null) {
                            Object[] array4 = channels.toArray(new String[0]);
                            if (array4 != null) {
                                strArr2 = (String[]) array4;
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        } else {
                            strArr2 = null;
                        }
                        LIZIZ(str2, strArr, strArr2);
                    }
                }
            }
            return new Pair<>(Integer.valueOf(LJFF), Integer.valueOf(LJI));
        }
        LJ = false;
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        Integer numValueOf = Integer.valueOf(appSettingsManagerInst.getAvailableStorage());
        AppSettingsManager appSettingsManagerInst2 = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst2, "AppSettingsManager.inst()");
        return new Pair<>(numValueOf, Integer.valueOf(appSettingsManagerInst2.getSensitiveStorageAvailable()));
    }

    public static void LIZ(String str, String[] strArr, String[] strArr2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Resources resources = (Resources) concurrentHashMap.get(str);
        if (resources == null) {
            resources = new Resources();
            concurrentHashMap.put(str, resources);
        }
        if (strArr != null) {
            resources.setGroups(ArraysKt___ArraysJvmKt.asList(strArr));
        }
        if (strArr2 != null) {
            resources.setChannels(ArraysKt___ArraysJvmKt.asList(strArr2));
        }
    }

    public static void LIZIZ(String str, String[] strArr, String[] strArr2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        Resources resources = (Resources) concurrentHashMap.get(str);
        if (resources == null) {
            resources = new Resources();
            concurrentHashMap.put(str, resources);
        }
        if (strArr != null) {
            resources.setGroups(ArraysKt___ArraysJvmKt.asList(strArr));
        }
        if (strArr2 != null) {
            resources.setChannels(ArraysKt___ArraysJvmKt.asList(strArr2));
        }
    }
}
