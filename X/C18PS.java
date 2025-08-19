package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ug.sdk.luckycat.base.network.CommonApi;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo;
import com.ss.android.excitingvideo.model.reward.StandardRewardInfo;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18PS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PS extends INextRewardListener {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final StandardRewardInfo LJFF;
    public final StandardNextRewardPanelInfo LJI;
    public final CopyOnWriteArrayList<String> LJII;

    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final INextRewardListener.IRequestNextInspireCallback getNextInspireCallback(INextRewardListener.RequestParams requestParams) {
        return new INextRewardListener.IRequestNextInspireCallback() { // from class: X.18PT
            @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
            public final void onError(int i, String str) {
            }
        };
    }

    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00bb: INVOKE 
      (r13 I:com.ss.android.excitingvideo.morereward.INextRewardListener$IRewardInfoCallback)
      (r0 I:java.lang.String)
      (r1 I:java.lang.String)
     INTERFACE call: com.ss.android.excitingvideo.morereward.INextRewardListener.IRewardInfoCallback.onError(java.lang.String, java.lang.String):void A[MD:(java.lang.String, java.lang.String):void (m)] (LINE:33947835), block:B:16:0x0085 */
    @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
    public final void requestNextRewardInfo(final INextRewardListener.RequestParams requestParams, final INextRewardListener.IRewardInfoCallback iRewardInfoCallback) throws JSONException {
        INextRewardListener.IRewardInfoCallback iRewardInfoCallbackOnError;
        try {
            if (this.LJII.isEmpty()) {
                C1160410gC4.LIZLLL("LuckydogShowAdManager", "requestNextRewardInfo rejected. cause tokenList is empty");
                String str = this.LIZJ;
                String str2 = this.LIZLLL;
                String str3 = this.LJ;
                int rewardedTimes = requestParams.getRewardedTimes();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tokenSize is ");
                sb.append(this.LJII.size());
                sb.append(" and index is ");
                sb.append(requestParams.getRewardedTimes());
                C1156380g5Z.LJIIIIZZ(rewardedTimes, 7, str, str2, str3, StringBuilderCache.release(sb));
                return;
            }
            final HashMap map = new HashMap();
            String str4 = this.LIZ;
            if (str4 != null) {
                map.put("group", str4);
            }
            String str5 = this.LIZIZ;
            if (str5 != null) {
                map.put("task_id", str5);
            }
            final JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("first_ad_task_token", this.LJII.get(0));
            jSONObject.putOpt("again_idx", Integer.valueOf(requestParams.getRewardedTimes() + 1));
            RunnableC436420GxB.LIZ(new Runnable() { // from class: X.18PU
                public CallbackRunnable _d_p;
                public final /* synthetic */ String d = "https://polaris.zijieapi.com/polaris/task/incentive_ad_again_info";

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONArray jSONArrayOptJSONArray;
                    Integer numValueOf;
                    String strOptString;
                    String strOptString2;
                    String strOptString3;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestNextRewardInfo network start. queryPam: ");
                    sb2.append(map);
                    sb2.append(", jsonParams: ");
                    sb2.append(jSONObject);
                    C1160410gC4.LIZJ("LuckydogShowAdManager", StringBuilderCache.release(sb2));
                    String str6 = this.d;
                    HashMap map2 = map;
                    JSONObject jSONObject2 = jSONObject;
                    C1161520gDr.LIZ();
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    int iIntValue = 0;
                    SsResponse<String> ssResponseLIZIZ = C1161520gDr.LIZIZ(((CommonApi) C1293940jfR.LIZ(CommonApi.class)).getDataForPost(LuckyCatConfigManager.getInstance().addCommonParams(str6, true), map2, new TypedByteArray("application/json; charset=UTF-8", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2).getBytes("utf-8"), new String[0])), str6);
                    if (ssResponseLIZIZ == null) {
                        C1160410gC4.LIZLLL("LuckydogShowAdManager", "requestNextRewardInfo network response is null!");
                        C18PS c18ps = this.a;
                        C1156380g5Z.LJIIIIZZ(requestParams.getRewardedTimes(), 8, c18ps.LIZJ, c18ps.LIZLLL, c18ps.LJ, "requestRewardOneMore error data");
                        iRewardInfoCallback.onError(GeckoXAdapter.INVALID_BUCKET_ID, "error data");
                        return;
                    }
                    if (ssResponseLIZIZ.isSuccessful()) {
                        JSONObject jSONObjectOptJSONObject = new JSONObject(ssResponseLIZIZ.body()).optJSONObject("data");
                        if (jSONObjectOptJSONObject == null) {
                            C1160410gC4.LIZLLL("LuckydogShowAdManager", "requestNextRewardInfo network response data is null!");
                            C18PS c18ps2 = this.a;
                            C1156380g5Z.LJIIIIZZ(requestParams.getRewardedTimes(), 8, c18ps2.LIZJ, c18ps2.LIZLLL, c18ps2.LJ, "requestRewardOneMore error data");
                            iRewardInfoCallback.onError(GeckoXAdapter.INVALID_BUCKET_ID, "error data");
                            return;
                        }
                        this.a.LJII.add(jSONObjectOptJSONObject.optString("token"));
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("can_show");
                        if (!zOptBoolean) {
                            C18PS c18ps3 = this.a;
                            C1156380g5Z.LJIIIIZZ(requestParams.getRewardedTimes(), 9, c18ps3.LIZJ, c18ps3.LIZLLL, c18ps3.LJ, "not has next ad");
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("task_reward_result");
                        INextRewardListener.ResultParams resultParams = new INextRewardListener.ResultParams();
                        resultParams.setRewardedTimes(requestParams.getRewardedTimes());
                        resultParams.setHasNextReward(zOptBoolean);
                        JSONObject jSONObjectLIZJ = null;
                        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("task_show_reward")) != null && jSONArrayOptJSONArray.length() > 0) {
                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(0);
                            if (jSONObjectOptJSONObject3 != null) {
                                numValueOf = Integer.valueOf(jSONObjectOptJSONObject3.optInt("reward_amount"));
                                strOptString = jSONObjectOptJSONObject3.optString("reward_name");
                                strOptString2 = jSONObjectOptJSONObject3.optString("reward_popup_icon");
                                strOptString3 = jSONObjectOptJSONObject3.optString("reward_type");
                            } else {
                                numValueOf = null;
                                strOptString = null;
                                strOptString2 = null;
                                strOptString3 = null;
                            }
                            if (numValueOf != null) {
                                iIntValue = numValueOf.intValue();
                            }
                            resultParams.LIZJ = iIntValue;
                            resultParams.LIZLLL = strOptString;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("amount", numValueOf);
                            jSONObject3.put("amount_type", strOptString3);
                            jSONObject3.put("icon_url", strOptString2);
                            StandardRewardInfo standardRewardInfo = this.a.LJFF;
                            if (standardRewardInfo != null) {
                                jSONObjectLIZJ = GsonUtilKt.LIZJ(standardRewardInfo);
                            }
                            ExtensionsKt.putAll(jSONObject3, jSONObjectLIZJ);
                            resultParams.setExtraRewardInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                            resultParams.LJII = strOptString2;
                            resultParams.setStandardNextRewardPanelInfo(this.a.LJI);
                        } else {
                            C1160410gC4.LIZLLL("LuckydogShowAdManager", "enableNextReward showData is error");
                        }
                        iRewardInfoCallback.onSuccess(resultParams);
                    }
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.ad.excitingAd.ExcitingNextRewardImpl", "renexrewi", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("JSONException: ");
            sb2.append(e.getMessage());
            C1160410gC4.LIZIZ("LuckydogShowAdManager", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("JSONException: ");
            sb3.append(e.getMessage());
            iRewardInfoCallbackOnError.onError(GeckoXAdapter.INVALID_BUCKET_ID, StringBuilderCache.release(sb3));
        }
    }

    public C18PS(String str, String str2, String str3, String str4, String str5, StandardRewardInfo standardRewardInfo, StandardNextRewardPanelInfo standardNextRewardPanelInfo, CopyOnWriteArrayList<String> copyOnWriteArrayList) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = standardRewardInfo;
        this.LJI = standardNextRewardPanelInfo;
        this.LJII = copyOnWriteArrayList;
    }
}
