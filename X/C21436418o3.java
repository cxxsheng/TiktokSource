package X;

import Y.ACListenerS81S0100000_44;
import Y.ADListenerS724S0100000_44;
import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.net.Uri;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.reward.feedback.FeedbackDialog;
import com.bytedance.android.ad.rewarded.runtime.INetworkListenerCompat;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ad.lynx.api.ICallback;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.INetworkListenerV2;
import com.ss.android.excitingvideo.log.AdLog;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.network.BaseNetworkCallback;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.18o3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21436418o3 {
    public static final Map<String, String> LJ = MapsKt__MapsKt.mapOf(TuplesKt.to("1128", "aweme"), TuplesKt.to("2329", "aweme_lite"), TuplesKt.to("13", "news_article"), TuplesKt.to("35", "news_article_lite"), TuplesKt.to("1967", "novel"), TuplesKt.to("32", "xigua"));
    public ViewOnClickListenerC21413818kP LIZ;
    public FeedbackDialog LIZIZ;
    public Boolean LIZJ;
    public Boolean LIZLLL;

    public C21436418o3() {
        Boolean bool = Boolean.FALSE;
        this.LIZJ = bool;
        this.LIZLLL = bool;
    }

    public static void LIZJ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        INetworkListenerV2 iNetworkListenerV2 = (INetworkListenerV2) BDAServiceManager.getService(INetworkListenerCompat.class, null);
        if (iNetworkListenerV2 != null) {
            iNetworkListenerV2.requestPostJson("https://ad.zijieapi.com/api/ad/v1/dislike/", data, MapsKt__MapsKt.emptyMap(), new BaseNetworkCallback() { // from class: X.18nw
                @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                public final void onResponse(Response response) {
                    String httpBody;
                    if (response != null && response.isSuccessful()) {
                        C21458518rc.LIZ.onReceiveEvent(new C21454718r0("dislike"));
                    } else {
                        C21421718lg.LIZ(1, R.color.__res_0x7f0616f6, 12.0f, "提交失败，请重试");
                    }
                    if (response == null || (httpBody = response.getHttpBody()) == null) {
                        httpBody = null;
                    }
                    RewardLogUtils.debug(httpBody);
                }
            });
        }
    }

    public static JSONObject LIZ(VideoAd videoAd, C21423118lu c21423118lu) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("creative_id", videoAd.getId());
        jSONObject.put("dislike_id", c21423118lu.LIZ());
        jSONObject.put("dislike_name", c21423118lu.LIZIZ());
        jSONObject.put("log_extra", videoAd.getLogExtra());
        jSONObject.put("enter_method", "incentive_ad");
        jSONObject.put("tag", "ad_web_sec");
        return jSONObject;
    }

    public final void LIZIZ(final Context context, final VideoAd videoAd, ICallback callback) {
        boolean z;
        boolean z2;
        boolean z3;
        String appId;
        String strLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoAd, "videoAd");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = new ViewOnClickListenerC21413818kP(context);
        ViewOnClickListenerC21413818kP viewOnClickListenerC21413818kP = this.LIZ;
        Intrinsics.checkNotNull(viewOnClickListenerC21413818kP);
        this.LIZIZ = new FeedbackDialog(context, viewOnClickListenerC21413818kP);
        SdkAbTestParams sdkAbTestParams = videoAd.getSdkAbTestParams();
        if (sdkAbTestParams != null && sdkAbTestParams.LJJII()) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = Boolean.valueOf(z);
        SdkAbTestParams sdkAbTestParams2 = videoAd.getSdkAbTestParams();
        if (sdkAbTestParams2 != null && sdkAbTestParams2.LJIILL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.LIZLLL = Boolean.valueOf(z2);
        SdkAbTestParams sdkAbTestParams3 = videoAd.getSdkAbTestParams();
        if (sdkAbTestParams3 != null && sdkAbTestParams3.LJI()) {
            z3 = true;
        } else {
            z3 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z3);
        Boolean bool = Boolean.TRUE;
        WindowManager.LayoutParams attributes = null;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            ViewOnClickListenerC21413818kP viewOnClickListenerC21413818kP2 = this.LIZ;
            if (viewOnClickListenerC21413818kP2 != null) {
                viewOnClickListenerC21413818kP2.LIZ(R.id.of2).setVisibility(8);
                viewOnClickListenerC21413818kP2.LIZ(R.id.of3).setVisibility(0);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("creative_id", videoAd.getId());
            jSONObject.put("dislike_source", "incentive_ad");
            jSONObject.put("log_extra", videoAd.getLogExtra());
            INetworkListenerV2 iNetworkListenerV2 = (INetworkListenerV2) BDAServiceManager.getService(INetworkListenerCompat.class, null);
            if (iNetworkListenerV2 != null) {
                iNetworkListenerV2.requestPostJson("https://ad.zijieapi.com/api/ad/v1/dislike/filterwords/", jSONObject, null, new BaseNetworkCallback() { // from class: X.18nt
                    @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                    public final void onResponse(Response response) {
                        String httpBody;
                        C778230UXy c778230UXy;
                        List<C21423118lu> listLIZ;
                        ViewOnClickListenerC21413818kP viewOnClickListenerC21413818kP3;
                        if (response != null) {
                            C21436418o3 c21436418o3 = this.LIZ;
                            if (response.isSuccessful() && (httpBody = response.getHttpBody()) != null && httpBody.length() > 0 && (c778230UXy = (C778230UXy) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), response.getHttpBody(), C778230UXy.class)) != null && (listLIZ = c778230UXy.LIZ()) != null && (viewOnClickListenerC21413818kP3 = c21436418o3.LIZ) != null) {
                                viewOnClickListenerC21413818kP3.setDislikeData(listLIZ);
                            }
                        }
                    }
                });
            }
        } else if (Intrinsics.areEqual(this.LIZJ, bool)) {
            ViewOnClickListenerC21413818kP viewOnClickListenerC21413818kP3 = this.LIZ;
            if (viewOnClickListenerC21413818kP3 != null) {
                TimonTransmit.android_view_View_post(viewOnClickListenerC21413818kP3, new ARunnableS380S0100000_44(viewOnClickListenerC21413818kP3, 100));
            }
        } else {
            Uri.Builder builderAppendQueryParameter = Uri.parse("https://ad.zijieapi.com/api/ad/v1/report/").buildUpon().appendQueryParameter("report_ad_type", "26");
            IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
            if (iAppContextDepend != null) {
                appId = iAppContextDepend.getAppId();
            } else {
                appId = null;
            }
            BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
            if (((settings != null && (strLJJIIJZLJL = settings.LJJIIJZLJL()) != null && strLJJIIJZLJL.length() > 0) || (strLJJIIJZLJL = LJ.get(appId)) != null) && strLJJIIJZLJL.length() > 0) {
                builderAppendQueryParameter.appendQueryParameter("origin", strLJJIIJZLJL);
            }
            String string = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "parse(REPORT_URL).buildU…)\n            .toString()");
            INetworkListener iNetworkListener = (INetworkListener) BDAServiceManager.getService(INetworkListenerCompat.class, null);
            if (iNetworkListener != null) {
                iNetworkListener.requestGet(string, new BaseNetworkCallback() { // from class: X.18nu
                    @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                    public final void onResponse(Response response) {
                        String httpBody;
                        C369101Os c369101Os;
                        List<C289450BGa> listLIZ;
                        ViewOnClickListenerC21413818kP viewOnClickListenerC21413818kP4;
                        if (response != null) {
                            C21436418o3 c21436418o3 = this.LIZ;
                            if (response.isSuccessful() && (httpBody = response.getHttpBody()) != null && httpBody.length() > 0 && (c369101Os = (C369101Os) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), response.getHttpBody(), C369101Os.class)) != null && (listLIZ = c369101Os.LIZ()) != null && (viewOnClickListenerC21413818kP4 = c21436418o3.LIZ) != null) {
                                viewOnClickListenerC21413818kP4.setData(listLIZ);
                            }
                        }
                    }
                });
            }
        }
        ViewOnClickListenerC21413818kP viewOnClickListenerC21413818kP4 = this.LIZ;
        if (viewOnClickListenerC21413818kP4 != null) {
            viewOnClickListenerC21413818kP4.setFeedbackViewCallback(new InterfaceC21414018kR() { // from class: X.18o4
                /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x015d  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x0163  */
                /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Type inference failed for: r3v2, types: [X.18o5] */
                @Override // X.InterfaceC21414018kR
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(int r29) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 853
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C21436518o4.LIZIZ(int):void");
                }

                @Override // X.InterfaceC21414018kR
                public final void LIZ(int i, String reportTypeName, C21423118lu c21423118lu) throws JSONException {
                    String strLJJIIJZLJL2;
                    Intrinsics.checkNotNullParameter(reportTypeName, "reportTypeName");
                    if (c21423118lu != null) {
                        C21436418o3 c21436418o3 = this.LIZ;
                        VideoAd videoAd2 = videoAd;
                        c21436418o3.getClass();
                        C21436418o3.LIZJ(C21436418o3.LIZ(videoAd2, c21423118lu));
                        FeedbackDialog feedbackDialog = this.LIZ.LIZIZ;
                        if (feedbackDialog != null) {
                            feedbackDialog.dismiss();
                            return;
                        }
                        return;
                    }
                    C21436418o3 c21436418o32 = this.LIZ;
                    VideoAd videoAd3 = videoAd;
                    c21436418o32.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("content_type", "ad");
                    jSONObject3.put("report_from", "reward_ad");
                    jSONObject3.put("report_type_id", i);
                    jSONObject3.put("report_type_name", reportTypeName);
                    jSONObject3.put("text", reportTypeName);
                    jSONObject3.put("group_id", videoAd3.getVideoGroupId());
                    jSONObject3.put("install_id", DeviceRegisterManager.getInstallId());
                    jSONObject3.put("platform", "android");
                    jSONObject3.put("device_id", DeviceRegisterManager.getDeviceId());
                    IAppContextDepend iAppContextDepend2 = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
                    if (iAppContextDepend2 != null) {
                        jSONObject3.put("version", iAppContextDepend2.getVersionName());
                        jSONObject3.put("aid", iAppContextDepend2.getAppId());
                        jSONObject3.put("user_id", iAppContextDepend2.getUserId());
                        BDARSettingsModel settings2 = BDARSettingsManager.INSTANCE.getSettings();
                        if (settings2 == null || (strLJJIIJZLJL2 = settings2.LJJIIJZLJL()) == null || strLJJIIJZLJL2.length() <= 0) {
                            strLJJIIJZLJL2 = C21436418o3.LJ.get(iAppContextDepend2.getAppId());
                        }
                        jSONObject2.put("origin", strLJJIIJZLJL2);
                    }
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("log_extra", videoAd3.getLogExtra());
                    jSONObject4.put("cid", videoAd3.getId());
                    jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject4);
                    jSONObject2.put("data", jSONObject3);
                    this.LIZ.getClass();
                    INetworkListenerV2 iNetworkListenerV22 = (INetworkListenerV2) BDAServiceManager.getService(INetworkListenerCompat.class, null);
                    if (iNetworkListenerV22 != null) {
                        iNetworkListenerV22.requestPostJson("https://ad.zijieapi.com/api/ad/v1/report/feedback/", jSONObject2, MapsKt__MapsKt.emptyMap(), new BaseNetworkCallback() { // from class: X.18nv
                            @Override // com.ss.android.excitingvideo.INetworkListener.NetworkCallback
                            public final void onResponse(Response response) {
                                String httpBody;
                                if (response != null) {
                                    httpBody = response.getHttpBody();
                                } else {
                                    httpBody = null;
                                }
                                RewardLogUtils.debug(httpBody);
                            }
                        });
                    }
                    C21458518rc.LIZ.onReceiveEvent(new C21454718r0("report"));
                    SdkAbTestParams sdkAbTestParams4 = videoAd.getSdkAbTestParams();
                    if (sdkAbTestParams4 != null && sdkAbTestParams4.LJIIIZ()) {
                        AdLog.Log log = AdLog.get(videoAd);
                        log.event("report_monitor");
                        log.adExtraData("report_type_id", Integer.valueOf(i));
                        log.adExtraData("report_type_name", reportTypeName);
                        log.tag("detail_ad");
                        log.sendV3(context, true);
                    }
                    FeedbackDialog feedbackDialog2 = this.LIZ.LIZIZ;
                    if (feedbackDialog2 != null) {
                        feedbackDialog2.dismiss();
                    }
                }
            });
        }
        FeedbackDialog feedbackDialog = this.LIZIZ;
        if (feedbackDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(feedbackDialog);
            AdLog.Log log = AdLog.get(videoAd);
            log.tag("ad_web_sec");
            log.event("othershow");
            log.refer("dislike_reason_page");
            log.sendV3(context, true);
            Window window = feedbackDialog.getWindow();
            if (window != null && (attributes = window.getAttributes()) != null) {
                attributes.width = -1;
                attributes.height = -1;
                attributes.gravity = 48;
            }
            Window window2 = feedbackDialog.getWindow();
            if (window2 != null) {
                window2.setAttributes(attributes);
            }
            ViewOnClickListenerC21413818kP viewOnClickListenerC21413818kP5 = this.LIZ;
            if (viewOnClickListenerC21413818kP5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewOnClickListenerC21413818kP5, new ACListenerS81S0100000_44(this, 38));
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(feedbackDialog, new ADListenerS724S0100000_44(callback, 6));
        }
    }
}
