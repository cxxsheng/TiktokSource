package X;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.model.AdMeta;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.StyleInfo;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18t2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21467318t2 implements IJsBridgeMethod {
    public IJsBridge LIZ;

    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final String getName() {
        return "showRewardAdWithInspireData";
    }

    public static void LIZIZ(C21467318t2 c21467318t2, String str) throws JSONException {
        c21467318t2.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", (Object) 0);
        jSONObject.put("error_msg", str);
        IJsBridge iJsBridge = c21467318t2.LIZ;
        if (iJsBridge != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", 0);
            jSONObject2.put("data", jSONObject);
            iJsBridge.invokeJsCallback(jSONObject2);
        }
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [X.18t6] */
    @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
    public final void handle(JSONObject jSONObject, final IJsBridge jsBridge) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        final Context context;
        VideoAd videoAdLIZ;
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.LIZ = jsBridge;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            IJsBridge iJsBridge = this.LIZ;
            if (iJsBridge != null && (context = iJsBridge.getContext()) != null) {
                final String adFrom = jSONObjectOptJSONObject.optString("ad_from", "task");
                final String creatorId = jSONObjectOptJSONObject.optString("creator_id", "12345");
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("inspire_data");
                final String templateUrl = jSONObjectOptJSONObject.optString("template_url");
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("extra_info");
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("disable_template_cache", true);
                final boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("disable_ad_data", false);
                ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
                builder.setAdFrom(adFrom);
                builder.setCreatorId(creatorId);
                builder.setJsonExtra(jSONObjectOptJSONObject3);
                builder.setEnableRewardOneMore(true);
                builder.setDisableTemplateCache(zOptBoolean);
                if (jSONObjectOptJSONObject3 != null) {
                    int iOptInt = jSONObjectOptJSONObject3.optInt("amount", 0);
                    if (iOptInt > 0) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("amount", iOptInt);
                        jSONObject2.put("amount_type", "gold");
                        builder.setRewardInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("stage_score_amount");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() >= 2) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.putOpt("stage_score_amount", jSONArrayOptJSONArray);
                        builder.setCoinExtraStr(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    }
                }
                final ExcitingAdParamsModel excitingAdParamsModelBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(excitingAdParamsModelBuild, "builder.build()");
                Intrinsics.checkNotNullExpressionValue(adFrom, "adFrom");
                Intrinsics.checkNotNullExpressionValue(creatorId, "creatorId");
                Intrinsics.checkNotNullExpressionValue(templateUrl, "templateUrl");
                final ?? r11 = new InterfaceC21468618tF() { // from class: X.18t6
                    @Override // X.InterfaceC21468618tF
                    public final void LIZIZ() {
                        ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(excitingAdParamsModelBuild, context, null, 12);
                        final IJsBridge iJsBridge2 = jsBridge;
                        final Context context2 = context;
                        ExcitingVideoAd.startExcitingVideo(excitingVideoConfig, new IRewardCompleteListener() { // from class: X.18t4
                            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                            public final void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams completeParams) {
                                Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                                if (i == 2) {
                                    if (completeParams.getWatchTime() >= completeParams.getInspireTime()) {
                                        Context context3 = iJsBridge2.getContext();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("达到奖励时间, extra:");
                                        sb.append(completeParams.LIZJ);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context3, StringBuilderCache.release(sb), 0));
                                        return;
                                    }
                                    Context context4 = context2;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("没达到奖励时间, extra:");
                                    sb2.append(completeParams.LIZJ);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context4, StringBuilderCache.release(sb2), 0));
                                }
                            }
                        });
                    }

                    @Override // X.InterfaceC21468618tF
                    public final void LIZ(String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        C21467318t2.LIZIZ(this, errorMsg);
                    }
                };
                if (jSONObjectOptJSONObject2 != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("ad_item");
                        if (jSONArrayOptJSONArray2 != null) {
                            int length = jSONArrayOptJSONArray2.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray2.optJSONObject(i);
                                if (jSONObjectOptJSONObject4 != null) {
                                    videoAdLIZ = C21469018tJ.LIZ(jSONObjectOptJSONObject4);
                                    Intrinsics.checkNotNull(videoAdLIZ, "null cannot be cast to non-null type com.ss.android.excitingvideo.model.VideoAd");
                                } else {
                                    videoAdLIZ = null;
                                }
                                arrayList.add(videoAdLIZ);
                            }
                        }
                        LIZ((VideoAd) arrayList.get(0), templateUrl, zOptBoolean2);
                        VideoCacheModel.Builder builder2 = new VideoCacheModel.Builder();
                        builder2.videoAdList(arrayList);
                        VideoCacheModel videoCacheModelBuild = builder2.build();
                        InnerVideoAd.inst().saveVideoCacheModel(excitingAdParamsModelBuild.getAdFrom(), excitingAdParamsModelBuild.getCreatorId(), videoCacheModelBuild);
                        InnerVideoAd.inst().setVideoCacheModel(videoCacheModelBuild);
                        r11.LIZIZ();
                        return;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.exc.j.lynxdev.ShowRewardAdWithInspireDataMethod", "prepareVideoAd", "org/json/JSONException", ProfileManager.VERSION);
                        r11.LIZ("you have set inspire data but it is unavailable.");
                        return;
                    }
                }
                ExcitingVideoAd.requestExcitingVideo(excitingAdParamsModelBuild, new ExcitingVideoListener() { // from class: X.18t7
                    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
                    public final void onComplete(int i2, int i3, int i4) {
                    }

                    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
                    public final void onSuccess() throws JSONException {
                        VideoAd videoAd = InnerVideoAd.inst().getVideoAd(adFrom, creatorId);
                        C21467318t2 c21467318t2 = this;
                        String str = templateUrl;
                        boolean z = zOptBoolean2;
                        c21467318t2.getClass();
                        C21467318t2.LIZ(videoAd, str, z);
                        r11.LIZIZ();
                    }

                    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
                    public final void onError(int i2, String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        r11.LIZ("inspire data request failed");
                    }
                });
                return;
            }
            LIZIZ(this, "jsb context error.");
            return;
        }
        LIZIZ(this, "data is empty.");
    }

    public static void LIZ(VideoAd videoAd, String str, boolean z) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("template_file_type", 6);
            jSONObject.put("template_url", str);
            if (videoAd != null) {
                StyleInfo.Companion.getClass();
                videoAd.setAdMeta(new AdMeta(C101U.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), null));
                videoAd.setUseLynxDataOnly(z);
            }
        }
    }
}
