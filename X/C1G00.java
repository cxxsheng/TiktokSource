package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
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
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.lynx.api.LiveLifeCountDownUI;
import com.ss.android.ugc.aweme.live.lynx.impl.lynxui.LiveLifeAtmosphereViewUI;
import com.ss.android.ugc.aweme.live.lynx.impl.lynxui.LiveLifeDynamicImageUI;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1G00, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G00 implements InterfaceC2321501FnF {
    public static final C1563910qgs LJIIIZ = C1563910qgs.LIZ;
    public final InterfaceC2329391Fzy LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final int LIZLLL;
    public final IKitView LJ;
    public Map<String, Object> LJFF;
    public String LJI;
    public int LJII;
    public final ILynxKitInitParam LJIIIIZZ;

    @Override // X.InterfaceC2321501FnF
    public final View getView() {
        IKitView iKitView = this.LJ;
        if (iKitView != null) {
            return iKitView.realView();
        }
        return null;
    }

    @Override // X.InterfaceC2321501FnF
    public final void release() {
        TypefaceCache.removeLazyProvider(LJIIIZ);
        IKitView iKitView = this.LJ;
        if (iKitView != null) {
            IKitView.DefaultImpls.destroy$default(iKitView, false, 1, null);
        }
    }

    @Override // X.InterfaceC2321501FnF
    public final void updateGlobalProps() {
        IKitView iKitView = this.LJ;
        if (iKitView != null) {
            iKitView.updateGlobalPropsByIncrement(LIZIZ());
        }
    }

    @Override // X.InterfaceC2321501FnF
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
        pairArr[0] = TuplesKt.to("screenWidth", Integer.valueOf(C1FZO.LJFF(C0BUG.LIZIZ())));
        pairArr[1] = TuplesKt.to("screenHeight", Integer.valueOf(C1FZO.LJFF(C0BUG.LIZ())));
        int i = C1G04.LIZ;
        boolean zIsPad = IPadCommonServiceDelegate.INSTANCE.isPad();
        String str = ProfileManager.VERSION;
        if (!zIsPad) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("isPad", obj);
        if (!IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            str = "0";
        }
        pairArr[3] = TuplesKt.to("isFold", str);
        pairArr[4] = TuplesKt.to("foldStatus", Integer.valueOf(C1G04.LIZIZ(this.LIZJ)));
        pairArr[5] = TuplesKt.to("shelfWidth", Integer.valueOf(C1FZO.LJFF(C1G04.LIZ(this.LIZJ))));
        pairArr[6] = TuplesKt.to("shelfHeight", Integer.valueOf(C1FZO.LJFF(C1G04.LIZJ(this.LIZJ))));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // X.InterfaceC2321501FnF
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
        InterfaceC2329391Fzy interfaceC2329391Fzy = this.LIZ;
        if (interfaceC2329391Fzy != null) {
            interfaceC2329391Fzy.onFail(str, str2);
        }
    }

    @Override // X.InterfaceC2321501FnF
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

    public C1G00(C2321511FnG c2321511FnG, String url, Context context, int i) {
        ILynxKitInitParam lynxKitInitParamWrapper;
        HybridSchemaParam hybridSchemaParamLJIIIIZZ;
        final boolean z;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = c2321511FnG;
        this.LIZIZ = url;
        this.LIZJ = context;
        this.LIZLLL = i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ILynxKitService iLynxKitService = (ILynxKitService) ServiceManager.get().getServiceForReal(ILynxKitService.class);
        if (iLynxKitService != null) {
            iLynxKitService.ensureInitializeLynxService();
            try {
                lynxKitInitParamWrapper = iLynxKitService.getLynxKitInitParamsInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.ly.im.liv463", "<i", "java/lang/Exception", ProfileManager.VERSION);
                lynxKitInitParamWrapper = new LynxKitInitParamWrapper(0);
            }
            this.LJIIIIZZ = lynxKitInitParamWrapper;
            if (lynxKitInitParamWrapper != null) {
                lynxKitInitParamWrapper.LJIIJJI(HybridKitType.LYNX);
                Uri uri = Uri.parse(this.LIZIZ);
                lynxKitInitParamWrapper.setLoadUri(uri);
                HashMap map = new HashMap();
                map.put("setEnableJSRuntime", CollectionsKt__CollectionsJVMKt.listOf(Boolean.FALSE));
                map.put("addBehaviors", CollectionsKt__CollectionsJVMKt.listOf(CollectionsKt__CollectionsKt.listOf((Object[]) new Behavior[]{new Behavior() { // from class: X.1GvW
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        if (lynxContext != null) {
                            return new LiveLifeCountDownUI(lynxContext);
                        }
                        LynxUI<?> lynxUICreateUI = super.createUI(lynxContext);
                        Intrinsics.checkNotNull(lynxUICreateUI);
                        return lynxUICreateUI;
                    }
                }, new Behavior() { // from class: X.1En6
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        if (lynxContext != null) {
                            return new LiveLifeDynamicImageUI(lynxContext);
                        }
                        LynxUI<?> lynxUICreateUI = super.createUI(lynxContext);
                        Intrinsics.checkNotNull(lynxUICreateUI);
                        return lynxUICreateUI;
                    }
                }, new Behavior() { // from class: X.1Gva
                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext lynxContext) {
                        if (lynxContext != null) {
                            return new LiveLifeAtmosphereViewUI(lynxContext);
                        }
                        LynxUI<?> lynxUICreateUI = super.createUI(lynxContext);
                        Intrinsics.checkNotNull(lynxUICreateUI);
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
                Map<String, Object> mapLJIIJ = lynxKitInitParamWrapper.LJIIJ();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                mapLJIIJ.put("channel", appContextManager.getChannel());
                mapLJIIJ.put("appName", appContextManager.getAppName());
                mapLJIIJ.put("appVersion", appContextManager.getBussinessVersionName());
                mapLJIIJ.put("updateVersionCode", String.valueOf(appContextManager.getUpdateVersionCode()));
                mapLJIIJ.put("aid", Integer.valueOf(appContextManager.getAppId()));
                Object serverDeviceId = TeaAgent.getServerDeviceId();
                Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
                mapLJIIJ.put("deviceId", serverDeviceId);
                Object objCurrentSkinName = TiktokSkinHelper.currentSkinName();
                Intrinsics.checkNotNullExpressionValue(objCurrentSkinName, "currentSkinName(...)");
                mapLJIIJ.put("appTheme", objCurrentSkinName);
                ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
                if (iLargeFontModeServiceLIZ != null) {
                    mapLJIIJ.put("font_scale", Float.valueOf(iLargeFontModeServiceLIZ.getCurrentFontScale()));
                }
                mapLJIIJ.putAll(LIZIZ());
                lynxKitInitParamWrapper.LIZIZ(map);
                C2343671Ghu c2343671GhuLIZJ = PoiLiveServiceDelegate.LJIL().LIZJ();
                final boolean z2 = c2343671GhuLIZJ != null && c2343671GhuLIZJ.LJIJJ() == 1;
                lynxKitInitParamWrapper.addLynxClientDelegate(new ILynxViewClient() { // from class: X.1G02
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
                        InterfaceC2329391Fzy interfaceC2329391Fzy = this.LIZ.LIZ;
                        if (interfaceC2329391Fzy != null) {
                            interfaceC2329391Fzy.onDestroy();
                        }
                    }

                    @Override // com.bytedance.lynx.service.model.ILynxViewClient
                    public final void onPageUpdate() {
                        InterfaceC2329391Fzy interfaceC2329391Fzy = this.LIZ.LIZ;
                        if (interfaceC2329391Fzy != null) {
                            interfaceC2329391Fzy.onPageUpdate();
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
                            C1G00 c1g00 = this.LIZ;
                            c1g00.LJII = 2;
                            c1g00.LJI = c1g00.LIZIZ;
                            Map<String, ? extends Object> map2 = c1g00.LJFF;
                            if (map2 != null) {
                                System.currentTimeMillis();
                                IKitView iKitView2 = c1g00.LJ;
                                if (iKitView2 != null) {
                                    iKitView2.updateData(map2);
                                }
                            }
                            InterfaceC2329391Fzy interfaceC2329391Fzy = this.LIZ.LIZ;
                            if (interfaceC2329391Fzy != null) {
                                interfaceC2329391Fzy.onSuccess(strOptString);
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
                            C1G00 c1g00 = this.LIZ;
                            c1g00.LJII = 2;
                            c1g00.LJI = c1g00.LIZIZ;
                            Map<String, ? extends Object> map2 = c1g00.LJFF;
                            if (map2 != null) {
                                System.currentTimeMillis();
                                IKitView iKitView3 = c1g00.LJ;
                                if (iKitView3 != null) {
                                    iKitView3.updateData(map2);
                                }
                            }
                            InterfaceC2329391Fzy interfaceC2329391Fzy = this.LIZ.LIZ;
                            if (interfaceC2329391Fzy != null) {
                                interfaceC2329391Fzy.onSuccess(strOptString);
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
                        C1G00 c1g00 = this.LIZ;
                        if (str == null) {
                            str = "";
                        }
                        c1g00.LIZJ(str, strOptString);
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
                        InterfaceC2329391Fzy interfaceC2329391Fzy = this.LIZ.LIZ;
                        if (interfaceC2329391Fzy != null) {
                            if (lynxServiceError == null || (errorMessage = lynxServiceError.getErrorMessage()) == null) {
                                errorMessage = "";
                            }
                            interfaceC2329391Fzy.LIZ(errorMessage, strOptString);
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
            this.LJ = iLynxKitService.createKitView(this.LIZIZ, hybridContext, this.LIZJ, new IHybridKitLifeCycle() { // from class: X.0qfy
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
                    C1G00 c1g00 = this.LIZ;
                    String errorReason = hybridKitError.getErrorReason();
                    if (errorReason == null) {
                        errorReason = "";
                    }
                    c1g00.LIZJ(errorReason, null);
                    super.onLoadFailed(view, url2, hybridKitError);
                }

                @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
                public final void onLoadFailed(IKitView view, String url2, String str) {
                    String str2;
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(url2, "url");
                    C1G00 c1g00 = this.LIZ;
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    c1g00.LIZJ(str2, null);
                    super.onLoadFailed(view, url2, str);
                }
            });
            if (lynxKitInitParamWrapper != null && (hybridSchemaParamLJIIIIZZ = lynxKitInitParamWrapper.LJIIIIZZ()) != null) {
                hybridSchemaParamLJIIIIZZ.setEnableJSRuntime(false);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init duration: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        }
        TypefaceCache.addLazyProvider(LJIIIZ);
    }
}
