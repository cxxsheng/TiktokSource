package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo;
import com.ss.android.excitingvideo.model.reward.StandardRewardInfo;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18PR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PR {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v19, types: [T, com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, com.ss.android.excitingvideo.model.reward.StandardRewardInfo] */
    public static void LIZ(Context context, String str, String str2, String str3, String str4, String str5, int i, String str6, JSONObject jSONObject, CopyOnWriteArrayList copyOnWriteArrayList, InterfaceC1161770gEG interfaceC1161770gEG) throws JSONException {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        JSONObject jSONObject4 = null;
        objectRef.element = null;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        if (jSONObject == null) {
            jSONObject2 = null;
        } else {
            try {
                jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "first_ad_retention_model");
                if (jSONObject2 != null) {
                    ExtensionsKt.putAll(jSONObject2, JSONObjectProtectorUtils.getJSONObject(jSONObject, "first_ad_close_button_model"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ad.excitingAd.ExcitingVideoManager", "doRequestAndStart", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rewardInfo Exception");
                sb.append(e.getMessage());
                C1160410gC4.LIZJ("LuckydogShowAdManager", StringBuilderCache.release(sb));
            }
        }
        objectRef.element = (StandardRewardInfo) new Gson().fromJson(String.valueOf(jSONObject2), StandardRewardInfo.class);
        if (jSONObject != null) {
            try {
                jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "more_reward_retention_model");
                if (jSONObject4 != null) {
                    ExtensionsKt.putAll(jSONObject4, JSONObjectProtectorUtils.getJSONObject(jSONObject, "more_reward_button_model"));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.ad.excitingAd.ExcitingVideoManager", "doRequestAndStart", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rewardInfo Exception");
                sb2.append(e2.getMessage());
                C1160410gC4.LIZJ("LuckydogShowAdManager", StringBuilderCache.release(sb2));
            }
        }
        objectRef2.element = (StandardNextRewardPanelInfo) new Gson().fromJson(String.valueOf(jSONObject4), StandardNextRewardPanelInfo.class);
        ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
        builder.setAdFrom(str2);
        builder.setCreatorId(str);
        builder.setEnableRewardOneMore(true);
        T t2 = objectRef.element;
        if (t2 == 0 || (jSONObject3 = GsonUtilKt.LIZJ(t2)) == null) {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("amount", i);
        jSONObject3.put("amount_type", str6);
        builder.setRewardInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        ExcitingAdParamsModel excitingAdParamsModelBuild = builder.build();
        ExcitingVideoAd.requestExcitingVideo(excitingAdParamsModelBuild, new C18PV(interfaceC1161770gEG, excitingAdParamsModelBuild, context, str3, str4, str5, str, str2, objectRef, objectRef2, copyOnWriteArrayList));
    }
}
