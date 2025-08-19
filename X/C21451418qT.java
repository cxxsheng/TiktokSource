package X;

import android.text.TextUtils;
import com.bytedance.android.ad.rewarded.bid.listener.UnionVideoAdRequestListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.ExcitingVideoListener;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.Response;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.sdk.IAdRequestListener;
import com.ss.android.excitingvideo.sdk.InnerVideoAd;
import com.ss.android.excitingvideo.sdk.PreloadRequestManager;
import com.ss.android.excitingvideo.sdk.PreloadRequestManager$tryUsePreloadedAd$1;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.excitingvideo.view.LoadingDialogFragment;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21451418qT {
    public static void LIZJ(final BaseRequestModel baseRequestModel, final ExcitingVideoListener excitingVideoListener, final String str, final UnionVideoAdRequestListener unionVideoAdRequestListener) {
        final C21451218qR c21451218qR;
        C21434218nh inspireAdPreloadModel;
        final ExcitingAdParamsModel paramsModel = baseRequestModel.getAdParamsModel();
        CoroutineScope coroutineScope = PreloadRequestManager.LIZ;
        Intrinsics.checkNotNullParameter(paramsModel, "paramsModel");
        VideoCacheModel videoCacheModel = InnerVideoAd.inst().getVideoCacheModel(paramsModel.getAdFrom(), paramsModel.getCreatorId());
        if (videoCacheModel != null && (inspireAdPreloadModel = videoCacheModel.getInspireAdPreloadModel()) != null && inspireAdPreloadModel.LIZ()) {
            if (excitingVideoListener != null) {
                excitingVideoListener.onSuccess();
            }
        } else {
            if (!PreloadRequestManager.LIZJ.contains(ExtensionsKt.getCacheKey(paramsModel))) {
                if (!TextUtils.isEmpty(str) && unionVideoAdRequestListener != null) {
                    c21451218qR = new C21451218qR(baseRequestModel, str, unionVideoAdRequestListener) { // from class: X.18qV
                        public final String LIZ;
                        public final UnionVideoAdRequestListener LIZIZ;

                        @Override // X.C21451218qR, com.ss.android.excitingvideo.network.BaseRequest
                        public final void handleParams() throws JSONException {
                            super.handleParams();
                            if (this.LIZ.length() > 0) {
                                Map<String, String> mRequestMap = this.mRequestMap;
                                Intrinsics.checkNotNullExpressionValue(mRequestMap, "mRequestMap");
                                mRequestMap.put("union_token", this.LIZ);
                            }
                        }

                        @Override // com.ss.android.excitingvideo.network.BaseRequest
                        public final void handleFail(Response response, IAdRequestListener iAdRequestListener) {
                            Integer numValueOf;
                            UnionVideoAdRequestListener unionVideoAdRequestListener2 = this.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("code = ");
                            String errorMessage = null;
                            if (response != null) {
                                numValueOf = Integer.valueOf(response.getErrorCode());
                            } else {
                                numValueOf = null;
                            }
                            sb.append(numValueOf);
                            sb.append(" msg = ");
                            if (response != null) {
                                errorMessage = response.getErrorMessage();
                            }
                            sb.append(errorMessage);
                            unionVideoAdRequestListener2.onFailed(-3, StringBuilderCache.release(sb));
                            super.handleFail(response, iAdRequestListener);
                        }

                        @Override // com.ss.android.excitingvideo.network.BaseRequest
                        public final void handleResponse(Response response, IAdRequestListener iAdRequestListener) {
                            JSONObject jSONObjectOptJSONObject;
                            if (response != null && response.isSuccessful()) {
                                try {
                                    JSONArray jSONArrayOptJSONArray = new JSONObject(response.getHttpBody()).optJSONArray("ad_item");
                                    String strOptString = null;
                                    if (jSONArrayOptJSONArray != null) {
                                        jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                                        if (jSONObjectOptJSONObject != null) {
                                            strOptString = jSONObjectOptJSONObject.optString("ad_channel");
                                        }
                                    } else {
                                        jSONObjectOptJSONObject = null;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onResponse: ad_channel = ");
                                    sb.append(strOptString);
                                    RewardLogUtils.debug(StringBuilderCache.release(sb));
                                    if (Intrinsics.areEqual(strOptString, "union")) {
                                        String rawData = jSONObjectOptJSONObject.optString("raw_data");
                                        Intrinsics.checkNotNullExpressionValue(rawData, "rawData");
                                        if (rawData.length() > 0) {
                                            this.LIZIZ.onSuccess(rawData);
                                        } else {
                                            this.LIZIZ.onFailed(-2, "raw_data is not existed");
                                        }
                                        BaseAd baseAd = new BaseAd();
                                        baseAd.setAdChannel("union");
                                        baseAd.setRequestId(response.getRequestId());
                                        ExcitingSdkMonitorUtils.monitorAdRequest(this, 1, 0, null, baseAd, 1, 1, false);
                                        LoadingDialogFragment.Companion.getClass();
                                        C21456118rE.LIZ();
                                        return;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.bid.n.InspireVideoBidRequest", "hres1", "java/lang/Exception", ProfileManager.VERSION);
                                    RewardLogUtils.error("onResponse: error", e);
                                }
                            }
                            super.handleResponse(response, iAdRequestListener);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(baseRequestModel);
                            Intrinsics.checkNotNullParameter(baseRequestModel, "baseRequestModel");
                            Intrinsics.checkNotNullParameter(str, "unionToken");
                            Intrinsics.checkNotNullParameter(unionVideoAdRequestListener, "unionVideoAdRequestListener");
                            this.LIZ = str;
                            this.LIZIZ = unionVideoAdRequestListener;
                        }
                    };
                } else {
                    c21451218qR = new C21451218qR(baseRequestModel);
                }
                final boolean zIsPreload = paramsModel.isPreload();
                LoadingDialogFragment.Companion.getClass();
                C21456118rE.LIZJ(paramsModel);
                c21451218qR.setAdRequestListener(new IAdRequestListener() { // from class: X.18qU
                    @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                    public final void success(List<BaseAd> list, Response response) throws JSONException {
                        LoadingDialogFragment.Companion.getClass();
                        C21456118rE.LIZ();
                        C21451418qT.LIZ(c21451218qR, paramsModel, list, excitingVideoListener, response);
                        ExcitingVideoListener excitingVideoListener2 = excitingVideoListener;
                        if (excitingVideoListener2 != null) {
                            excitingVideoListener2.onSuccess();
                        }
                    }

                    @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
                    public final void error(int i, String str2, JSONObject jSONObject, Response response) throws JSONException {
                        LoadingDialogFragment.Companion.getClass();
                        C21456118rE.LIZ();
                        ExcitingSdkMonitorUtils.monitorAdRequestError(c21451218qR, i, str2, jSONObject, 1, zIsPreload);
                        ExcitingVideoListener excitingVideoListener2 = excitingVideoListener;
                        if (excitingVideoListener2 != null) {
                            if (excitingVideoListener2 instanceof InterfaceC21320818Pb) {
                                ((InterfaceC21320818Pb) excitingVideoListener2).onError(i, str2, jSONObject);
                            } else {
                                excitingVideoListener2.onError(i, str2);
                            }
                        }
                    }
                });
                c21451218qR.execute();
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(PreloadRequestManager.LIZ, null, null, new PreloadRequestManager$tryUsePreloadedAd$1(excitingVideoListener, paramsModel, null), 3, null);
        }
    }

    public static void LIZIZ(BaseRequestModel baseRequestModel, final VideoCacheModel videoCacheModel, final InterfaceC21432118nM interfaceC21432118nM, final C21434418nj c21434418nj, C18O4 c18o4) {
        final C21451218qR c21451218qR;
        final ExcitingAdParamsModel adParamsModel = baseRequestModel.getAdParamsModel();
        final IRewardCompleteListener rewardCompleteListener = videoCacheModel.getRewardCompleteListener();
        final INextRewardListener nextRewardListener = videoCacheModel.getNextRewardListener();
        videoCacheModel.getChangeRewardListener();
        videoCacheModel.getCurrentRewardInfoListener();
        final ExcitingVideoListener videoListener = videoCacheModel.getVideoListener();
        if (c18o4 != null) {
            c21451218qR = new C21451118qQ(baseRequestModel, c18o4);
        } else {
            c21451218qR = new C21451218qR(baseRequestModel);
        }
        baseRequestModel.LIZIZ = videoCacheModel.getShowTimes() + 1;
        int showTimesWithoutChangeAd = videoCacheModel.getShowTimesWithoutChangeAd();
        if (TextUtils.equals(adParamsModel.getCreatorScene(), ProfileManager.VERSION)) {
            showTimesWithoutChangeAd++;
        }
        baseRequestModel.LIZJ = showTimesWithoutChangeAd;
        final boolean zIsPreload = adParamsModel.isPreload();
        if (c21434418nj != null) {
            c21434418nj.LIZIZ(1, false);
        }
        c21451218qR.setAdRequestListener(new IAdRequestListener() { // from class: X.18qW
            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void success(List<BaseAd> list, Response response) throws JSONException {
                VideoCacheModel videoCacheModelLIZ = C21451418qT.LIZ(c21451218qR, adParamsModel, list, videoListener, response);
                if (videoCacheModelLIZ != null) {
                    videoCacheModelLIZ.setSendRewardInTime(videoCacheModel.getSendRewardInTime());
                    videoCacheModelLIZ.setRewardCompleteListener(rewardCompleteListener);
                    videoCacheModelLIZ.setNextRewardListener(nextRewardListener);
                    videoCacheModelLIZ.setChangeRewardListener(null);
                    videoCacheModelLIZ.setCurrentRewardInfoListener(null);
                    videoCacheModelLIZ.setJsEventListener(videoCacheModel.getJsEventListener());
                    videoCacheModelLIZ.transmitNextRewardContext(videoCacheModel);
                    if (ProfileManager.VERSION.equals(adParamsModel.getCreatorScene())) {
                        videoCacheModelLIZ.setShowTimesWithoutChangeAd(videoCacheModel.getShowTimesWithoutChangeAd() + 1);
                    } else if ("2".equals(adParamsModel.getCreatorScene())) {
                        videoCacheModelLIZ.setShowTimesWithoutChangeAd(videoCacheModel.getShowTimesWithoutChangeAd());
                        videoCacheModelLIZ.setOneStageModel(videoCacheModel.getOneStageModel());
                    }
                    videoCacheModelLIZ.setShowTimes(videoCacheModel.getShowTimes() + 1);
                    C21434418nj c21434418nj2 = c21434418nj;
                    if (c21434418nj2 != null) {
                        c21434418nj2.LIZIZ(2, true);
                    }
                    interfaceC21432118nM.LIZ(videoCacheModelLIZ);
                }
            }

            @Override // com.ss.android.excitingvideo.sdk.IAdRequestListener
            public final void error(int i, String str, JSONObject jSONObject, Response response) throws JSONException {
                ExcitingSdkMonitorUtils.monitorAdRequestError(c21451218qR, i, str, jSONObject, 1, zIsPreload);
                C21434418nj c21434418nj2 = c21434418nj;
                if (c21434418nj2 != null) {
                    c21434418nj2.LIZIZ(2, false);
                }
                InterfaceC21432118nM interfaceC21432118nM2 = interfaceC21432118nM;
                if (interfaceC21432118nM2 != null) {
                    if (interfaceC21432118nM2 instanceof InterfaceC21320818Pb) {
                        ((InterfaceC21320818Pb) interfaceC21432118nM2).onError(i, str, jSONObject);
                    } else {
                        interfaceC21432118nM2.onError(i, str);
                    }
                }
            }
        });
        c21451218qR.execute();
    }

    public static VideoCacheModel LIZ(C21451218qR c21451218qR, ExcitingAdParamsModel excitingAdParamsModel, List<BaseAd> list, ExcitingVideoListener excitingVideoListener, Response response) throws JSONException {
        C21451818qX c21451818qX;
        BaseAd baseAd = list.get(0);
        VideoCacheModel videoCacheModelBuild = null;
        if ((baseAd instanceof VideoAd) && (!(c21451218qR instanceof C21452118qa) || !"4".equals(excitingAdParamsModel.getCreatorScene()))) {
            VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
            ArrayList arrayList = new ArrayList();
            for (BaseAd baseAd2 : list) {
                if (baseAd2 instanceof VideoAd) {
                    arrayList.add(baseAd2);
                }
            }
            builder.videoAdList(arrayList);
            builder.videoListener(excitingVideoListener);
            videoCacheModelBuild = builder.build();
            if (response != null && response.getHttpBody() != null && (c21451818qX = (C21451818qX) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), response.getHttpBody(), C21451818qX.class)) != null) {
                if (c21451818qX.LIZIZ() != null) {
                    videoCacheModelBuild.setDrawExtraStyleTemplate(c21451818qX.LIZIZ());
                }
                videoCacheModelBuild.setDrawContextInfo(c21451818qX.LIZ());
                videoCacheModelBuild.setInspireAdPreloadModel(new C21434218nh(c21451818qX.LJ()));
                int iLJFF = c21451818qX.LJFF();
                if (baseAd != null) {
                    baseAd.getLogExtra();
                    baseAd.getSortedEcpm();
                }
                VideoAd videoAd = (VideoAd) baseAd;
                if (videoAd != null) {
                    videoAd.getInspireTime();
                }
                videoCacheModelBuild.setOneStageModel(new C18O6(iLJFF, new C1758450vke(c21451818qX.LIZJ(), c21451818qX.LIZLLL())));
            }
            InnerVideoAd.inst().saveVideoCacheModel(excitingAdParamsModel.getAdFrom(), excitingAdParamsModel.getCreatorId(), videoCacheModelBuild);
            InnerVideoAd.inst().setVideoCacheModel(videoCacheModelBuild);
        }
        for (BaseAd baseAd3 : list) {
            baseAd3.getMonitorParams().setDataReceivedCurTime(System.currentTimeMillis());
            ExcitingSdkMonitorUtils.monitorAdRequest(c21451218qR, 1, 0, null, baseAd3, list.size(), 1, excitingAdParamsModel.isPreload());
        }
        return videoCacheModelBuild;
    }
}
