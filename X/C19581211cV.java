package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.SurfaceView;
import android.view.View;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.plugin.PluginState;
import com.bytedance.caijing.sdk.infra.base.api.face.FaceService;
import com.bytedance.caijing.sdk.infra.base.core.support.CJCallback;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.financial.impl.CJVEImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.helper.CJPluginEnsureHelper;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19581211cV implements FaceService {
    public final String a = "CJFaceServiceImpl";
    public final CJPluginEnsureHelper b;

    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final Activity[] getHostActivityStack() {
        try {
            return ActivityStack.getActivityStack();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "getHostActivityStack", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, kotlin.Unit] */
    public C19581211cV() {
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                this.b = new CJPluginEnsureHelper();
                CJHelper.LIZJ().i("CJFaceServiceImpl", "CJPluginEnsureHelper init in dy or else");
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            CJHelper.LIZJ().e(this.a, "CJPluginEnsureHelper init exception");
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlin.Unit] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final void release() {
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            CJVEImpl.LIZJ().release();
            ?? r4 = Unit.INSTANCE;
            callResult.value = r4;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                CJHelper.LIZJ().i(this.a, "VE release onDefault");
                callResult2.value = r4;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            CJHelper.LIZJ().e(this.a, "VE release exception");
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlin.Unit] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final void init(SurfaceView surfaceView) {
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            if (surfaceView != null) {
                CJVEImpl.LIZJ().LIZIZ(surfaceView, 30, new Pair<>(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W)));
            }
            ?? r4 = Unit.INSTANCE;
            callResult.value = r4;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                CJHelper.LIZJ().i(this.a, "VE init onDefault");
                callResult2.value = r4;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "in", "java/lang/Throwable", ProfileManager.VERSION);
            CJHelper.LIZJ().e(this.a, "VE init exception");
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final boolean isExternalTargetSecure(Intent intent, Context context) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return C443460HKj.LIZ(intent, context);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "isExternalTargetSecure", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlin.Unit] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final void initVirtual(List<String> list, FaceService.IFaceServiceCallback<Boolean> iFaceServiceCallback) {
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            CJVEImpl.LIZJ().initVESDK();
            CJVEImpl.LIZJ().LIZ(list, iFaceServiceCallback);
            ?? r4 = Unit.INSTANCE;
            callResult.value = r4;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                if (iFaceServiceCallback != null) {
                    iFaceServiceCallback.callback(Boolean.FALSE);
                }
                CJHelper.LIZJ().i(this.a, "VE initVirtual onDefault");
                callResult2.value = r4;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "invir", "java/lang/Throwable", ProfileManager.VERSION);
            if (iFaceServiceCallback != null) {
                iFaceServiceCallback.callback(Boolean.FALSE);
            }
            CJHelper.LIZJ().e(this.a, "VE initVirtual exception");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0UM7] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final boolean invokeFace(Context ctx, Map<String, String> initMap, final TTCJPayDoFaceLive.TTCJPayFaceLiveCallback callback) {
        C0UM7 c0um7;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(initMap, "initMap");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            HashMap map = new HashMap();
            map.putAll(initMap);
            IAwemeCert.FaceLivenessParams faceLivenessParams = new IAwemeCert.FaceLivenessParams(map, callback.faceGuideBg(), callback.titleIcon(), new IAwemeCert.ICertDialogDependProxy() { // from class: X.1BtT
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertDialogDependProxy
                public final boolean showDialog(IAwemeCert.FaceDetectDialogParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    TTCJPayDoFaceLive.TTCJPayFaceLiveCallback tTCJPayFaceLiveCallback = callback;
                    TTCJPayDoFaceLive.CJPayFaceDialogParams cJPayFaceDialogParams = new TTCJPayDoFaceLive.CJPayFaceDialogParams();
                    cJPayFaceDialogParams.ctx = params.getCtx();
                    cJPayFaceDialogParams.title = params.getTitle();
                    cJPayFaceDialogParams.message = params.getMessage();
                    cJPayFaceDialogParams.positiveLabel = params.getPositiveLabel();
                    cJPayFaceDialogParams.negativeLabel = params.getNegativeLabel();
                    cJPayFaceDialogParams.positiveAction = params.getPositiveAction();
                    cJPayFaceDialogParams.negativeAction = params.getNegativeAction();
                    return tTCJPayFaceLiveCallback.showDialog(cJPayFaceDialogParams);
                }

                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertDialogDependProxy
                public final IAwemeCert.ICertLoadingDialogProxy showloading(Context context, String str) {
                    final TTCJPayDoFaceLive.TTCJPayFaceLiveCallback tTCJPayFaceLiveCallback = callback;
                    return new IAwemeCert.ICertLoadingDialogProxy() { // from class: X.12JT
                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertLoadingDialogProxy
                        public final void dismiss() {
                            tTCJPayFaceLiveCallback.dismissLoading();
                        }

                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.ICertLoadingDialogProxy
                        public final void show() {
                            tTCJPayFaceLiveCallback.showLoading();
                        }
                    };
                }
            }, null, null, true);
            if (callback.uiType() != null && callback.ueType() != null) {
                c0um7 = new IAwemeCert.IFaceDetectViewDelegate() { // from class: X.0UM7
                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectViewDelegate
                    public final Activity getActivity() {
                        return callback.getActivity();
                    }

                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectViewDelegate
                    public final float getRadius() {
                        return callback.getRadius();
                    }

                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectViewDelegate
                    public final float getTranslationY() {
                        return callback.getTranslationY();
                    }

                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectViewDelegate
                    public final IAwemeCert.FaceDetectUiType uiType() {
                        TTCJPayDoFaceLive.CJPayFaceUIType cJPayFaceUITypeUiType = callback.uiType();
                        if (cJPayFaceUITypeUiType != null) {
                            int i = C0UM6.LIZ[cJPayFaceUITypeUiType.ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    return IAwemeCert.FaceDetectUiType.HALF_SCREEN;
                                }
                            } else {
                                return IAwemeCert.FaceDetectUiType.FULL_SCREEN;
                            }
                        }
                        return IAwemeCert.FaceDetectUiType.FULL_SCREEN;
                    }

                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectViewDelegate
                    public final IAwemeCert.FaceDetectUeType ueType() {
                        TTCJPayDoFaceLive.CJPayFaceUEType cJPayFaceUETypeUeType = callback.ueType();
                        if (cJPayFaceUETypeUeType != null) {
                            int i = C0UM6.LIZIZ[cJPayFaceUETypeUeType.ordinal()];
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        return IAwemeCert.FaceDetectUeType.NO_FACE;
                                    }
                                } else {
                                    return IAwemeCert.FaceDetectUeType.VIRTUAL_AVATAR;
                                }
                            } else {
                                return IAwemeCert.FaceDetectUeType.SHOW_FACE;
                            }
                        }
                        return IAwemeCert.FaceDetectUeType.SHOW_FACE;
                    }

                    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectViewDelegate
                    public final void onCreateView(final IAwemeCert.IFaceDetectView iFaceDetectView) {
                        callback.onCreateView(new TTCJPayDoFaceLive.ICJPayFaceView() { // from class: X.0UPC
                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final void onBackPressed() {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    iFaceDetectView2.onBackPressed();
                                }
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final void onPause() {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    iFaceDetectView2.onPause();
                                }
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final void onResume() {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    iFaceDetectView2.onResume();
                                }
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final void release() {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    iFaceDetectView2.release();
                                }
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final View getView() {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    return iFaceDetectView2.getView();
                                }
                                return null;
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final void setCallback(final TTCJPayDoFaceLive.ICJPayFaceViewCallback iCJPayFaceViewCallback) {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    iFaceDetectView2.setCallback(new IAwemeCert.IFaceDetectViewCallback() { // from class: X.0UPB
                                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectViewCallback
                                        public final void onEnd() {
                                            TTCJPayDoFaceLive.ICJPayFaceViewCallback iCJPayFaceViewCallback2 = iCJPayFaceViewCallback;
                                            if (iCJPayFaceViewCallback2 != null) {
                                                iCJPayFaceViewCallback2.onEnd();
                                            }
                                        }
                                    });
                                }
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final void setVeDependency(final TTCJPayDoFaceLive.ICJPayFaceVEDependency iCJPayFaceVEDependency) {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    iFaceDetectView2.setVeDependency(new IAwemeCert.IFaceDetectVEDependency() { // from class: X.0UPF
                                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectVEDependency
                                        public final void release() {
                                            TTCJPayDoFaceLive.ICJPayFaceVEDependency iCJPayFaceVEDependency2 = iCJPayFaceVEDependency;
                                            if (iCJPayFaceVEDependency2 != null) {
                                                iCJPayFaceVEDependency2.release();
                                            }
                                        }

                                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectVEDependency
                                        public final void init(SurfaceView surfaceView) {
                                            TTCJPayDoFaceLive.ICJPayFaceVEDependency iCJPayFaceVEDependency2 = iCJPayFaceVEDependency;
                                            if (iCJPayFaceVEDependency2 != null) {
                                                iCJPayFaceVEDependency2.init(surfaceView);
                                            }
                                        }

                                        @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IFaceDetectVEDependency
                                        public final void setImage(byte[] bArr, int i, int i2) {
                                            TTCJPayDoFaceLive.ICJPayFaceVEDependency iCJPayFaceVEDependency2 = iCJPayFaceVEDependency;
                                            if (iCJPayFaceVEDependency2 != null) {
                                                iCJPayFaceVEDependency2.setImage(bArr, i, i2);
                                            }
                                        }
                                    });
                                }
                            }

                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayDoFaceLive.ICJPayFaceView
                            public final void setSize(int i, int i2) {
                                IAwemeCert.IFaceDetectView iFaceDetectView2 = iFaceDetectView;
                                if (iFaceDetectView2 != null) {
                                    iFaceDetectView2.setSize(i, i2);
                                }
                            }
                        });
                    }
                };
            } else {
                c0um7 = null;
            }
            CertServiceImpl.LJII().LIZLLL(ctx, faceLivenessParams, new IAwemeCert.FaceLiveProxyCallback() { // from class: X.11cW
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
                public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) {
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    String str3 = this.a.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDetectFaceLiveFinish: isSuccess: ");
                    sb.append(z);
                    sb.append(", errorCode: ");
                    sb.append(i);
                    sb.append(", errorMsg: ");
                    sb.append(str);
                    sb.append(", ticket: ");
                    sb.append(str2);
                    aLogServiceLIZJ.i(str3, StringBuilderCache.release(sb));
                    callback.onResult(FaceService.Companion.buildParams(z, i, i2, str, "", str2, jSONObject));
                }
            }, c0um7);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "inv1fac", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, kotlin.Unit] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final void setImage(byte[] bArr, int i, int i2) {
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            if (bArr != null && bArr.length != 0) {
                CJVEImpl.LIZJ().setImage(bArr, i, i2);
            }
            ?? r4 = Unit.INSTANCE;
            callResult.value = r4;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                CallResult callResult2 = callScope.getCallResult();
                CJHelper.LIZJ().i(this.a, "VE setImage onDefault");
                callResult2.value = r4;
            }
            callScope.getCallResult();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjf", "seim", "java/lang/Throwable", ProfileManager.VERSION);
            CJHelper.LIZJ().e(this.a, "VE setImage exception");
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.face.FaceService
    public final void ensurePluginReady(final Context ctx, final CJCallback<PluginState> callback, final String riskSource) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(riskSource, "riskSource");
        final CJPluginEnsureHelper cJPluginEnsureHelper = this.b;
        if (cJPluginEnsureHelper != null) {
            if (cJPluginEnsureHelper.LIZJ.getAndSet(true)) {
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                String str = cJPluginEnsureHelper.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(cJPluginEnsureHelper.LIZ);
                sb.append(": ensurePluginReady---repeat invoke blocked");
                aLogServiceLIZJ.i(str, StringBuilderCache.release(sb));
                return;
            }
            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
            String str2 = cJPluginEnsureHelper.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(cJPluginEnsureHelper.LIZ);
            sb2.append(": ensurePluginReady---begin");
            aLogServiceLIZJ2.i(str2, StringBuilderCache.release(sb2));
            if (!cJPluginEnsureHelper.LIZJ().checkInitialized(true)) {
                ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                String str3 = cJPluginEnsureHelper.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(cJPluginEnsureHelper.LIZ);
                sb3.append(": ensurePluginReady---pluginService checkInitialized false");
                aLogServiceLIZJ3.i(str3, StringBuilderCache.release(sb3));
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.11Ig
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ALogService aLogServiceLIZJ4 = CJHelper.LIZJ();
                        String str4 = cJPluginEnsureHelper.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(cJPluginEnsureHelper.LIZ);
                        sb4.append(": ensurePluginReady---start in main thread");
                        aLogServiceLIZJ4.i(str4, StringBuilderCache.release(sb4));
                        cJPluginEnsureHelper.LIZIZ(ctx, true, callback, riskSource);
                    }
                });
                return;
            }
            ALogService aLogServiceLIZJ4 = CJHelper.LIZJ();
            String str4 = cJPluginEnsureHelper.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(cJPluginEnsureHelper.LIZ);
            sb4.append(": ensurePluginReady---pluginService checkInitialized true");
            aLogServiceLIZJ4.i(str4, StringBuilderCache.release(sb4));
            cJPluginEnsureHelper.LIZIZ(ctx, false, callback, riskSource);
            return;
        }
        FaceService.Companion companion = FaceService.Companion;
        Object first = companion.getFACE_PLUGIN_ENSURE_INIT_EXCEPTION().first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        int iIntValue = ((Number) first).intValue();
        Object second = companion.getFACE_PLUGIN_ENSURE_INIT_EXCEPTION().second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        callback.onResult(new CJResult<>(iIntValue, (String) second, null));
    }
}
