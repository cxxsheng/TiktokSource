package X;

import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603520Nf1 {
    public static final /* synthetic */ int LIZ = 0;

    public static final JsonObject LIZIZ() {
        Object value;
        Object value2;
        Object jsonObject = new JsonObject();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_tabkit_deeplink_inject_data", jsonObject, true)) == null) {
                value2 = jsonObject;
            }
            jsonObject = OptSettingManager.getHostSettings("ec_tabkit_deeplink_inject_data", value2, jsonObject);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_tabkit_deeplink_inject_data", jsonObject, true)) != null) {
                jsonObject = value;
            }
        }
        return (JsonObject) jsonObject;
    }

    public static final int LIZJ() {
        Object value;
        Object value2;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_enable_deeplink_prefetch_cf", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_enable_deeplink_prefetch_cf", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_enable_deeplink_prefetch_cf", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        return ((Number) hostSettings).intValue();
    }

    public static final JsonObject LIZLLL() {
        Object value;
        Object value2;
        Object jsonObject = new JsonObject();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("tabkit_deeplink_prefetch_config", jsonObject, true)) == null) {
                value2 = jsonObject;
            }
            jsonObject = OptSettingManager.getHostSettings("tabkit_deeplink_prefetch_config", value2, jsonObject);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("tabkit_deeplink_prefetch_config", jsonObject, true)) != null) {
                jsonObject = value;
            }
        }
        return (JsonObject) jsonObject;
    }

    @JvmStatic
    public static final boolean LIZ(String bizTag) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        try {
            JsonElement jsonElement = LIZIZ().get(bizTag);
            if (jsonElement == null) {
                return false;
            }
            if (jsonElement.getAsInt() <= 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ab.tab43", "enadee1injd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
