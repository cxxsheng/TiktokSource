package X;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.model.LynxViewBuilderParamsKt;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback;
import com.bytedance.caijing.sdk.infra.base.api.container.IJSBMethod;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieLynxCardContext;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.CJAnnieLynxCardModel;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardFactory;
import com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieLifeCycle;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.depend.IBaseCtxDepend;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerName;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.ContainerType;
import com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.auth.SecurityContextUtils;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527850pki implements ICJAnnieCardFactory, InterfaceC1527870pkk {
    public final CJAnnieLynxCardContext a;
    public final CJAnnieLynxCardModel b;
    public final AnnieXLynxModelBuilder c;

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
    public final void release() {
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCardFactory
    public final ICJAnnieCard getLynxCard() {
        final AnnieXLynxModel annieXLynxModelLIZLLL = LIZLLL(this.b);
        if (annieXLynxModelLIZLLL != null) {
            final AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApi.INSTANCE.createLynxView(this.a.getContext(), annieXLynxModelLIZLLL);
            ContainerStandardMonitorWrapper.INSTANCE.collect(annieXLynxModelLIZLLL.getSessionId(), "open_time", Long.valueOf(System.currentTimeMillis()));
            return new ICJAnnieCard(annieXLynxViewCreateLynxView, annieXLynxModelLIZLLL, this) { // from class: X.0pkh
                public final AnnieXLynxView a;
                public AnnieXLynxModel b;
                public final InterfaceC1527870pkk c;

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final View getView() {
                    return this.a;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void destroy() {
                    this.a.destroy();
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final String getContainerID() {
                    return this.b.getSessionId();
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void onHide() {
                    this.a.onHide();
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void onShow() throws JSONException {
                    this.a.onShow();
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.IRelease
                public final void release() {
                    this.a.destroy();
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void registerJSB(List<? extends IJSBMethod> list) {
                    this.a.addCustomMethodFinder(new MethodFinder(list) { // from class: X.0nD6
                        public final List<IJSBMethod> LIZ;

                        @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
                        public final String getPrefix() {
                            return "xbridge3";
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
                        public final void release() {
                            super.release();
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.LIZ = list;
                        }

                        @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
                        public final IDLXBridgeMethod loadMethod(String methodName) {
                            Object next;
                            Intrinsics.checkNotNullParameter(methodName, "methodName");
                            try {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("methodName: ");
                                sb.append(methodName);
                                C1484260ocP.LIZLLL("CJMethodFinder", StringBuilderCache.release(sb), false);
                                List<IJSBMethod> list2 = this.LIZ;
                                if (list2 != null) {
                                    Iterator<T> it = list2.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            next = it.next();
                                            if (Intrinsics.areEqual(((IJSBMethod) next).getName(), methodName)) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    final IJSBMethod iJSBMethod = (IJSBMethod) next;
                                    if (iJSBMethod != null) {
                                        return new IDLXBridgeMethod() { // from class: X.0pBD
                                            public final String a;

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                            public final IDLXBridgeMethod.Compatibility getCompatibility() {
                                                return IDLXBridgeMethod.Compatibility.InCompatible;
                                            }

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                            public final String getName() {
                                                return this.a;
                                            }

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                            public final boolean canRunInBackground() {
                                                return this.b.canRunInBackground();
                                            }

                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                            public final IDLXBridgeMethod.Access getAccess() {
                                                return IDLXBridgeMethod.DefaultImpls.getAccess(this);
                                            }

                                            {
                                                this.a = this.b.getName();
                                            }

                                            public final void LIZ(final IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, final IDLXBridgeMethod.Callback callback) {
                                                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(callback, "callback");
                                                IJSBMethod iJSBMethod2 = this.b;
                                                Activity ownerActivity = bridgeContext.getOwnerActivity();
                                                ConvertUtils.INSTANCE.getClass();
                                                iJSBMethod2.handle(ownerActivity, ConvertUtils.LIZJ(0, params), new IJSBCallback() { // from class: X.0pBF
                                                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                                    public final void onStart(IJSBMethod iJSBMethod3) {
                                                        if (iJSBMethod3 != null) {
                                                            final IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                                                            iJSBMethod3.putDependency(IContainerContext.class, new IContainerContext() { // from class: X.0pCI
                                                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                                                                public final ContainerName getContaierName() {
                                                                    return ContainerName.ANNIE_X_CARD;
                                                                }

                                                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                                                                public final Map<String, String> getReportParams() {
                                                                    return MapsKt__MapsKt.emptyMap();
                                                                }

                                                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                                                                public final String getContainerId() {
                                                                    String containerID = iBDXBridgeContext.getContainerID();
                                                                    if (containerID == null) {
                                                                        return "";
                                                                    }
                                                                    return containerID;
                                                                }

                                                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                                                                public final ContainerType getContainerType() {
                                                                    ContainerType containerType;
                                                                    if (C1152820fzp.LIZ[iBDXBridgeContext.getPlatformType().ordinal()] == 1) {
                                                                        containerType = ContainerType.LYNX;
                                                                    } else {
                                                                        containerType = ContainerType.H5;
                                                                    }
                                                                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                                    sb2.append("ContainerType: ");
                                                                    sb2.append(containerType.getType());
                                                                    aLogServiceLIZJ.i("CJMethodFinder", StringBuilderCache.release(sb2));
                                                                    return containerType;
                                                                }

                                                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                                                                public final String getSchema() {
                                                                    String strLIZLLL = iBDXBridgeContext.getBridgeCall().LIZLLL();
                                                                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                                    sb2.append("schema: ");
                                                                    sb2.append(strLIZLLL);
                                                                    aLogServiceLIZJ.i("CJMethodFinder", StringBuilderCache.release(sb2));
                                                                    return strLIZLLL;
                                                                }

                                                                @Override // com.bytedance.caijing.sdk.infra.base.api.container.jsbDependency.IContainerContext
                                                                public final Map<String, String> getSecurityHeader() {
                                                                    List<String> list3 = SecurityContextUtils.LIZ;
                                                                    Intrinsics.checkNotNullParameter(iBDXBridgeContext, "<this>");
                                                                    String strLIZLLL = SecurityContextUtils.LIZLLL(iBDXBridgeContext);
                                                                    if ("x-security-argus".length() != 0 && strLIZLLL != null && strLIZLLL.length() != 0) {
                                                                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("x-security-argus", strLIZLLL));
                                                                    }
                                                                    return null;
                                                                }
                                                            });
                                                        }
                                                    }

                                                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                                    public final void onSuccess(JSONObject result) {
                                                        Intrinsics.checkNotNullParameter(result, "result");
                                                        callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"), TuplesKt.to("data", ConvertUtils.INSTANCE.jsonToMap(result))));
                                                    }

                                                    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IJSBCallback
                                                    public final void onFailed(String errorMsg, JSONObject result) {
                                                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                                        Intrinsics.checkNotNullParameter(result, "result");
                                                        callback.invoke(MapsKt__MapsKt.mapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", "fail"), TuplesKt.to("data", ConvertUtils.INSTANCE.jsonToMap(result))));
                                                    }
                                                });
                                            }

                                            /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
                                            /* JADX WARN: Removed duplicated region for block: B:31:0x0083 A[DONT_GENERATE] */
                                            /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
                                            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                                            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final void realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, java.util.Map r12, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod.Callback r13) {
                                                /*
                                                    r10 = this;
                                                    java.lang.String r7 = ""
                                                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                                                    java.lang.String r8 = r0.getMethodName()
                                                    com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService r2 = com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl.LIZ()
                                                    com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall r0 = r11.getBridgeCall()
                                                    java.lang.String r1 = r0.LIZLLL()
                                                    r0 = 0
                                                    r2.setCurrentJsbUrl(r8, r1, r0)
                                                    com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
                                                    boolean r0 = r5.enableJsbHook()
                                                    if (r0 != 0) goto L28
                                                    r10.LIZ(r11, r12, r13)
                                                L27:
                                                    return
                                                L28:
                                                    java.lang.Class<X.0pBD> r0 = X.C1505840pBD.class
                                                    java.lang.String r6 = r0.getName()
                                                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                                                    boolean r0 = r0 instanceof android.webkit.WebView     // Catch: java.lang.Exception -> L60
                                                    if (r0 == 0) goto L46
                                                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                                                    android.webkit.WebView r0 = (android.webkit.WebView) r0     // Catch: java.lang.Exception -> L60
                                                    java.lang.String r9 = r0.getUrl()     // Catch: java.lang.Exception -> L60
                                                    if (r9 != 0) goto L43
                                                    r9 = r7
                                                L43:
                                                    java.lang.String r7 = "webview"
                                                    goto L6f
                                                L46:
                                                    com.bytedance.sdk.xbridge.cn.PlatformType r1 = r11.getPlatformType()     // Catch: java.lang.Exception -> L60
                                                    com.bytedance.sdk.xbridge.cn.PlatformType r0 = com.bytedance.sdk.xbridge.cn.PlatformType.LYNX     // Catch: java.lang.Exception -> L60
                                                    if (r1 != r0) goto L5e
                                                    android.view.View r0 = r11.getEngineView()     // Catch: java.lang.Exception -> L60
                                                    com.lynx.tasm.LynxView r0 = (com.lynx.tasm.LynxView) r0     // Catch: java.lang.Exception -> L60
                                                    java.lang.String r9 = r0.getTemplateUrl()     // Catch: java.lang.Exception -> L60
                                                    if (r9 != 0) goto L5b
                                                    r9 = r7
                                                L5b:
                                                    java.lang.String r7 = "lynx"
                                                    goto L6f
                                                L5e:
                                                    r1 = r7
                                                    goto L71
                                                L60:
                                                    r4 = move-exception
                                                    r9 = r7
                                                    goto L64
                                                L63:
                                                    r4 = move-exception
                                                L64:
                                                    java.lang.String r3 = "java/lang/Exception"
                                                    java.lang.String r2 = "1"
                                                    java.lang.String r1 = "c.s.a.u.aw.cjp.hos1.con.CJMethodFinder$loadMethod$1$1"
                                                    java.lang.String r0 = "com_ss_android_ugc_aweme_cjpay_hostimpl_container_CJMethodFinder$loadMethod$1$1_com_ss_android_ugc_aweme_lancet_XBridgeLancet_realHandle"
                                                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                                                L6f:
                                                    r1 = r7
                                                    r7 = r9
                                                L71:
                                                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                                                    if (r0 != 0) goto L7a
                                                    r5.collectJSBInfo(r7, r1, r8, r6)
                                                L7a:
                                                    r10.LIZ(r11, r12, r13)     // Catch: java.lang.Throwable -> L87
                                                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                                                    if (r0 != 0) goto L27
                                                    r5.removeJSBInfo()
                                                    return
                                                L87:
                                                    r1 = move-exception
                                                    boolean r0 = android.text.TextUtils.isEmpty(r7)
                                                    if (r0 != 0) goto L91
                                                    r5.removeJSBInfo()
                                                L91:
                                                    throw r1
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.C1505840pBD.realHandle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, java.util.Map, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod$Callback):void");
                                            }
                                        };
                                    }
                                }
                                return null;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cjm", "lomet", "java/lang/Throwable", ProfileManager.VERSION);
                                Object objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                if (thM1869exceptionOrNullimpl != null) {
                                    String message = thM1869exceptionOrNullimpl.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    C1484260ocP.LIZIZ("CJMethodFinder", message, false);
                                }
                                return null;
                            }
                        }
                    }, null);
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void updateGlobalProps(Map<String, ? extends Object> map) {
                    if (map != null) {
                        this.a.updateGlobalProps(MapsKt__MapsKt.toMutableMap(map));
                    }
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
                public final <T extends IBaseCtxDepend> T getCtx(Class<T> clazz) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    ContextProviderFactory contextProviderFactory = (ContextProviderFactory) this.a.LJIIL(ContextProviderFactory.class);
                    if (contextProviderFactory != null) {
                        return (T) contextProviderFactory.provideInstance(clazz);
                    }
                    return null;
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void load(ICJAnnieLifeCycle iCJAnnieLifeCycle) {
                    this.a.markOpenTime(this.b, Long.valueOf(System.currentTimeMillis()));
                    this.a.load(this.b, null, new C2329311Fzq(this, iCJAnnieLifeCycle));
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
                public final <T extends IBaseCtxDepend> void removeCtx(Class<T> clazz) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    ContextProviderFactory contextProviderFactory = (ContextProviderFactory) this.a.LJIIL(ContextProviderFactory.class);
                    if (contextProviderFactory != null) {
                        contextProviderFactory.removeProvider(clazz);
                    }
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void sendEvent(String eventName, Object obj) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    this.a.sendEvent(eventName, obj, true);
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider
                public final <T extends IBaseCtxDepend> void putCtx(Class<T> clazz, T t2) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    ContextProviderFactory contextProviderFactory = (ContextProviderFactory) this.a.LJIIL(ContextProviderFactory.class);
                    if (contextProviderFactory != null) {
                        contextProviderFactory.registerHolder(clazz, t2);
                    }
                }

                @Override // com.bytedance.caijing.sdk.infra.base.api.container.annieXCard.ICJAnnieCard
                public final void reload(CJAnnieLynxCardModel cardModel, ICJAnnieLifeCycle iCJAnnieLifeCycle) {
                    Intrinsics.checkNotNullParameter(cardModel, "cardModel");
                    AnnieXLynxModel annieXLynxModelLIZLLL2 = this.c.LIZLLL(cardModel);
                    if (annieXLynxModelLIZLLL2 != null) {
                        this.b = annieXLynxModelLIZLLL2;
                        AnnieXLynxView annieXLynxView = this.a;
                        C2329311Fzq c2329311Fzq = new C2329311Fzq(this, iCJAnnieLifeCycle);
                        int i = AnnieXLynxView.w;
                        annieXLynxView.reloadTemplate(annieXLynxModelLIZLLL2, null, c2329311Fzq);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(annieXLynxViewCreateLynxView, "annieCard");
                    Intrinsics.checkNotNullParameter(annieXLynxModelLIZLLL, "model");
                    Intrinsics.checkNotNullParameter(this, "modelFactory");
                    this.a = annieXLynxViewCreateLynxView;
                    this.b = annieXLynxModelLIZLLL;
                    this.c = this;
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC1527870pkk
    public final AnnieXLynxModel LIZLLL(CJAnnieLynxCardModel cardModel) {
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        Uri uri = cardModel.getUri();
        if (uri != null) {
            AnnieXLynxModel annieXLynxModelBuild = this.c.build(uri, true, TemplateData.fromMap(cardModel.getInitData()), cardModel.getGlobalProps(), "annieXCard");
            return AnnieXLynxModel.copy$default(annieXLynxModelBuild, null, null, null, null, null, LynxViewBuilderParamsKt.parseUri(annieXLynxModelBuild.getLynxViewBuilderParams(), annieXLynxModelBuild.getOriginalUri()), null, null, null, false, false, null, null, false, null, 32735, null);
        }
        return null;
    }

    public C1527850pki(CJAnnieLynxCardContext cardContext, CJAnnieLynxCardModel cardModel) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(cardModel, "cardModel");
        this.a = cardContext;
        this.b = cardModel;
        this.c = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
    }
}
