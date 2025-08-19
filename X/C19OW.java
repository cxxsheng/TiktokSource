package X;

import android.app.Activity;
import android.content.res.Resources;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedParam;
import com.ss.android.ugc.aweme.ad.feed.detailfeed.AdDetailFeedRewardModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.draw.api.IDrawRewardAdDelegateProvider;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.rewarded_ad.draw.DrawRewardAdDelegateProviderDefaultImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19OW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OW extends AbstractC21573019Ob<AdDetailFeedParam> {
    public boolean j;
    public final C19OZ k;

    @Override // X.AbstractC21573019Ob
    public final C19OA T() {
        int iIntValue;
        int iIntValue2;
        IDrawRewardAdDelegateProvider iDrawRewardAdDelegateProviderLIZ;
        AdDetailFeedRewardModel adDetailFeedRewardModel = getFeedParam().getAdDetailFeedRewardModel();
        if (adDetailFeedRewardModel == null) {
            return null;
        }
        Integer rewardAmount = adDetailFeedRewardModel.getRewardAmount();
        if (rewardAmount != null) {
            iIntValue = rewardAmount.intValue();
        } else {
            iIntValue = 0;
        }
        Integer realRewardTime = adDetailFeedRewardModel.getRealRewardTime();
        if (realRewardTime != null) {
            iIntValue2 = realRewardTime.intValue();
        } else {
            iIntValue2 = 0;
        }
        C21537719Am c21537719Am = new C21537719Am(iIntValue, iIntValue2, getFeedParam().getTrackModel());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDrawRewardAdDelegateProvider.class, false);
        if (serviceFromMap != null) {
            iDrawRewardAdDelegateProviderLIZ = (IDrawRewardAdDelegateProvider) serviceFromMap;
        } else {
            iDrawRewardAdDelegateProviderLIZ = DrawRewardAdDelegateProviderDefaultImpl.LIZ();
        }
        if (iDrawRewardAdDelegateProviderLIZ == null) {
            return null;
        }
        return iDrawRewardAdDelegateProviderLIZ.create(getDetailFeedContext().getActivity(), getFeedContext().feedDataContext().v3(), c21537719Am, this.k);
    }

    public final void Y() throws JSONException {
        String pageName;
        InterfaceC21574319Oo adDetailFeedCallback = getFeedParam().getAdDetailFeedCallback();
        if (adDetailFeedCallback != null) {
            adDetailFeedCallback.LIZIZ(false, new C969820bEf(6, "DRAW_SEND_REWARD_ERROR", 4));
        }
        Activity topActivity = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
        Activity topActivity2 = ActivityStack.getTopActivity();
        Intrinsics.checkNotNullExpressionValue(topActivity2, "getTopActivity(...)");
        DuxToast.showText(topActivity, topActivity2.getResources().getString(R.string.__res_0x7f11344d));
        JSONObject jSONObject = new JSONObject();
        DrawTrackModel trackModel = getFeedParam().getTrackModel();
        String enterFrom = null;
        if (trackModel != null) {
            pageName = trackModel.getPageName();
        } else {
            pageName = null;
        }
        jSONObject.putOpt("page_name", pageName);
        DrawTrackModel trackModel2 = getFeedParam().getTrackModel();
        if (trackModel2 != null) {
            enterFrom = trackModel2.getEnterFrom();
        }
        jSONObject.putOpt("enter_from", enterFrom);
        jSONObject.putOpt("toast_name", "task_false");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("toast_show", jSONObject, "com.ss.android.ugc.aweme.ad.feed.detailfeed.game.ui.GameDrawAdPendantPresenter", "com.ss.android.ugc.aweme.ad.feed.detailfeed.game.ui.GameDrawAdPendantPresenter", "onSendRewardFailed", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.19OZ] */
    public C19OW(IDetailFeedContext<AdDetailFeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.k = new C19OM() { // from class: X.19OZ
            @Override // X.C19OM
            public final void LIZ(C19OU params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C19OM
            public final void LIZIZ(C21542119Ce params) {
                String token;
                Intrinsics.checkNotNullParameter(params, "params");
                C19OW c19ow = this.LIZ;
                boolean z = params.LIZ;
                c19ow.b = z;
                c19ow.c = params.LIZIZ;
                if (z && !c19ow.j) {
                    c19ow.getFeedParam().setTasksCompleted(true);
                    final C19OW c19ow2 = this.LIZ;
                    c19ow2.j = true;
                    IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
                    if (iGoldBoosterServiceLIZ != null) {
                        AdDetailFeedRewardModel adDetailFeedRewardModel = c19ow2.getFeedParam().getAdDetailFeedRewardModel();
                        if (adDetailFeedRewardModel == null || (token = adDetailFeedRewardModel.getToken()) == null) {
                            token = "";
                        }
                        iGoldBoosterServiceLIZ.doActionWithToken(token, String.valueOf(System.currentTimeMillis()), null, null, new IDoActionRequestCallback() { // from class: X.19Oa
                            @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
                            public final void onSuccess(JSONObject jSONObject) throws JSONException, Resources.NotFoundException {
                                JSONObject jSONObjectOptJSONObject;
                                JSONArray jSONArrayOptJSONArray;
                                JSONObject jSONObjectOptJSONObject2;
                                JSONArray jSONArrayOptJSONArray2;
                                Integer numValueOf;
                                String pageName;
                                C1126060fIf c1126060fIfLIZ;
                                String enterFrom = null;
                                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("instance_list")) != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("Rewards")) != null) {
                                    JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray2.optJSONObject(0);
                                    if (jSONObjectOptJSONObject3 != null) {
                                        numValueOf = Integer.valueOf(jSONObjectOptJSONObject3.optInt("RewardAmount", 0));
                                    } else {
                                        numValueOf = null;
                                    }
                                    if (numValueOf != null && numValueOf.intValue() > 0) {
                                        C19OW c19ow3 = c19ow2;
                                        int iIntValue = numValueOf.intValue();
                                        InterfaceC1126030fIc toastService = GoldBoosterDowngradeImpl.LIZ().getToastService();
                                        if (toastService != null && (c1126060fIfLIZ = toastService.LIZ()) != null) {
                                            c19ow3.getClass();
                                            Activity topActivity = ActivityStack.getTopActivity();
                                            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                                            String string = topActivity.getResources().getString(R.string.__res_0x7f112694);
                                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                            c1126060fIfLIZ.LIZLLL(iIntValue, string);
                                        }
                                        JSONObject jSONObject2 = new JSONObject();
                                        DrawTrackModel trackModel = c19ow3.getFeedParam().getTrackModel();
                                        if (trackModel != null) {
                                            pageName = trackModel.getPageName();
                                        } else {
                                            pageName = null;
                                        }
                                        jSONObject2.putOpt("page_name", pageName);
                                        DrawTrackModel trackModel2 = c19ow3.getFeedParam().getTrackModel();
                                        if (trackModel2 != null) {
                                            enterFrom = trackModel2.getEnterFrom();
                                        }
                                        jSONObject2.putOpt("enter_from", enterFrom);
                                        jSONObject2.putOpt("toast_name", "task_finish");
                                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("toast_show", jSONObject2, "com.ss.android.ugc.aweme.ad.feed.detailfeed.game.ui.GameDrawAdPendantPresenter", "com.ss.android.ugc.aweme.ad.feed.detailfeed.game.ui.GameDrawAdPendantPresenter$doneShareReward$1", "onSuccess", "(Lorg/json/JSONObject;)V", "0");
                                    }
                                    c19ow2.getClass();
                                    if (GeckoUtils.checkIsExists("aweme_lite_commerce_widget_resource")) {
                                        try {
                                            C1829550xbK.LIZ(C1138060fc1.LIZ);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.f.det2.gam.ui.gam121", "plrec1awaau", "java/lang/Exception", ProfileManager.VERSION);
                                            CrashlyticsWrapper.logException(e);
                                        }
                                    }
                                    InterfaceC21574319Oo adDetailFeedCallback = c19ow2.getFeedParam().getAdDetailFeedCallback();
                                    if (adDetailFeedCallback != null) {
                                        adDetailFeedCallback.LIZIZ(true, new C969820bEf(1, "DRAW_SEND_REWARD_SUCCESS", 4));
                                        return;
                                    }
                                    return;
                                }
                                c19ow2.Y();
                            }

                            @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback
                            public final void onFailed(int i, String str) throws JSONException {
                                c19ow2.Y();
                            }
                        });
                        return;
                    }
                    return;
                }
                InterfaceC21574319Oo adDetailFeedCallback = c19ow.getFeedParam().getAdDetailFeedCallback();
                if (adDetailFeedCallback == null) {
                    return;
                }
                adDetailFeedCallback.LIZJ(new C969820bEf(5, "DRAW_REWARD_AD_SKIP", 4));
            }
        };
    }
}
