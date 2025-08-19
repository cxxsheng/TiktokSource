package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Nep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603400Nep {
    public static final /* synthetic */ int LIZ = 0;

    public static final C603630NfC LIZLLL() {
        Object value;
        Object value2;
        Object c603630NfC = new C603630NfC(null, null, null, null, null, null);
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_tabkit_tab_config_ab", c603630NfC, true)) == null) {
                value2 = c603630NfC;
            }
            c603630NfC = OptSettingManager.getHostSettings("ec_tabkit_tab_config_ab", value2, c603630NfC);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_tabkit_tab_config_ab", c603630NfC, true)) != null) {
                c603630NfC = value;
            }
        }
        return (C603630NfC) c603630NfC;
    }

    public static final C603630NfC LJFF() {
        Object c603630NfC = new C603630NfC(null, null, null, null, null, null);
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_tabkit_tab_config", C603630NfC.class, c603630NfC, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                c603630NfC = OptSettingManager.getShopSetting("ec_tabkit_tab_config", obj, c603630NfC);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_tabkit_tab_config", C603630NfC.class, c603630NfC, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                c603630NfC = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ab.TabKitTabSettings", "getSDK_SETTING", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C603630NfC) c603630NfC;
    }

    public static boolean LIZ(String str) {
        String strLIZ;
        if (str != null && (strLIZ = C603600Nf9.LIZ(str)) != null && (!StringsKt__StringsKt.isBlank(strLIZ)) && LIZJ(LIZLLL().LIZLLL(), LJFF().LIZLLL(), strLIZ) > 0) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(String str) {
        String strLIZ;
        if (str != null && (strLIZ = C603600Nf9.LIZ(str)) != null && (!StringsKt__StringsKt.isBlank(strLIZ))) {
            return LIZJ(LIZLLL().LJFF(), LJFF().LJFF(), strLIZ);
        }
        return 0;
    }

    public static String LJ(String str) {
        String strLIZ;
        if (str == null || (strLIZ = C603600Nf9.LIZ(str)) == null || !(!StringsKt__StringsKt.isBlank(strLIZ))) {
            return null;
        }
        if (Integer.valueOf(LIZJ(LIZLLL().LJ(), LJFF().LJ(), strLIZ)).intValue() <= 0) {
            return null;
        }
        return Double.valueOf(r1.intValue() / 100.0d).toString();
    }

    public static int LIZJ(C603660NfF c603660NfF, C603660NfF c603660NfF2, String str) {
        boolean z;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Set<Map.Entry<String, JsonElement>> setEntrySet2;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        if (StringsKt__StringsKt.isBlank(str)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (c603660NfF != null && (numLIZIZ2 = c603660NfF.LIZIZ()) != null) {
                return numLIZIZ2.intValue();
            }
            if (c603660NfF2 == null || (numLIZIZ = c603660NfF2.LIZIZ()) == null) {
                return 0;
            }
            return numLIZIZ.intValue();
        }
        if (c603660NfF != null) {
            JsonObject jsonObjectLIZ = c603660NfF.LIZ();
            if (jsonObjectLIZ != null && (setEntrySet2 = jsonObjectLIZ.entrySet()) != null) {
                Iterator<T> it = setEntrySet2.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) key, false, 2, (Object) null)) {
                        return ((JsonElement) entry.getValue()).getAsInt();
                    }
                }
            }
            Integer numLIZIZ3 = c603660NfF.LIZIZ();
            if (numLIZIZ3 != null) {
                return numLIZIZ3.intValue();
            }
        }
        if (c603660NfF2 != null) {
            JsonObject jsonObjectLIZ2 = c603660NfF2.LIZ();
            if (jsonObjectLIZ2 != null && (setEntrySet = jsonObjectLIZ2.entrySet()) != null) {
                Iterator<T> it2 = setEntrySet.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    Object key2 = entry2.getKey();
                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) key2, false, 2, (Object) null)) {
                        return ((JsonElement) entry2.getValue()).getAsInt();
                    }
                }
            }
            Integer numLIZIZ4 = c603660NfF2.LIZIZ();
            if (numLIZIZ4 != null) {
                return numLIZIZ4.intValue();
            }
        }
        return 0;
    }
}
