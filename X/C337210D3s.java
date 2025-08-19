package X;

import Y.ACallableS27S0400000_7;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.impl.entranceinfo.config.EntranceInfoWriteAction;
import com.bytedance.android.ec.core.data.ParamsForceRule;
import com.bytedance.android.ec.core.data.ParamsWriteConfig;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0D3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337210D3s {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(int i, EntranceInfoScene scene, String key) {
        Map<String, ParamsWriteConfig> map;
        ParamsWriteConfig paramsWriteConfig;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Map<String, ParamsWriteConfig>> ruleList = C0D2A.LIZJ().getRuleList();
        boolean z = false;
        if (ruleList != null && (map = ruleList.get(scene.flag())) != null && (paramsWriteConfig = map.get(key)) != null) {
            Integer action = paramsWriteConfig.getAction();
            if (action == null || action.intValue() != i) {
                Integer action2 = paramsWriteConfig.getAction();
                int value = EntranceInfoWriteAction.CHANGE.getValue();
                if (action2 == null || action2.intValue() != value) {
                    return false;
                }
            }
            return true;
        }
        Set<String> checkKeysList = C0D2A.LIZJ().getCheckKeysList();
        if (checkKeysList != null && checkKeysList.contains(key)) {
            z = true;
        }
        return !z;
    }

    public static void LIZ(JSONObject jSONObject, EntranceInfoScene entranceInfoScene, Set set, Set set2) throws JSONException {
        Map<String, ParamsWriteConfig> map;
        HashMap<String, Map<String, ParamsWriteConfig>> ruleList = C0D2A.LIZJ().getRuleList();
        if (ruleList != null && (map = ruleList.get(entranceInfoScene.flag())) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ParamsWriteConfig> entry : map.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().getOptional(), Boolean.FALSE)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Integer action = ((ParamsWriteConfig) entry2.getValue()).getAction();
                int value = EntranceInfoWriteAction.PUT.getValue();
                if (action != null && action.intValue() == value && !set.contains(entry2.getKey())) {
                    LJ(entranceInfoScene, jSONObject, "lost_required_action_put", (String) entry2.getKey(), null);
                } else {
                    Integer action2 = ((ParamsWriteConfig) entry2.getValue()).getAction();
                    int value2 = EntranceInfoWriteAction.REMOVE.getValue();
                    if (action2 != null && action2.intValue() == value2 && !set2.contains(entry2.getKey())) {
                        LJ(entranceInfoScene, jSONObject, "lost_required_action_remove", (String) entry2.getKey(), null);
                    }
                }
            }
        }
    }

    public static String LIZJ(JSONObject entranceInfo, EntranceInfoScene scene, Set putSet, Set removeSet) {
        List<String> forceString;
        List<String> removeIfEmpty;
        boolean z;
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(putSet, "putSet");
        Intrinsics.checkNotNullParameter(removeSet, "removeSet");
        try {
            if (C0D2A.LIZ()) {
                ParamsForceRule forceRuleList = C0D2A.LIZJ().getForceRuleList();
                if (forceRuleList != null && (removeIfEmpty = forceRuleList.getRemoveIfEmpty()) != null) {
                    for (String str : removeIfEmpty) {
                        if (entranceInfo.has(str)) {
                            String strOptString = entranceInfo.optString(str);
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            if (strOptString.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                entranceInfo.remove(str);
                                LJ(scene, entranceInfo, "force_remove_if_empty", str, null);
                            }
                        }
                    }
                }
                ParamsForceRule forceRuleList2 = C0D2A.LIZJ().getForceRuleList();
                if (forceRuleList2 != null && (forceString = forceRuleList2.getForceString()) != null) {
                    for (String str2 : forceString) {
                        if (entranceInfo.has(str2) && !(entranceInfo.get(str2) instanceof String)) {
                            LJ(scene, entranceInfo, "force_string", str2, null);
                        }
                    }
                }
                Single.fromCallable(new ACallableS27S0400000_7(entranceInfo, scene, putSet, removeSet, 0)).subscribeOn(Schedulers.io()).subscribe();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(entranceInfo);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(entranceInfo);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.ent7.che1.ent31", "pasch", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public static JSONObject LIZLLL(JSONObject entranceInfo, EntranceInfoScene scene, Set putSet, Set removeSet) {
        List<String> forceString;
        List<String> removeIfEmpty;
        boolean z;
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(putSet, "putSet");
        Intrinsics.checkNotNullParameter(removeSet, "removeSet");
        try {
            if (C0D2A.LIZ()) {
                ParamsForceRule forceRuleList = C0D2A.LIZJ().getForceRuleList();
                if (forceRuleList != null && (removeIfEmpty = forceRuleList.getRemoveIfEmpty()) != null) {
                    for (String str : removeIfEmpty) {
                        if (entranceInfo.has(str)) {
                            String strOptString = entranceInfo.optString(str);
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            if (strOptString.length() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                entranceInfo.remove(str);
                                LJ(scene, entranceInfo, "force_remove_if_empty", str, null);
                            }
                        }
                    }
                }
                ParamsForceRule forceRuleList2 = C0D2A.LIZJ().getForceRuleList();
                if (forceRuleList2 != null && (forceString = forceRuleList2.getForceString()) != null) {
                    for (String str2 : forceString) {
                        if (entranceInfo.has(str2) && !(entranceInfo.get(str2) instanceof String)) {
                            LJ(scene, entranceInfo, "force_string", str2, null);
                        }
                    }
                }
                Single.fromCallable(new ACallableS27S0400000_7(entranceInfo, scene, putSet, removeSet, 1)).subscribeOn(Schedulers.io()).subscribe();
            }
            return entranceInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.ent7.che1.ent31", "paschandret1jsonob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return new JSONObject();
        }
    }

    public static void LJ(EntranceInfoScene entranceInfoScene, JSONObject entranceInfo, String errorType, String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(key, "key");
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Scene.SCENE_SERVICE, entranceInfoScene.flag());
            jSONObject.put(PushMessageHelper.ERROR_TYPE, errorType);
            jSONObject.put("key", key);
            jSONObject.put("value", obj);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("entrance_info", entranceInfo);
            iECMonitorService.monitorEvent("ec_entrance_info_check_result", jSONObject, null, jSONObject2);
        }
    }
}
