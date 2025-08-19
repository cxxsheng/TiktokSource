package X;

import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog;
import com.bytedance.android.push.permission.boot.model.FrequencyControlResult;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootEventServiceImpl;
import com.bytedance.android.push.permission.boot.service.impl.PermissionBootStorageServiceImpl;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.android.service.manager.permission.boot.PushPermissionBootShowResult;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.IPushCommonSupport;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.support.service.IPushCommonParamService;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451010Hfc {
    public static final C451010Hfc LIZ = new C451010Hfc();

    static {
        System.currentTimeMillis();
    }

    public final C451040Hff LIZ(PermissionBootRequestParam permissionBootRequestParam, C451060Hfh c451060Hfh) throws JSONException {
        long jLongValue;
        Object obj;
        JSONObject jSONObject;
        IPushCommonSupport pushCommonSupport = PushCommonSupport.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(pushCommonSupport, "PushCommonSupport.getInstance()");
        IPushConfigurationService pushConfigurationService = pushCommonSupport.getPushConfigurationService();
        Intrinsics.checkExpressionValueIsNotNull(pushConfigurationService, "PushCommonSupport.getIns….pushConfigurationService");
        Application context = pushConfigurationService.getPushCommonConfiguration().mApplication;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        PushPermissionBootShowResult pushPermissionBootShowResult = new PushPermissionBootShowResult();
        if (ToolUtils.LIZLLL(context) == 1) {
            C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", "[preCheck]cur sys notification are enabled,needn't permission boot");
            PermissionBootEventServiceImpl.LIZ.onAuthRequestEvent(null, FrequencyControlResult.SYS_PERMISSION_HAS_OPENED, c451060Hfh);
            pushPermissionBootShowResult.resultCode = 2;
            pushPermissionBootShowResult.resultMsg = "cur sys notification are enabled,needn't permission boot";
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C451110Hfm c451110HfmLIZIZ = PermissionBootStorageServiceImpl.LJ.LIZIZ();
            String scenes = permissionBootRequestParam.getScenes();
            Intrinsics.checkExpressionValueIsNotNull(scenes, "hostParams.scenes");
            long j = 1000;
            Long l = PermissionBootStorageServiceImpl.LIZJ().LIZIZ().get(scenes);
            long jLongValue2 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Long.signum(jLongValue);
            long j2 = jCurrentTimeMillis - (jLongValue * j);
            if (j2 < c451110HfmLIZIZ.LJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[preCheck]return false because scene frequency control,curInterval:");
                sb.append(j2);
                sb.append(" settingsInterval:");
                sb.append(c451110HfmLIZIZ.LJ());
                C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", StringBuilderCache.release(sb));
                PermissionBootEventServiceImpl.LIZ.onAuthRequestEvent(null, FrequencyControlResult.FREQUENCY_CONTROL, c451060Hfh);
                pushPermissionBootShowResult.resultCode = 3;
                pushPermissionBootShowResult.resultMsg = "frequency control for scene";
            } else {
                IPushCommonSupport pushCommonSupport2 = PushCommonSupport.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(pushCommonSupport2, "PushCommonSupport.getInstance()");
                IPushConfigurationService pushConfigurationService2 = pushCommonSupport2.getPushConfigurationService();
                Intrinsics.checkExpressionValueIsNotNull(pushConfigurationService2, "PushCommonSupport.getIns….pushConfigurationService");
                Long l2 = PermissionBootStorageServiceImpl.LIZJ().LIZIZ().get(String.valueOf(pushConfigurationService2.getPushCommonConfiguration().mAid));
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                }
                Long.signum(j);
                long j3 = jCurrentTimeMillis - (j * jLongValue2);
                if (j3 < c451110HfmLIZIZ.LIZ()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[preCheck]return false because app frequency control,curInterval:");
                    sb2.append(j3);
                    sb2.append(" settingsInterval:");
                    sb2.append(c451110HfmLIZIZ.LIZ());
                    C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", StringBuilderCache.release(sb2));
                    PermissionBootEventServiceImpl.LIZ.onAuthRequestEvent(null, FrequencyControlResult.FREQUENCY_CONTROL, c451060Hfh);
                    pushPermissionBootShowResult.resultCode = 3;
                    pushPermissionBootShowResult.resultMsg = "frequency control for app";
                } else {
                    C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", "[preCheck]return true");
                    pushPermissionBootShowResult.resultCode = 0;
                }
            }
        }
        if (pushPermissionBootShowResult.resultCode != 0) {
            C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", "[requestStrategy]not request because preCheck return false");
            return new C451040Hff(-1, "failed", 0, null, pushPermissionBootShowResult);
        }
        C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", "[requestStrategy]start request");
        IPushCommonSupport pushCommonSupport3 = PushCommonSupport.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(pushCommonSupport3, "PushCommonSupport.getInstance()");
        IPushCommonParamService pushCommonParamService = pushCommonSupport3.getPushCommonParamService();
        Intrinsics.checkExpressionValueIsNotNull(pushCommonParamService, "PushCommonSupport.getIns…().pushCommonParamService");
        Map<String, String> httpCommonParams = pushCommonParamService.getHttpCommonParams();
        Intrinsics.checkExpressionValueIsNotNull(httpCommonParams, "PushCommonSupport.getIns…mService.httpCommonParams");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair("scenes", permissionBootRequestParam.getScenes()));
        String sceneCategory = permissionBootRequestParam.getSceneCategory();
        if (sceneCategory != null) {
            arrayList.add(new Pair("scene_category", sceneCategory));
        }
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        String str = "open";
        if (pushExternalService.isAppNotifyOpen()) {
            obj = "open";
        } else {
            obj = "close";
        }
        arrayList.add(new Pair("app_notify_status", obj));
        int iLIZLLL = ToolUtils.LIZLLL(context);
        if (iLIZLLL == 0) {
            str = "close";
        } else if (iLIZLLL != 1) {
            str = "unknown";
        }
        arrayList.add(new Pair("system_notify_status", str));
        arrayList.add(new Pair("session_subsist_second", String.valueOf(c451060Hfh.LJ)));
        PermissionBootStorageServiceImpl.LJ.getClass();
        String strLIZIZ = C0HW1.LIZIZ(PermissionBootStorageServiceImpl.LIZJ());
        if (strLIZIZ == null) {
            Intrinsics.throwNpe();
        }
        JSONObject jSONObject2 = new JSONObject(strLIZIZ);
        C451020Hfd.LIZIZ.getClass();
        JSONArray jSONArray = new JSONArray();
        for (BasePermissionBootDialog basePermissionBootDialog : C451020Hfd.LIZ) {
            if (basePermissionBootDialog.isSupport()) {
                jSONArray.put(basePermissionBootDialog.getDialogType().getTypeName());
            }
        }
        jSONObject2.put("show_type_candidates", jSONArray);
        arrayList.add(new Pair("strategy_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
        arrayList.add(new Pair("client_request_timestamp", String.valueOf(System.currentTimeMillis() / 1000)));
        arrayList.add(new Pair("support_strategy_version", ProfileManager.VERSION));
        try {
            String strPost = PushNetworkClient.getDefault().post(ToolUtils.LIZJ(C441060HBd.LIZ("/cloudpush/pull_alter/sdk_strategy"), httpCommonParams), arrayList, ToolUtils.LIZ(null), new NetworkClient.ReqContext());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[requestStrategy]response is ");
            sb3.append(strPost);
            C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", StringBuilderCache.release(sb3));
            JSONObject jSONObject3 = new JSONObject(strPost);
            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("data");
            String strOptString = jSONObjectOptJSONObject.optString("form_data");
            float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("model_score", -1.0d);
            float fOptDouble2 = (float) jSONObjectOptJSONObject.optDouble("threshold", 0.0d);
            String strOptString2 = jSONObjectOptJSONObject.optString("show_type");
            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "dataObj.optString(\"show_type\")");
            int iOptInt = jSONObjectOptJSONObject.optInt("frequency_control");
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject = null;
            } else {
                jSONObject = new JSONObject(strOptString);
            }
            C451000Hfb c451000Hfb = new C451000Hfb(fOptDouble, fOptDouble2, strOptString2, iOptInt, jSONObject);
            int iOptInt2 = jSONObject3.optInt("error_code");
            String strOptString3 = jSONObject3.optString("message");
            Intrinsics.checkExpressionValueIsNotNull(strOptString3, "responseObj.optString(\"message\")");
            C451040Hff c451040Hff = new C451040Hff(iOptInt2, strOptString3, jSONObject3.optInt("strategy_version"), c451000Hfb, null);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[requestStrategy]strategyResponse is ");
            sb4.append(c451040Hff);
            C0HZA.LIZIZ("PermissionBootStrategyRequestServiceImpl", StringBuilderCache.release(sb4));
            c451060Hfh.LJFF = jSONObject3.optInt("strategy_version");
            PermissionBootEventServiceImpl.LIZ.onAuthRequestEvent(c451040Hff.LIZLLL(), null, c451060Hfh);
            return c451040Hff;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.se.im.PermissionBootStrategyRequestServiceImpl", "requestStrategy", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("PermissionBootStrategyRequestServiceImpl", "[requestStrategy]error when request permission strategy ", th);
            String localizedMessage = th.getLocalizedMessage();
            PermissionBootEventServiceImpl.LIZ.onAuthRequestEvent(null, FrequencyControlResult.REQUEST_FAILED, c451060Hfh);
            PushPermissionBootShowResult pushPermissionBootShowResult2 = new PushPermissionBootShowResult();
            pushPermissionBootShowResult2.resultCode = 4;
            pushPermissionBootShowResult2.resultMsg = localizedMessage;
            return new C451040Hff(-1, "failed", 0, null, pushPermissionBootShowResult2);
        }
    }
}
