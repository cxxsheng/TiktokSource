package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.lynx.api.LiveLifeCountDownUI;
import com.bytedance.locallife.live.lynx.impl.lynxui.LiveLifeAtmosphereViewUI;
import com.bytedance.locallife.live.lynx.impl.lynxui.LiveLifeDynamicImageUI;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.lynx.hybrid.base.HybridKitError;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import com.bytedance.lynx.service.api.ILynxKitService;
import com.bytedance.lynx.service.impl.LynxKitInitParamWrapper;
import com.bytedance.lynx.service.model.ILynxKitInitParam;
import com.bytedance.lynx.service.model.ILynxViewClient;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.behavior.ui.LynxUI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Fzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329401Fzz implements InterfaceC2321561FnL {
    public final InterfaceC2329381Fzx LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final int LIZLLL;
    public final IKitView LJ;
    public Map<String, Object> LJFF;
    public String LJI;
    public int LJII;
    public final ILynxKitInitParam LJIIIIZZ;

    @Override // X.InterfaceC2321561FnL
    public final View getView() {
        IKitView iKitView = this.LJ;
        if (iKitView != null) {
            return iKitView.realView();
        }
        return null;
    }

    @Override // X.InterfaceC2321561FnL
    public final void release() {
        TypefaceCache.removeLazyProvider(C1563920qgt.LIZ);
        IKitView iKitView = this.LJ;
        if (iKitView != null) {
            IKitView.DefaultImpls.destroy$default(iKitView, false, 1, null);
        }
    }

    @Override // X.InterfaceC2321561FnL
    public final void updateGlobalProps() {
        IKitView iKitView = this.LJ;
        if (iKitView != null) {
            iKitView.updateGlobalPropsByIncrement(LIZIZ());
        }
    }

    @Override // X.InterfaceC2321561FnL
    public final String getContainerId() {
        HybridContext hybridContext;
        String containerId;
        IKitView iKitView = this.LJ;
        if (iKitView == null || (hybridContext = iKitView.getHybridContext()) == null || (containerId = hybridContext.getContainerId()) == null) {
            return "";
        }
        return containerId;
    }

    public final Map<String, Object> LIZIZ() {
        Object obj;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("screenWidth", Integer.valueOf(C2321321Fmx.LJFF(C1555340qT3.LIZIZ())));
        pairArr[1] = TuplesKt.to("screenHeight", Integer.valueOf(C2321321Fmx.LJFF(C1555340qT3.LIZ())));
        int i = C1G03.LIZ;
        boolean zIsPad = HostServiceUtilsKt.LJIJ().isPad();
        String str = ProfileManager.VERSION;
        if (!zIsPad) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("isPad", obj);
        if (!HostServiceUtilsKt.LJIJ().isFoldDevice()) {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("isFold", str);
        pairArr[4] = TuplesKt.to("foldStatus", Integer.valueOf(C1G03.LIZIZ(this.LIZJ)));
        pairArr[5] = TuplesKt.to("shelfWidth", Integer.valueOf(C2321321Fmx.LJFF(C1G03.LIZ(this.LIZJ))));
        pairArr[6] = TuplesKt.to("shelfHeight", Integer.valueOf(C2321321Fmx.LJFF(C1G03.LIZJ(this.LIZJ))));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // X.InterfaceC2321561FnL
    public void onEvent(String name, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        IKitView iKitView = this.LJ;
        if (iKitView != null) {
            iKitView.LJ(name, list);
        }
    }

    public final void LIZJ(String str, String str2) {
        if (this.LJII == 3) {
            return;
        }
        this.LJII = 3;
        this.LJI = null;
        InterfaceC2329381Fzx interfaceC2329381Fzx = this.LIZ;
        if (interfaceC2329381Fzx != null) {
            interfaceC2329381Fzx.onFail(str, str2);
        }
    }

    @Override // X.InterfaceC2321561FnL
    public final void LIZ(String str, Map<String, Object> map) {
        if (this.LJ == null) {
            LIZJ("lynx init error", null);
        }
        if (str != null && str.length() != 0) {
            this.LJFF = map;
            if (Intrinsics.areEqual(this.LJI, str)) {
                if (map != null) {
                    System.currentTimeMillis();
                    IKitView iKitView = this.LJ;
                    if (iKitView != null) {
                        iKitView.updateData(map);
                        return;
                    }
                    return;
                }
                return;
            }
            this.LJII = 1;
            this.LJFF = map;
            System.currentTimeMillis();
            IKitView iKitView2 = this.LJ;
            if (iKitView2 == null) {
                return;
            }
            iKitView2.load(str);
        }
    }

    public C2329401Fzz(C2321551FnK c2321551FnK, String url, Context context, int i) {
        ILynxKitInitParam lynxKitInitParamWrapper;
        HybridSchemaParam hybridSchemaParamLJIIIIZZ;
        final boolean z;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c2321551FnK;
        this.LIZIZ = url;
        this.LIZJ = context;
        this.LIZLLL = i;
        System.currentTimeMillis();
        ILynxKitService iLynxKitServiceLJFF = ((InterfaceC2329271Fzm) LiveLifeSaaSUtil.LJIILIIL.getValue()).LJFF();
        if ((iLynxKitServiceLJFF instanceof ILynxKitService) && iLynxKitServiceLJFF != null) {
            iLynxKitServiceLJFF.ensureInitializeLynxService();
            try {
                lynxKitInitParamWrapper = iLynxKitServiceLJFF.getLynxKitInitParamsInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.ly.im.liv463", "<i", "java/lang/Exception", ProfileManager.VERSION);
                lynxKitInitParamWrapper = new LynxKitInitParamWrapper(0);
            }
            this.LJIIIIZZ = lynxKitInitParamWrapper;
            if (lynxKitInitParamWrapper != null) {
                lynxKitInitParamWrapper.LJIIJJI(HybridKitType.LYNX);
                Uri uri = Uri.parse(this.LIZIZ);
                lynxKitInitParamWrapper.setLoadUri(uri);
                HashMap map = new HashMap();
                map.put("setEnableJSRuntime", CollectionsKt__CollectionsJVMKt.listOf(Boolean.FALSE));
                map.put("addBehaviors", CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new Behavior[]{new Behavior() { // from class: X.1GvU
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        if (lynxContext != null) {
                            return new LiveLifeCountDownUI(lynxContext);
                        }
                        LynxUI<?> lynxUICreateUI = super.createUI(lynxContext);
                        Intrinsics.checkNotNullExpressionValue(lynxUICreateUI, "{\n                      …                        }");
                        return lynxUICreateUI;
                    }
                }, new Behavior() { // from class: X.1En4
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        if (lynxContext != null) {
                            return new LiveLifeDynamicImageUI(lynxContext);
                        }
                        LynxUI<?> lynxUICreateUI = super.createUI(lynxContext);
                        Intrinsics.checkNotNullExpressionValue(lynxUICreateUI, "{\n                      …                        }");
                        return lynxUICreateUI;
                    }
                }, new Behavior() { // from class: X.1GvY
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        if (lynxContext != null) {
                            return new LiveLifeAtmosphereViewUI(lynxContext);
                        }
                        LynxUI<?> lynxUICreateUI = super.createUI(lynxContext);
                        Intrinsics.checkNotNullExpressionValue(lynxUICreateUI, "{\n                      …                        }");
                        return lynxUICreateUI;
                    }
                }})));
                String queryParameter = uri.getQueryParameter("live_life_strict_mode");
                if (queryParameter != null && Integer.parseInt(queryParameter) == 1) {
                    map.put("setEnableAirStrictMode", CollectionsKt__CollectionsJVMKt.listOf(Boolean.TRUE));
                }
                int i2 = this.LIZLLL;
                if (i2 != 1 && i2 != 2) {
                    z = false;
                } else {
                    z = true;
                    if (i2 == 1) {
                        numValueOf = Integer.valueOf(ThreadStrategyForRendering.PART_ON_LAYOUT.id());
                    } else {
                        numValueOf = Integer.valueOf(ThreadStrategyForRendering.MULTI_THREADS.id());
                    }
                    lynxKitInitParamWrapper.LJ(numValueOf);
                    lynxKitInitParamWrapper.LJII(Integer.valueOf(View.MeasureSpec.makeMeasureSpec(this.LIZJ.getResources().getDisplayMetrics().widthPixels, 1073741824)));
                    lynxKitInitParamWrapper.LJI(Integer.valueOf(View.MeasureSpec.makeMeasureSpec(0, 0)));
                    lynxKitInitParamWrapper.setCacheScreenSize(true);
                }
                InterfaceC1559560qZr interfaceC1559560qZrLIZLLL = LiveLifeSaaSUtil.LIZLLL();
                Map<String, Object> mapLJIIJ = lynxKitInitParamWrapper.LJIIJ();
                mapLJIIJ.put("channel", interfaceC1559560qZrLIZLLL.getChannel());
                mapLJIIJ.put("appName", interfaceC1559560qZrLIZLLL.getAppName());
                mapLJIIJ.put("appVersion", interfaceC1559560qZrLIZLLL.getBussinessVersionName());
                mapLJIIJ.put("updateVersionCode", String.valueOf(interfaceC1559560qZrLIZLLL.getUpdateVersionCode()));
                mapLJIIJ.put("aid", Integer.valueOf(interfaceC1559560qZrLIZLLL.getAppId()));
                mapLJIIJ.put("deviceId", interfaceC1559560qZrLIZLLL.getDeviceId());
                interfaceC1559560qZrLIZLLL.LIZ();
                mapLJIIJ.put("appTheme", "light");
                mapLJIIJ.put("font_scale", Float.valueOf(HostServiceUtilsKt.LJIL().getCurrentFontScale()));
                mapLJIIJ.putAll(LIZIZ());
                lynxKitInitParamWrapper.LIZIZ(map);
                ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                C2343681Ghv c2343681GhvLIZJ = ((InterfaceC1511230pJu) LifeServiceManager.LIZ(InterfaceC1511230pJu.class)).LIZJ();
                final boolean z2 = c2343681GhvLIZJ != null && c2343681GhvLIZJ.LJIJJ() == 1;
                lynxKitInitParamWrapper.addLynxClientDelegate(new ILynxViewClient() { // from class: X.1G01
                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onFirstLoadPerfReady() {
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onPageStart(String str) {
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onReceivedError(String str) {
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onRuntimeReady() {
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onDestroy() {
                        InterfaceC2329381Fzx interfaceC2329381Fzx = this.LIZ.LIZ;
                        if (interfaceC2329381Fzx != null) {
                            interfaceC2329381Fzx.onDestroy();
                        }
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onPageUpdate() {
                        InterfaceC2329381Fzx interfaceC2329381Fzx = this.LIZ.LIZ;
                        if (interfaceC2329381Fzx != null) {
                            interfaceC2329381Fzx.onPageUpdate();
                        }
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onFirstScreen() {
                        String strOptString;
                        HybridContext hybridContext;
                        JSONObject jSONObject;
                        IKitView iKitView = this.LIZ.LJ;
                        if (iKitView != null && (hybridContext = iKitView.getHybridContext()) != null && (jSONObject = hybridContext.LJFF) != null) {
                            strOptString = jSONObject.optString("res_version");
                        } else {
                            strOptString = null;
                        }
                        if (z && !z2) {
                            C2329401Fzz c2329401Fzz = this.LIZ;
                            c2329401Fzz.LJII = 2;
                            c2329401Fzz.LJI = c2329401Fzz.LIZIZ;
                            Map<String, ? extends Object> map2 = c2329401Fzz.LJFF;
                            if (map2 != null) {
                                System.currentTimeMillis();
                                IKitView iKitView2 = c2329401Fzz.LJ;
                                if (iKitView2 != null) {
                                    iKitView2.updateData(map2);
                                }
                            }
                            InterfaceC2329381Fzx interfaceC2329381Fzx = this.LIZ.LIZ;
                            if (interfaceC2329381Fzx != null) {
                                interfaceC2329381Fzx.onSuccess(strOptString);
                            }
                        }
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onLoadSuccess() {
                        String strOptString;
                        HybridContext hybridContext;
                        HybridContext hybridContext2;
                        JSONObject jSONObject;
                        IKitView iKitView = this.LIZ.LJ;
                        String containerId = null;
                        if (iKitView != null && (hybridContext2 = iKitView.getHybridContext()) != null && (jSONObject = hybridContext2.LJFF) != null) {
                            strOptString = jSONObject.optString("res_version");
                        } else {
                            strOptString = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadSuccess: ");
                        IKitView iKitView2 = this.LIZ.LJ;
                        if (iKitView2 != null && (hybridContext = iKitView2.getHybridContext()) != null) {
                            containerId = hybridContext.getContainerId();
                        }
                        sb.append(containerId);
                        sb.append(", gecko version ");
                        sb.append(strOptString);
                        StringBuilderCache.release(sb);
                        if (!z || z2) {
                            C2329401Fzz c2329401Fzz = this.LIZ;
                            c2329401Fzz.LJII = 2;
                            c2329401Fzz.LJI = c2329401Fzz.LIZIZ;
                            Map<String, ? extends Object> map2 = c2329401Fzz.LJFF;
                            if (map2 != null) {
                                System.currentTimeMillis();
                                IKitView iKitView3 = c2329401Fzz.LJ;
                                if (iKitView3 != null) {
                                    iKitView3.updateData(map2);
                                }
                            }
                            InterfaceC2329381Fzx interfaceC2329381Fzx = this.LIZ.LIZ;
                            if (interfaceC2329381Fzx != null) {
                                interfaceC2329381Fzx.onSuccess(strOptString);
                            }
                        }
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onTimingSetup(Map<String, ? extends Object> map2) {
                        ILynxViewClient.DefaultImpls.onTimingSetup(this, map2);
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onLoadFailed(String str) {
                        String strOptString;
                        HybridContext hybridContext;
                        JSONObject jSONObject;
                        IKitView iKitView = this.LIZ.LJ;
                        if (iKitView != null && (hybridContext = iKitView.getHybridContext()) != null && (jSONObject = hybridContext.LJFF) != null) {
                            strOptString = jSONObject.optString("res_version");
                        } else {
                            strOptString = null;
                        }
                        C2329401Fzz c2329401Fzz = this.LIZ;
                        if (str == null) {
                            str = "";
                        }
                        c2329401Fzz.LIZJ(str, strOptString);
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onReceivedError(LynxServiceError lynxServiceError) {
                        String strOptString;
                        String errorMessage;
                        HybridContext hybridContext;
                        JSONObject jSONObject;
                        IKitView iKitView = this.LIZ.LJ;
                        String errorMessage2 = null;
                        if (iKitView != null && (hybridContext = iKitView.getHybridContext()) != null && (jSONObject = hybridContext.LJFF) != null) {
                            strOptString = jSONObject.optString("res_version");
                        } else {
                            strOptString = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onReceivedError: errorMsg:");
                        if (lynxServiceError != null) {
                            errorMessage2 = lynxServiceError.getErrorMessage();
                        }
                        sb.append(errorMessage2);
                        sb.append(", gecko version ");
                        sb.append(strOptString);
                        StringBuilderCache.release(sb);
                        InterfaceC2329381Fzx interfaceC2329381Fzx = this.LIZ.LIZ;
                        if (interfaceC2329381Fzx != null) {
                            if (lynxServiceError == null || (errorMessage = lynxServiceError.getErrorMessage()) == null) {
                                errorMessage = "";
                            }
                            interfaceC2329381Fzx.LIZ(errorMessage, strOptString);
                        }
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onTimingUpdate(Map<String, ? extends Object> map2, Map<String, Long> map3, String str) {
                        ILynxViewClient.DefaultImpls.onTimingUpdate(this, map2, map3, str);
                    }
                });
            }
            HybridContext hybridContext = new HybridContext();
            hybridContext.setHybridParams(lynxKitInitParamWrapper);
            this.LJ = iLynxKitServiceLJFF.createKitView(this.LIZIZ, hybridContext, this.LIZJ, new IHybridKitLifeCycle() { // from class: X.0qfx
                @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
                public final void onLoadFailed(IKitView view, String url2) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    this.LIZ.LIZJ("", null);
                    super.onLoadFailed(view, url2);
                }

                @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
                public final void onLoadFailed(IKitView view, String url2, HybridKitError hybridKitError) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    Intrinsics.checkNotNullParameter(hybridKitError, "hybridKitError");
                    C2329401Fzz c2329401Fzz = this.LIZ;
                    String errorReason = hybridKitError.getErrorReason();
                    if (errorReason == null) {
                        errorReason = "";
                    }
                    c2329401Fzz.LIZJ(errorReason, null);
                    super.onLoadFailed(view, url2, hybridKitError);
                }

                @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
                public final void onLoadFailed(IKitView view, String url2, String str) {
                    String str2;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    C2329401Fzz c2329401Fzz = this.LIZ;
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    c2329401Fzz.LIZJ(str2, null);
                    super.onLoadFailed(view, url2, str);
                }
            });
            if (lynxKitInitParamWrapper != null && (hybridSchemaParamLJIIIIZZ = lynxKitInitParamWrapper.LJIIIIZZ()) != null) {
                hybridSchemaParamLJIIIIZZ.setEnableJSRuntime(false);
            }
        }
        TypefaceCache.addLazyProvider(C1563920qgt.LIZ);
    }
}
