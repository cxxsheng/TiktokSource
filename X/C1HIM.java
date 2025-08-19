package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.DuxPopupNoticeConfig;
import com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.BdpBusinessMethodService;
import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.miniapp_distribute.MiniAppDistributeService;
import com.ss.android.ugc.aweme.miniapp_distribute.entity.DistributeType;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1HIM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HIM implements IHostLiveOpenPlatform {
    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final Typeface getDuxFontSync(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DuxFontHelper.INSTANCE.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
    }

    public static IHostBusinessMethodExecutor.BusinessMethodResult LIZIZ(C1459990nzG c1459990nzG) {
        C1484460ocj c1484460ocj = c1459990nzG.LIZIZ;
        if (c1484460ocj != null) {
            return IHostBusinessMethodExecutor.BusinessMethodResult.Companion.createFailResult(c1484460ocj.LIZ, c1484460ocj.LIZIZ, c1484460ocj.LIZJ, c1484460ocj.LIZLLL, c1459990nzG.LIZ);
        }
        return IHostBusinessMethodExecutor.BusinessMethodResult.Companion.createSuccessResult(c1459990nzG.LIZ);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void preloadMiniApp(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        MiniAppServiceProxy.inst().getService().preloadMiniApp(schema);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void preloadMiniGame(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        MiniGameServiceProxy.inst().getService().preloadMiniApp(schema);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void unregisterLiveMethod(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((BdpBusinessMethodService) BdpManager.getInst().getService(BdpBusinessMethodService.class)).unregisterBusinessMethod(eventName);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void dispatchMiniGameEvent(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((AMglInvCallerService) BdpManager.getInst().getService(AMglInvCallerService.class)).dispatchHostEvent(eventName, jSONObject);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void registerLiveMethod(String eventName, final InterfaceC1460000nzH executor) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(executor, "executor");
        ((BdpBusinessMethodService) BdpManager.getInst().getService(BdpBusinessMethodService.class)).registerBusinessMethod(eventName, new IHostBusinessMethodExecutor() { // from class: X.1HIO
            @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor
            public final IHostBusinessMethodExecutor.BusinessMethodResult executeSync(JSONObject jSONObject) {
                C1459990nzG c1459990nzGExecuteSync = executor.executeSync(jSONObject);
                this.getClass();
                return C1HIM.LIZIZ(c1459990nzGExecuteSync);
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor
            public final void executeAsync(JSONObject jSONObject, IHostBusinessMethodExecutor.IHostBusinessMethodCallback iHostBusinessMethodCallback) {
                executor.LIZ(jSONObject, new C1HIP(iHostBusinessMethodCallback, this));
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void openMiniGame(String schema, final InterfaceC2350331Gse listener) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MiniGameServiceProxy.inst().getService().openMiniApp(AppContextManager.INSTANCE.getApplicationContext(), schema, (ExtraParams) null, new AbsBdpAppStatusListener() { // from class: X.1Gsc
            public IBdpAppInstance LIZ;

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onAppCreate(IBdpAppInstance instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                super.onAppCreate(instance);
                this.LIZ = instance;
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onAppExit(int i) {
                super.onAppExit(i);
                listener.onAppExit();
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.onLaunchFinish(i, msg, bundle);
                if (i == 0) {
                    IBdpAppInstance iBdpAppInstance = this.LIZ;
                    if (iBdpAppInstance != null) {
                        listener.LIZ(new InterfaceC1459970nzE(iBdpAppInstance) { // from class: X.1Gsa
                            public final IBdpAppInstance LIZ;
                            public final Map<String, BdpAppInstanceEventListener> LIZIZ;
                            public final String LIZJ;
                            public final String LIZLLL;

                            @Override // X.InterfaceC1459970nzE
                            public final String getAppId() {
                                return this.LIZJ;
                            }

                            @Override // X.InterfaceC1459970nzE
                            public final String getSchema() {
                                return this.LIZLLL;
                            }

                            @Override // X.InterfaceC1459970nzE
                            public final void LIZ(String event) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                BdpAppInstanceEventListener bdpAppInstanceEventListenerRemove = this.LIZIZ.remove(event);
                                if (bdpAppInstanceEventListenerRemove == null) {
                                    return;
                                }
                                this.LIZ.removeEventListener(event, bdpAppInstanceEventListenerRemove);
                            }

                            {
                                String appId;
                                Intrinsics.checkNotNullParameter(iBdpAppInstance, "appInstance");
                                this.LIZ = iBdpAppInstance;
                                this.LIZIZ = new LinkedHashMap();
                                SchemaInfo schemaInfo = SchemaInfo.Companion.parse(iBdpAppInstance.getSchema());
                                this.LIZJ = (schemaInfo == null || (appId = schemaInfo.getAppId()) == null) ? "" : appId;
                                String schema2 = iBdpAppInstance.getSchema();
                                Intrinsics.checkNotNullExpressionValue(schema2, "getSchema(...)");
                                this.LIZLLL = schema2;
                            }

                            @Override // X.InterfaceC1459970nzE
                            public final Bundle executeCommand(String command, Bundle bundle2) {
                                Intrinsics.checkNotNullParameter(command, "command");
                                return this.LIZ.executeCommand(command, bundle2);
                            }

                            @Override // X.InterfaceC1459970nzE
                            public final void LIZIZ(String event, final InterfaceC2350361Gsh listener2) {
                                Intrinsics.checkNotNullParameter(event, "event");
                                Intrinsics.checkNotNullParameter(listener2, "listener");
                                BdpAppInstanceEventListener bdpAppInstanceEventListener = new BdpAppInstanceEventListener() { // from class: X.1Gsg
                                    @Override // com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener
                                    public final Bundle onEvent(String str, Bundle bundle2) {
                                        return listener2.LIZ(bundle2);
                                    }
                                };
                                this.LIZIZ.put(event, bdpAppInstanceEventListener);
                                this.LIZ.addEventListener(event, bdpAppInstanceEventListener);
                            }
                        });
                        return;
                    }
                    return;
                }
                listener.LIZIZ(msg);
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void openMiniApp(String schema, final InterfaceC2350331Gse interfaceC2350331Gse) {
        String schema2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (MiniAppDistributeService.LJ().LIZJ()) {
            SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
            DistributeType distributeType = DistributeType.NATIVE_LIVE;
            builder.customField("distribute_type", distributeType.getTypeName());
            builder.bdpLogField("distribute_type", distributeType.getTypeName());
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null && (schema2 = schemaInfoBuild.toSchema()) != null) {
                schema = schema2;
            }
        }
        MiniAppServiceProxy.inst().getService().openMiniApp(AppContextManager.INSTANCE.getApplicationContext(), schema, null, new AbsBdpAppStatusListener(interfaceC2350331Gse) { // from class: X.1Gsd
            public InterfaceC2350331Gse LIZ;
            public IBdpAppInstance LIZIZ;

            {
                this.LIZ = interfaceC2350331Gse;
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onAppCreate(IBdpAppInstance instance) {
                Intrinsics.checkNotNullParameter(instance, "instance");
                this.LIZIZ = instance;
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onScreenStateChange(int i) {
                InterfaceC2350331Gse interfaceC2350331Gse2 = this.LIZ;
                if (interfaceC2350331Gse2 != null) {
                    interfaceC2350331Gse2.onScreenStateChange(i);
                }
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onAppExit(int i) {
                InterfaceC2350331Gse interfaceC2350331Gse2 = this.LIZ;
                if (interfaceC2350331Gse2 != null) {
                    interfaceC2350331Gse2.onAppExit();
                }
                this.LIZ = null;
                this.LIZIZ = null;
            }

            @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppStatusListener, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
            public final void onLaunchFinish(int i, String msg, Bundle bundle) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                IBdpAppInstance iBdpAppInstance = this.LIZIZ;
                if (iBdpAppInstance != null) {
                    if (i == 0) {
                        InterfaceC2350331Gse interfaceC2350331Gse2 = this.LIZ;
                        if (interfaceC2350331Gse2 != null) {
                            interfaceC2350331Gse2.LIZ(new InterfaceC1459970nzE(iBdpAppInstance) { // from class: X.1Gsb
                                public final IBdpAppInstance LIZ;
                                public final Map<String, BdpAppInstanceEventListener> LIZIZ;
                                public final String LIZJ;
                                public final String LIZLLL;

                                @Override // X.InterfaceC1459970nzE
                                public final String getAppId() {
                                    return this.LIZJ;
                                }

                                @Override // X.InterfaceC1459970nzE
                                public final String getSchema() {
                                    return this.LIZLLL;
                                }

                                @Override // X.InterfaceC1459970nzE
                                public final void LIZ(String event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    BdpAppInstanceEventListener bdpAppInstanceEventListenerRemove = this.LIZIZ.remove(event);
                                    if (bdpAppInstanceEventListenerRemove == null) {
                                        return;
                                    }
                                    this.LIZ.removeEventListener(event, bdpAppInstanceEventListenerRemove);
                                }

                                {
                                    String appId;
                                    Intrinsics.checkNotNullParameter(iBdpAppInstance, "bdpAppInstance");
                                    this.LIZ = iBdpAppInstance;
                                    this.LIZIZ = new LinkedHashMap();
                                    SchemaInfo schemaInfo = SchemaInfo.Companion.parse(iBdpAppInstance.getSchema());
                                    this.LIZJ = (schemaInfo == null || (appId = schemaInfo.getAppId()) == null) ? "" : appId;
                                    String schema3 = iBdpAppInstance.getSchema();
                                    Intrinsics.checkNotNullExpressionValue(schema3, "getSchema(...)");
                                    this.LIZLLL = schema3;
                                }

                                @Override // X.InterfaceC1459970nzE
                                public final Bundle executeCommand(String command, Bundle bundle2) {
                                    Intrinsics.checkNotNullParameter(command, "command");
                                    return this.LIZ.executeCommand(command, bundle2);
                                }

                                @Override // X.InterfaceC1459970nzE
                                public final void LIZIZ(String event, final InterfaceC2350361Gsh listener) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    Intrinsics.checkNotNullParameter(listener, "listener");
                                    BdpAppInstanceEventListener bdpAppInstanceEventListener = new BdpAppInstanceEventListener() { // from class: X.1Gsf
                                        @Override // com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener
                                        public final Bundle onEvent(String str, Bundle bundle2) {
                                            return listener.LIZ(bundle2);
                                        }
                                    };
                                    this.LIZIZ.put(event, bdpAppInstanceEventListener);
                                    this.LIZ.addEventListener(event, bdpAppInstanceEventListener);
                                }
                            });
                            return;
                        }
                        return;
                    }
                    InterfaceC2350331Gse interfaceC2350331Gse3 = this.LIZ;
                    if (interfaceC2350331Gse3 == null) {
                        return;
                    }
                    interfaceC2350331Gse3.LIZIZ(msg);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1BL9, com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice] */
    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final ILiveDuxPopupNotice showDuxPopupNotice(Activity activity, final DuxPopupNoticeConfig config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        final DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.19DK
        });
        final ?? r3 = new ILiveDuxPopupNotice() { // from class: X.1BL9
            @Override // com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice
            public final void hide() {
                DuxPopupNotice popupNoticeDelegate = builder.getPopupNoticeDelegate();
                if (popupNoticeDelegate != null) {
                    popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
                }
            }

            @Override // com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice
            public final boolean isShowing() {
                DuxPopupNotice popupNoticeDelegate = builder.getPopupNoticeDelegate();
                if (popupNoticeDelegate != null) {
                    return popupNoticeDelegate.isShowing();
                }
                return false;
            }

            @Override // com.bytedance.android.livehostapi.business.depend.openplatform.dux.ILiveDuxPopupNotice
            public final void show() {
                DuxPopupNotice popupNoticeDelegate = builder.getPopupNoticeDelegate();
                if (popupNoticeDelegate != null) {
                    popupNoticeDelegate.show();
                }
            }
        };
        config.getClass();
        builder.setLeftIcon((Drawable) null);
        builder.setLeftIconAttrs(config.LIZ);
        builder.setLeftTitle(config.LIZIZ);
        builder.setLeftTextAttrs(null);
        builder.setLeftSubTitle(config.LIZJ);
        builder.setLeftSubTitleAttrs(null);
        builder.setLeftAction(null);
        builder.setRightTitle(config.LJ);
        builder.setRightTextAttrs(config.LJFF);
        builder.setRightIcon((Drawable) null);
        builder.setRightIconAttrs(config.LIZLLL);
        builder.setUseButtonStyleAtEnd(config.LJI);
        builder.setRightAction(null);
        builder.setAnchorView(config.LJII);
        builder.setGravity(config.LJIIIIZZ);
        builder.setXOffset(0);
        builder.setYOffset(config.LJIIIZ);
        builder.setDuration(config.LJIIJ);
        builder.setEnableAutoDismiss(config.LJIIJJI);
        builder.setCallback(new InterfaceC2285111EPq(r3) { // from class: X.1HIQ
            @Override // X.InterfaceC2285111EPq
            public final void LIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZIZ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZJ(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC2285111EPq
            public final void LIZLLL(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                this.LIZ.getClass();
            }
        });
        builder.setHideCallback(new InterfaceC21314718Ms() { // from class: X.1HIN
            @Override // X.InterfaceC21314718Ms
            public final void LIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(reason, "reason");
                DuxPopupNoticeConfig.HideCallback hideCallback = config.LJIIL;
                if (hideCallback != null) {
                    hideCallback.onHide(r3, reason.ordinal());
                }
            }

            @Override // X.InterfaceC21314718Ms
            public final void LIZIZ(DuxPopupNotice obj, DuxPopupNotice.HideReason reason) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                Intrinsics.checkNotNullParameter(reason, "reason");
                DuxPopupNoticeConfig.HideCallback hideCallback = config.LJIIL;
                if (hideCallback != null) {
                    hideCallback.beforeHide(r3, reason.ordinal());
                }
            }
        });
        builder.build();
        return r3;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void dispatchHostEvent(String appId, String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ((BdpHostMethodService) BdpManager.getInst().getService(BdpHostMethodService.class)).dispatchHostEvent(appId, eventName, jSONObject);
    }

    @Override // com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform
    public final void dispatchStaticCommand(String appId, String eventName, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        MiniAppServiceProxy.inst().getService().dispatchStaticCommand(appId, eventName, bundle);
    }
}
