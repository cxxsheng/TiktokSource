package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.BaseRequestModel;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.reward.RewardOneMoreManager;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21432618nR {
    public final C21433118nW LIZ;
    public final ConcurrentSkipListSet<Long> LIZIZ;

    public C21432618nR(C21433118nW rewardOnceMoreAdParams) {
        Intrinsics.checkNotNullParameter(rewardOnceMoreAdParams, "rewardOnceMoreAdParams");
        this.LIZ = rewardOnceMoreAdParams;
        this.LIZIZ = new ConcurrentSkipListSet<>();
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [X.18nO] */
    public final void LIZ(final VideoCacheModel videoCacheModel) throws JSONException {
        VideoAd videoAd;
        Integer numValueOf;
        boolean z;
        SdkAbTestParams sdkAbTestParams;
        SdkAbTestParams sdkAbTestParams2;
        SdkAbTestParams sdkAbTestParams3;
        if (videoCacheModel != null && (videoAd = videoCacheModel.getVideoAd()) != null) {
            if (!this.LIZIZ.add(Long.valueOf(videoAd.getId()))) {
                return;
            }
            VideoAd videoAd2 = videoCacheModel.getVideoAd();
            boolean z2 = true;
            if (videoAd2 != null && (sdkAbTestParams3 = videoAd2.getSdkAbTestParams()) != null && sdkAbTestParams3.LJIIZILJ()) {
                return;
            }
            VideoAd videoAd3 = videoCacheModel.getVideoAd();
            if (videoAd3 != null && (sdkAbTestParams2 = videoAd3.getSdkAbTestParams()) != null && sdkAbTestParams2.LJIJ()) {
                return;
            }
            VideoAd videoAd4 = videoCacheModel.getVideoAd();
            if (videoAd4 != null && (sdkAbTestParams = videoAd4.getSdkAbTestParams()) != null) {
                numValueOf = Integer.valueOf(sdkAbTestParams.LJJIIZI());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    C21433118nW c21433118nW = this.LIZ;
                    String strLIZ = C21432518nQ.LIZ();
                    if (strLIZ != null) {
                        JSONObject jSONObjectLIZIZ = C21458118rY.LIZIZ(c21433118nW, videoCacheModel);
                        ExtensionsKt.safePut(jSONObjectLIZIZ, "algorithm_type", "label");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pitaya label input data = ");
                        sb.append(jSONObjectLIZIZ);
                        RewardLogUtils.debug(StringBuilderCache.release(sb));
                        IAdPitayaDepend iAdPitayaDepend = (IAdPitayaDepend) BDASdkServiceManager.Companion.getService(IAdPitayaDepend.class, null);
                        if (iAdPitayaDepend != null) {
                            iAdPitayaDepend.inference(strLIZ, new C912990Zl0(6), new InterfaceC21432918nU() { // from class: X.18nT
                                @Override // X.InterfaceC21432918nU
                                public final void LIZ(boolean z3, C475110IdO c475110IdO, JSONObject jSONObject, C778940UaH c778940UaH) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("next reward CTR label: success = ");
                                    sb2.append(z3);
                                    sb2.append(", error = ");
                                    sb2.append(c475110IdO);
                                    sb2.append(", outputData = ");
                                    sb2.append(jSONObject);
                                    sb2.append(", packageInfo = ");
                                    sb2.append(c778940UaH);
                                    RewardLogUtils.debug(StringBuilderCache.release(sb2));
                                }
                            }, jSONObjectLIZIZ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() != 3) {
                    return;
                }
                C21433118nW c21433118nW2 = this.LIZ;
                final ?? r2 = new InterfaceC959410axs() { // from class: X.18nO
                    @Override // X.InterfaceC959410axs
                    public final void LIZ(C959390axq result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        if (result.LIZIZ) {
                            VideoCacheModel videoCacheModel2 = videoCacheModel;
                            C21433118nW c21433118nW3 = this.LIZ;
                            if (videoCacheModel2 != null && c21433118nW3 != null) {
                                try {
                                    if (c21433118nW3.LJII.LIZ <= 0) {
                                        c21433118nW3.LJ();
                                        ExcitingAdParamsModel.Builder builderLJ = RewardOneMoreManager.LJ(c21433118nW3, videoCacheModel2);
                                        builderLJ.setIsPreload(true);
                                        builderLJ.setCreatorScene(ProfileManager.VERSION);
                                        ExcitingAdParamsModel adParamsModel = builderLJ.build();
                                        Intrinsics.checkNotNullExpressionValue(adParamsModel, "adParamsModel");
                                        C21451418qT.LIZIZ(new BaseRequestModel(adParamsModel), videoCacheModel2, new InterfaceC21432118nM() { // from class: X.18nP
                                            @Override // X.InterfaceC21432118nM
                                            public final void LIZ(VideoCacheModel videoCacheModel3) {
                                                Intrinsics.checkNotNullParameter(videoCacheModel3, "videoCacheModel");
                                            }

                                            @Override // X.InterfaceC21432118nM
                                            public final void onError(int i, String str) {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("AI preload reward ad error: code = ");
                                                sb2.append(i);
                                                sb2.append(", msg = ");
                                                sb2.append(str);
                                                RewardLogUtils.error(StringBuilderCache.release(sb2));
                                            }
                                        }, c21433118nW3.LJFF, null);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.exc.reward.RewardOneMoreManager", "requestPreloadRewardAd", "java/lang/Exception", ProfileManager.VERSION);
                                    ExcitingSdkMonitorUtils.monitorLynxJsBridgeError(videoCacheModel2.getVideoAd(), 30, e.toString(), e, 1);
                                    RewardLogUtils.debug(e.getMessage());
                                    return;
                                }
                            }
                            return;
                        }
                        RewardLogUtils.debug("should not preload reward ad");
                    }
                };
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final String strLIZ2 = C21432518nQ.LIZ();
                BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
                Object service = companion.getService(IAdPitayaDepend.class, null);
                if (service != null && strLIZ2 != null) {
                    JSONObject jSONObjectLIZIZ2 = C21458118rY.LIZIZ(c21433118nW2, videoCacheModel);
                    ExtensionsKt.safePut(jSONObjectLIZIZ2, "algorithm_type", "inference");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pitaya inference input data = ");
                    sb2.append(jSONObjectLIZIZ2);
                    RewardLogUtils.debug(StringBuilderCache.release(sb2));
                    IAdPitayaDepend iAdPitayaDepend2 = (IAdPitayaDepend) companion.getService(IAdPitayaDepend.class, null);
                    if (iAdPitayaDepend2 == null) {
                        return;
                    }
                    iAdPitayaDepend2.inference(strLIZ2, new C912990Zl0(6), new InterfaceC21432918nU() { // from class: X.18nS
                        @Override // X.InterfaceC21432918nU
                        public final void LIZ(boolean z3, C475110IdO c475110IdO, JSONObject jSONObject, C778940UaH c778940UaH) throws JSONException {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            int i;
                            VideoAd videoAd5 = videoCacheModel.getVideoAd();
                            String str = strLIZ2;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            String str2 = null;
                            if (jSONObject != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                            boolean zOptBoolean = false;
                            if (c475110IdO != null) {
                                i = c475110IdO.LIZIZ;
                                str2 = c475110IdO.LIZLLL;
                            } else {
                                i = 0;
                            }
                            ExcitingSdkMonitorUtils.monitorPTYInference(videoAd5, str, z3, jCurrentTimeMillis2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, i, str2);
                            if (c475110IdO != null) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("next reward CTR inference error: ");
                                sb3.append(c475110IdO);
                                RewardLogUtils.error(StringBuilderCache.release(sb3));
                            }
                            if (jSONObject != null) {
                                zOptBoolean = jSONObject.optBoolean("should_preload");
                            }
                            double dOptDouble = -1.0d;
                            if (z3 && jSONObject != null) {
                                dOptDouble = jSONObject.optDouble("predict_score", -1.0d);
                            }
                            r2.LIZ(new C959390axq(z3, dOptDouble, zOptBoolean));
                        }
                    }, jSONObjectLIZIZ2);
                    return;
                }
                r2.LIZ(new C959390axq(false, -1.0d, false));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Pitaya inference failed: videoCacheModel is null = ");
                sb3.append(false);
                sb3.append(";ptyImpl is null = ");
                if (service == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb3.append(z);
                sb3.append(";businessName is null = ");
                if (strLIZ2 != null) {
                    z2 = false;
                }
                sb3.append(z2);
                sb3.append(';');
                String strRelease = StringBuilderCache.release(sb3);
                ExcitingSdkMonitorUtils.monitorPTYInference(videoCacheModel.getVideoAd(), strLIZ2, false, System.currentTimeMillis() - jCurrentTimeMillis, null, -1, strRelease);
                RewardLogUtils.error(strRelease);
            }
        }
    }
}
