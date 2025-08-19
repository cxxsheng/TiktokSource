package X;

import O.O;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.pull.PullConfiguration;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.model.Result;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.interfaze.ApiCallback;
import com.bytedance.common.push.interfaze.ApiResponse;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.common.support.impl.PushNetworkClient;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Hee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450410Hee implements InterfaceC450510Heo {
    public static JSONObject LIZJ(Context context, String str) {
        int curRedBadgeNumber;
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.equals(str, "app_launch")) {
                curRedBadgeNumber = PushServiceManager.get().getIRedBadgeExternalService().getBadgeNumberWhenAppLaunch(context);
            } else {
                curRedBadgeNumber = PushServiceManager.get().getIRedBadgeExternalService().getCurRedBadgeNumber(context);
            }
            jSONObject.put("badge_num", curRedBadgeNumber);
            int notificationNum = PushServiceManager.get().getIPushNotificationService().getNotificationNum(context);
            C450470Hek.LIZIZ("PullRequestServiceImpl", "curRedBadgeNumber:" + curRedBadgeNumber + " curNotificationNum:" + notificationNum);
            jSONObject.put("noti_num", notificationNum);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.sup.im.PullRequestServiceImpl", "getNotificationInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public static JSONObject LIZLLL(int i, boolean z) {
        try {
            Application application = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
            JSONObject redBadgeRequestBody = PushServiceManager.get().getIRedBadgeExternalService().getRedBadgeRequestBody(application, z);
            if (redBadgeRequestBody == null) {
                redBadgeRequestBody = new JSONObject();
            }
            C450470Hek.LIZIZ("PullRequestServiceImpl", O.C("redBadgeRequestBody from RedBadgeExternalService is ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(redBadgeRequestBody)));
            List<Long> redBadgeShowHistoryList = PushServiceManager.get().getIRedBadgeExternalService().getRedBadgeShowHistoryList(application);
            JSONArray jSONArray = new JSONArray();
            for (Long l : redBadgeShowHistoryList) {
                if (System.currentTimeMillis() - l.longValue() <= 86400000) {
                    jSONArray.put(l);
                }
            }
            redBadgeRequestBody.put("red_badge_show_time_daily", jSONArray);
            redBadgeRequestBody.put("pull_strategy", ((C450450Hei) C450450Hei.LIZ()).LJ().LJIIIZ());
            C450460Hej c450460HejLJIILJJIL = ((C450450Hei) C450450Hei.LIZ()).LJ().LJIILJJIL();
            new StringBuilder();
            C450470Hek.LIZIZ("PullRequestServiceImpl", O.C("redBadgeTimeParam is ", c450460HejLJIILJJIL.toString()));
            redBadgeRequestBody.put("badge_show_times", c450460HejLJIILJJIL.LIZ);
            JSONObject jSONObjectOptJSONObject = redBadgeRequestBody.optJSONObject("last_time_paras");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("badge", c450460HejLJIILJJIL.LIZIZ);
            redBadgeRequestBody.put("last_time_paras", jSONObjectOptJSONObject);
            JSONObject jSONObjectOptJSONObject2 = redBadgeRequestBody.optJSONObject("last_last_time_paras");
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
            }
            jSONObjectOptJSONObject2.put("badge", c450460HejLJIILJJIL.LIZJ);
            redBadgeRequestBody.put("last_last_time_paras", jSONObjectOptJSONObject2);
            return redBadgeRequestBody;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.sup.im.PullRequestServiceImpl", "getRedBadgeRequestBody", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return new JSONObject();
        }
    }

    public final ApiResponse LIZ(int i, String str, String str2, long j, boolean z) {
        int responseCode;
        Result result;
        C451630Hgc c451630Hgc;
        Map<String, String> httpCommonParams = PushCommonSupport.getInstance().getPushCommonParamService().getHttpCommonParams();
        PullConfiguration pullConfigurationLIZ = ((C450450Hei) C450450Hei.LIZ()).LIZLLL().LIZ();
        httpCommonParams.put("scene_id", String.valueOf(pullConfigurationLIZ.getSceneId()));
        httpCommonParams.put("pull_aid_and_dids", pullConfigurationLIZ.getPullAidAndDids());
        String did = pullConfigurationLIZ.getDid();
        if (!TextUtils.isEmpty(did)) {
            httpCommonParams.put("device_id", did);
        }
        httpCommonParams.put("api_strategy", String.valueOf(i));
        InterfaceC451700Hgj interfaceC451700HgjLJ = ((C450450Hei) C450450Hei.LIZ()).LJ();
        pullConfigurationLIZ.getSceneId();
        httpCommonParams.put("red_badge_strategy", interfaceC451700HgjLJ.LJIIIZ());
        httpCommonParams.put("pull_id", String.valueOf(((C450450Hei) C450450Hei.LIZ()).LIZLLL().LIZIZ()));
        httpCommonParams.put("is_background", String.valueOf(z ? 1 : 0));
        httpCommonParams.put("client_time", String.valueOf(System.currentTimeMillis()));
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        if (ToolUtils.LJJ()) {
            httpCommonParams.put("debug_mode", "true");
        }
        if (ToolUtils.LJJIIZ(pushCommonConfiguration.mApplication)) {
            httpCommonParams.put("process_doze_duration", String.valueOf(PushServiceManager.get().getIPushStatisticsExternalService().getValidDeviceDozeDuration(pushCommonConfiguration.mApplication)));
            httpCommonParams.put("process_kill_duration", String.valueOf(PushServiceManager.get().getIPushStatisticsExternalService().getValidDeviceKillDuration(pushCommonConfiguration.mApplication)));
        }
        String strLIZ = C441060HBd.LIZ("/cloudpush/pull_compose_data/");
        NetworkClient.ReqContext reqContext = new NetworkClient.ReqContext();
        reqContext.addCommonParams = false;
        String strLIZJ = ToolUtils.LIZJ(strLIZ, httpCommonParams);
        C451630Hgc c451630Hgc2 = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("red_badge", LIZLLL(pullConfigurationLIZ.getSceneId(), !PushServiceManager.get().getPushExternalService().curIsWorkerProcess(pushCommonConfiguration.mApplication)));
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("noti_info", LIZJ(pushCommonConfiguration.mApplication, str));
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(Scene.SCENE_SERVICE, str);
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject2.put("branch_scene", str2);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.pul.sup.im.PullRequestServiceImpl", "buscei", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                jSONObject.put("scene_info", jSONObject2);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Pair("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onContentRequest("post_compose", i, pullConfigurationLIZ.getSceneId());
            c451630Hgc = new C451630Hgc(PushNetworkClient.getDefault().post(strLIZJ, arrayList, ToolUtils.LIZ(null), reqContext), j);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            result = new Result();
            result.withCode(1);
        } catch (Throwable th3) {
            th = th3;
            c451630Hgc2 = c451630Hgc;
            CatcherTrace.reportThrowable(th, "c.s.a.pul.sup.im.PullRequestServiceImpl", "dore", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof CommonHttpException) {
                responseCode = th.getResponseCode();
            } else {
                responseCode = -100;
            }
            String message = th.getMessage();
            result = new Result();
            result.withCode(-1);
            result.withDetailCode(responseCode);
            result.withMessage(message);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request pull failed, error is  ");
            sb.append(message);
            C450470Hek.LIZ("PullRequestServiceImpl", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            c451630Hgc = c451630Hgc2;
            return new ApiResponse(c451630Hgc, result);
        }
        return new ApiResponse(c451630Hgc, result);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(long j, boolean z, int i, String str, String str2, ApiCallback<C451630Hgc> apiCallback) {
        T t2;
        ApiResponse apiResponseLIZ = LIZ(i, str, str2, j, z);
        if (apiResponseLIZ.result.getCode() == 1 && (t2 = apiResponseLIZ.response) != 0) {
            apiCallback.onSuccess(t2);
        } else {
            apiCallback.onFailed(apiResponseLIZ.result);
        }
    }
}
