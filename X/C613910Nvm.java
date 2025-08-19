package X;

import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613910Nvm {
    public static final Map<String, C613950Nvq> LIZ = new LinkedHashMap();
    public static C0CXP LIZIZ;

    public static C0CXP LIZ() {
        Object objCreateFailure;
        C0CXP c0cxp = LIZIZ;
        if (c0cxp != null) {
            return c0cxp;
        }
        try {
            objCreateFailure = (C0CXP) GsonUtil.fromJson(ECSettingKeys.getLYNX_POPUP_NATIVE_PREFETCH_CONFIG(), C0CXP.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.op.ab.sho58", "lypopnatpre3whili", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C0CXP c0cxp2 = (C0CXP) objCreateFailure;
        if (c0cxp2 == null) {
            c0cxp2 = new C0CXP(null);
        }
        LIZIZ = c0cxp2;
        return c0cxp2;
    }

    public static Map LIZIZ() {
        JsonObject jsonObjectNativePrefetchSetting;
        LinkedHashMap linkedHashMap;
        String asString;
        String asString2;
        String asString3;
        String asString4;
        String asString5;
        boolean asBoolean;
        boolean asBoolean2;
        String asString6;
        boolean asBoolean3;
        String asString7;
        JsonObject asJsonObject;
        Map<String, C613950Nvq> map = LIZ;
        if (!map.isEmpty()) {
            return map;
        }
        IECABHostService iECHostABService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostABService();
        if (iECHostABService != null) {
            jsonObjectNativePrefetchSetting = iECHostABService.nativePrefetchSetting();
        } else {
            jsonObjectNativePrefetchSetting = null;
        }
        if (jsonObjectNativePrefetchSetting != null) {
            try {
                Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObjectNativePrefetchSetting.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    String str = (String) ((Map.Entry) it.next()).getKey();
                    JsonObject asJsonObject2 = jsonObjectNativePrefetchSetting.getAsJsonObject(str);
                    if (asJsonObject2 != null) {
                        JsonElement jsonElement = asJsonObject2.get("config_tags");
                        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                            linkedHashMap = new LinkedHashMap();
                            Set<String> setKeySet = asJsonObject.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                            for (String str2 : setKeySet) {
                                JsonElement jsonElement2 = asJsonObject.get(str2);
                                if (jsonElement2 != null) {
                                    linkedHashMap.put(str2, GsonProtectorUtils.fromJson(GsonUtil.LIZ(), jsonElement2, C613990Nvu.class));
                                }
                            }
                        } else {
                            linkedHashMap = null;
                        }
                        Map<String, C613950Nvq> map2 = LIZ;
                        JsonElement jsonElement3 = asJsonObject2.get("channel");
                        if (jsonElement3 != null) {
                            asString = jsonElement3.getAsString();
                        } else {
                            asString = null;
                        }
                        JsonElement jsonElement4 = asJsonObject2.get("bundle");
                        if (jsonElement4 != null) {
                            asString2 = jsonElement4.getAsString();
                        } else {
                            asString2 = null;
                        }
                        JsonElement jsonElement5 = asJsonObject2.get("prefetch_ab");
                        if (jsonElement5 != null) {
                            asString3 = jsonElement5.getAsString();
                        } else {
                            asString3 = null;
                        }
                        JsonElement jsonElement6 = asJsonObject2.get("ab_key");
                        if (jsonElement6 != null) {
                            asString4 = jsonElement6.getAsString();
                        } else {
                            asString4 = null;
                        }
                        JsonElement jsonElement7 = asJsonObject2.get("handle_thread_key");
                        if (jsonElement7 != null) {
                            asString5 = jsonElement7.getAsString();
                        } else {
                            asString5 = null;
                        }
                        JsonElement jsonElement8 = asJsonObject2.get("handle_on_io_thread");
                        if (jsonElement8 != null) {
                            asBoolean = jsonElement8.getAsBoolean();
                        } else {
                            asBoolean = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(asBoolean);
                        JsonElement jsonElement9 = asJsonObject2.get("use_forest");
                        if (jsonElement9 != null) {
                            asBoolean2 = jsonElement9.getAsBoolean();
                        } else {
                            asBoolean2 = true;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(asBoolean2);
                        JsonElement jsonElement10 = asJsonObject2.get("use_config_tag");
                        if (jsonElement10 != null) {
                            asString6 = jsonElement10.getAsString();
                        } else {
                            asString6 = null;
                        }
                        JsonElement jsonElement11 = asJsonObject2.get("allow_popup");
                        if (jsonElement11 != null) {
                            asBoolean3 = jsonElement11.getAsBoolean();
                        } else {
                            asBoolean3 = false;
                        }
                        JsonElement jsonElement12 = asJsonObject2.get("setting");
                        if (jsonElement12 != null) {
                            asString7 = jsonElement12.getAsString();
                        } else {
                            asString7 = null;
                        }
                        map2.put(str, new C613950Nvq(str, asString, asString2, asString3, asString4, asString5, boolValueOf, boolValueOf2, asString6, linkedHashMap, asBoolean3, asString7));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.op.ab.sho58", "natpre3str3", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return LIZ;
            }
        }
        return LIZ;
    }
}
