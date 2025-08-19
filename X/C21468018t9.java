package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.jsbridge.IJsBridge;
import com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.morereward.INextRewardListener;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import com.ss.android.excitingvideo.utils.GsonUtil;
import com.ss.android.excitingvideo.utils.GsonUtilKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18t9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21468018t9 extends AbstractC21469718tQ {
    public final String a;
    public final C21468118tA b;

    @Override // X.AbstractC21469718tQ, X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC21469718tQ
    public final IJsBridgeMethod LIZIZ() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.18tA] */
    public C21468018t9(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "showRewardVideoAd";
        this.b = new IJsBridgeMethod() { // from class: X.18tA
            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
            public final String getName() {
                return "showRewardVideoAd";
            }

            @Override // com.ss.android.excitingvideo.jsbridge.IJsBridgeMethod
            public final void handle(JSONObject jSONObject, IJsBridge jsBridge) {
                Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
                if (jSONObject == null) {
                    LIZ(this, jsBridge, "params are empty");
                    return;
                }
                try {
                    LIZIZ(jSONObject, jsBridge);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.exc.j.ShowRewardVideoAdMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("catch exception: ");
                    sb.append(e.getMessage());
                    LIZ(this, jsBridge, StringBuilderCache.release(sb));
                }
            }

            public final void LIZIZ(final JSONObject jSONObject, final IJsBridge iJsBridge) {
                JSONObject jSONObjectLIZJ;
                final C21468318tC c21468318tC = (C21468318tC) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C21468318tC.class);
                if (!c21468318tC.LJFF()) {
                    LIZ(this, iJsBridge, "params are invalid");
                    return;
                }
                ExcitingAdParamsModel.Builder builder = new ExcitingAdParamsModel.Builder();
                builder.setAdFrom(c21468318tC.LIZ());
                builder.setCreatorId(c21468318tC.LIZJ());
                builder.setRitIdentity(c21468318tC.LJ());
                builder.setJsonExtra(jSONObject);
                builder.setRewardExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                JsonObject jsonObjectLIZIZ = c21468318tC.LIZIZ();
                if (jsonObjectLIZIZ != null) {
                    jSONObjectLIZJ = GsonUtilKt.LIZJ(jsonObjectLIZIZ);
                } else {
                    jSONObjectLIZJ = null;
                }
                builder.setBusinessExtraData(jSONObjectLIZJ);
                builder.setEnableRewardOneMore(true);
                final ExcitingAdParamsModel excitingAdParamsModelBuild = builder.build();
                ExcitingVideoAd.requestExcitingVideo(excitingAdParamsModelBuild, new InterfaceC21320818Pb() { // from class: X.18tB
                    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
                    public final void onComplete(int i, int i2, int i3) {
                    }

                    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
                    public final void onSuccess() {
                        INextRewardListener iNextRewardListener;
                        C2076107y0 c2076107y0LIZLLL = c21468318tC.LIZLLL();
                        if (c2076107y0LIZLLL != null) {
                            JSONObject jSONObject2 = jSONObject;
                            while (c2076107y0LIZLLL.LIZJ().size() < c2076107y0LIZLLL.LIZ()) {
                                c2076107y0LIZLLL.LIZJ().add(c2076107y0LIZLLL.LIZJ().get(0));
                            }
                            List<String> listLIZJ = c2076107y0LIZLLL.LIZJ();
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsbParams.toString()");
                            iNextRewardListener = new INextRewardListener(listLIZJ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString) { // from class: X.18PK
                                public final List<String> LIZ;
                                public final String LIZIZ;

                                @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
                                public final INextRewardListener.IRequestNextInspireCallback getNextInspireCallback(INextRewardListener.RequestParams requestParams) {
                                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                                    return new INextRewardListener.IRequestNextInspireCallback() { // from class: X.18PL
                                        @Override // com.ss.android.excitingvideo.morereward.INextRewardListener.IRequestNextInspireCallback
                                        public final void onError(int i, String str) {
                                        }
                                    };
                                }

                                {
                                    Intrinsics.checkNotNullParameter(listLIZJ, "titles");
                                    Intrinsics.checkNotNullParameter(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "rewardExtra");
                                    this.LIZ = listLIZJ;
                                    this.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                }

                                @Override // com.ss.android.excitingvideo.morereward.INextRewardListener
                                public final void requestNextRewardInfo(INextRewardListener.RequestParams requestParams, INextRewardListener.IRewardInfoCallback callback) {
                                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    if (requestParams.getRewardedTimes() < this.LIZ.size()) {
                                        INextRewardListener.ResultParams resultParams = new INextRewardListener.ResultParams();
                                        resultParams.setHasNextReward(true);
                                        resultParams.setRewardedTimes(requestParams.getRewardedTimes());
                                        resultParams.setTitle(this.LIZ.get(requestParams.getRewardedTimes()));
                                        resultParams.LJFF = this.LIZIZ;
                                        callback.onSuccess(resultParams);
                                        return;
                                    }
                                    INextRewardListener.ResultParams resultParams2 = new INextRewardListener.ResultParams();
                                    resultParams2.setHasNextReward(false);
                                    callback.onSuccess(resultParams2);
                                }
                            };
                        } else {
                            iNextRewardListener = null;
                        }
                        ExcitingAdParamsModel paramsModel = excitingAdParamsModelBuild;
                        Intrinsics.checkNotNullExpressionValue(paramsModel, "paramsModel");
                        ExcitingVideoConfig excitingVideoConfig = new ExcitingVideoConfig(paramsModel, iJsBridge.getContext(), iNextRewardListener, 8);
                        final C21468118tA c21468118tA = this.LIZ;
                        final IJsBridge iJsBridge2 = iJsBridge;
                        ExcitingVideoAd.startExcitingVideo(excitingVideoConfig, new IRewardCompleteListener() { // from class: X.18tD
                            public int LIZ;

                            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                            public final void onDestroy() {
                                C21468118tA c21468118tA2 = c21468118tA;
                                IJsBridge iJsBridge3 = iJsBridge2;
                                int i = this.LIZ;
                                c21468118tA2.getClass();
                                iJsBridge3.invokeJsCallback(GsonUtilKt.LIZJ(new C404680Fn5(1, "", new C404690Fn6(1, i, null, null))));
                            }

                            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                            public final void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams completeParams) {
                                Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                                if (i != 2 && i != 4) {
                                    return;
                                }
                                this.LIZ = completeParams.LJFF;
                            }
                        });
                    }

                    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
                    public final void onError(int i, String str) {
                        onError(i, str, null);
                    }

                    @Override // X.InterfaceC21320818Pb
                    public final void onError(int i, String str, JSONObject jSONObject2) {
                        C21468118tA c21468118tA = this.LIZ;
                        IJsBridge iJsBridge2 = iJsBridge;
                        Integer numValueOf = Integer.valueOf(i);
                        c21468118tA.getClass();
                        iJsBridge2.invokeJsCallback(GsonUtilKt.LIZJ(new C404680Fn5(1, "request ad error", new C404690Fn6(0, 0, numValueOf, str))));
                    }
                });
            }

            public static void LIZ(C21468118tA c21468118tA, IJsBridge iJsBridge, String str) {
                c21468118tA.getClass();
                iJsBridge.invokeJsCallback(GsonUtilKt.LIZJ(new C404680Fn5(0, str, new C404690Fn6(0, 0, null, null))));
            }
        };
    }
}
