package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.utils.RifleUtils;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.lynx.tasm.ui.image.UIImage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0q7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542030q7a extends BaseLynxGlobalConfigService {
    public final ILynxBehaviorProvider a;

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final List<Class<? extends ISchemaModel>> getExtraModelType() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1544560qBf.class);
    }

    public C1542030q7a(ILynxBehaviorProvider iLynxBehaviorProvider) {
        this.a = iLynxBehaviorProvider;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final ILynxClientDelegate createGlobalClientDelegate(final ContextProviderFactory contextProviderFactory) {
        final BaseLynxClientDelegate baseLynxClientDelegateLIZ;
        InterfaceC1542060q7d interfaceC1542060q7d = (InterfaceC1542060q7d) contextProviderFactory.provideInstance(InterfaceC1542060q7d.class);
        if (interfaceC1542060q7d != null) {
            baseLynxClientDelegateLIZ = interfaceC1542060q7d.LIZ();
        } else {
            baseLynxClientDelegateLIZ = null;
        }
        return new ILynxClientDelegate.Base() { // from class: X.0q7b
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onLoadSuccess(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageUpdate(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onPageUpdate(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onRuntimeReady(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onRuntimeReady(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onFirstScreen(iKitViewService);
                }
                ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory2.provideInstance(C1543000q99.class);
                if (c1543000q99 != null) {
                    c1543000q99.LIZIZ("lynxfinish");
                }
                InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory2.provideInstance(InterfaceC1542580q8T.class);
                if (interfaceC1542580q8T != null) {
                    interfaceC1542580q8T.LJIILL(contextProviderFactory2);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onLoadFailed(iKitViewService, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, String str) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onReceivedError(iKitViewService, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onUpdatePerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onUpdatePerfReady(iKitViewService, jSONObject);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onFirstLoadPerfReady(iKitViewService, jSONObject);
                }
                ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                if (jSONObject != null) {
                    C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory2.provideInstance(C1543000q99.class);
                    if (c1543000q99 != null) {
                        c1543000q99.LIZJ = jSONObject;
                        C1543100q9J.LIZ(c1543000q99);
                    }
                    InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory2.provideInstance(InterfaceC1542580q8T.class);
                    if (interfaceC1542580q8T != null) {
                        interfaceC1542580q8T.LJI(contextProviderFactory2);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onPageStart(iKitViewService, str);
                }
                ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory2.provideInstance(C1543000q99.class);
                if (c1543000q99 != null) {
                    c1543000q99.LIZIZ("lynxstart");
                }
                InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory2.provideInstance(InterfaceC1542580q8T.class);
                if (interfaceC1542580q8T != null) {
                    interfaceC1542580q8T.LJIIL(contextProviderFactory2);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                ILynxClientDelegate iLynxClientDelegate = baseLynxClientDelegateLIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onReceivedError(iKitViewService, lynxError);
                }
                if (lynxError != null) {
                    ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                    int code = lynxError.getCode();
                    String msg = lynxError.getMsg();
                    C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory2.provideInstance(C1543000q99.class);
                    if (c1543000q99 != null) {
                        ((ArrayList) c1543000q99.LJI).add(Integer.valueOf(code));
                        List<String> list = c1543000q99.LJII;
                        if (msg == null) {
                            msg = "";
                        }
                        ((ArrayList) list).add(msg);
                    }
                    InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory2.provideInstance(InterfaceC1542580q8T.class);
                    if (interfaceC1542580q8T != null) {
                        interfaceC1542580q8T.LJIIJJI(contextProviderFactory2);
                    }
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(final ContextProviderFactory contextProviderFactory) {
        final IBulletLoadLifeCycle iBulletLoadLifeCycleLIZJ;
        InterfaceC1542060q7d interfaceC1542060q7d = (InterfaceC1542060q7d) contextProviderFactory.provideInstance(InterfaceC1542060q7d.class);
        if (interfaceC1542060q7d != null) {
            iBulletLoadLifeCycleLIZJ = interfaceC1542060q7d.LIZJ();
        } else {
            iBulletLoadLifeCycleLIZJ = null;
        }
        return new IBulletLoadLifeCycle.Base() { // from class: X.0py2
            public WeakReference<IKitViewService> a;

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                IBulletLoadLifeCycle iBulletLoadLifeCycle = iBulletLoadLifeCycleLIZJ;
                if (iBulletLoadLifeCycle != null) {
                    iBulletLoadLifeCycle.onLoadUriSuccess(uri, iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable th) {
                super.onFallback(uri, th);
                IBulletLoadLifeCycle iBulletLoadLifeCycle = iBulletLoadLifeCycleLIZJ;
                if (iBulletLoadLifeCycle != null) {
                    iBulletLoadLifeCycle.onFallback(uri, th);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                InterfaceC1536120py3 interfaceC1536120py3 = C1256270igg.LIZJ.LIZIZ().LJIILIIL;
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                IBulletLoadLifeCycle iBulletLoadLifeCycle = iBulletLoadLifeCycleLIZJ;
                if (iBulletLoadLifeCycle != null) {
                    iBulletLoadLifeCycle.onKitViewCreate(uri, iKitViewService);
                }
                if (iKitViewService != null) {
                    this.a = new WeakReference<>(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                IBulletLoadLifeCycle iBulletLoadLifeCycle = iBulletLoadLifeCycleLIZJ;
                if (iBulletLoadLifeCycle != null) {
                    iBulletLoadLifeCycle.onKitViewDestroy(uri, iKitViewService, th);
                }
                WeakReference<IKitViewService> weakReference = this.a;
                if (weakReference != null) {
                    weakReference.clear();
                }
                if (th != null) {
                    ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onMonitorInstanceRemoved: ");
                    sb.append(th.getMessage());
                    StringBuilderCache.release(sb);
                    C0KZV.LIZIZ("RifleMonitor");
                    InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory2.provideInstance(InterfaceC1542580q8T.class);
                    if (interfaceC1542580q8T != null) {
                        interfaceC1542580q8T.LJIILJJIL(contextProviderFactory2);
                    }
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final List<?> createBehaviors(ContextProviderFactory contextProviderFactory) {
        List<Object> listCreateBehaviors;
        final ILynxBehaviorProvider iLynxBehaviorProvider = (ILynxBehaviorProvider) contextProviderFactory.provideInstance(ILynxBehaviorProvider.class);
        contextProviderFactory.registerHolder(ILynxBehaviorProvider.class, new ILynxBehaviorProvider() { // from class: X.0q7c
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider
            public final List<Object> createBehaviors(ContextProviderFactory contextProviderFactory2) {
                List<Object> listCreateBehaviors2;
                List<Object> listCreateBehaviors3;
                ArrayList arrayList = new ArrayList();
                ILynxBehaviorProvider iLynxBehaviorProvider2 = iLynxBehaviorProvider;
                if (iLynxBehaviorProvider2 != null && (listCreateBehaviors3 = iLynxBehaviorProvider2.createBehaviors(contextProviderFactory2)) != null) {
                    arrayList.addAll(listCreateBehaviors3);
                }
                ILynxBehaviorProvider iLynxBehaviorProvider3 = this.LIZ.a;
                if (iLynxBehaviorProvider3 != null && (listCreateBehaviors2 = iLynxBehaviorProvider3.createBehaviors(contextProviderFactory2)) != null) {
                    arrayList.addAll(listCreateBehaviors2);
                }
                return arrayList;
            }
        });
        List<?> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qsC
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new FlattenUIImage(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIImage(lynxContext);
            }
        }, new Behavior() { // from class: X.0qru
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIFilterImage(lynxContext);
            }
        }, new Behavior() { // from class: X.0qs1
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new FrescoInlineImageShadowNode();
            }
        }, new Behavior() { // from class: X.0qEM
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIView(lynxContext);
            }
        }, new Behavior() { // from class: X.0qEN
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIView(lynxContext);
            }
        });
        ILynxBehaviorProvider iLynxBehaviorProvider2 = (ILynxBehaviorProvider) contextProviderFactory.provideInstance(ILynxBehaviorProvider.class);
        if (iLynxBehaviorProvider2 != null && (listCreateBehaviors = iLynxBehaviorProvider2.createBehaviors(contextProviderFactory)) != null && (!listCreateBehaviors.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listCreateBehaviors) {
                if (obj instanceof Behavior) {
                    arrayList.add(obj);
                }
            }
            listMutableListOf.addAll(arrayList);
        }
        return listMutableListOf;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Map<String, Object> getConstants(ContextProviderFactory contextProviderFactory) {
        int iPx2dip;
        int iPx2dip2;
        Locale locale;
        Map<String, Object> map;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            Context context = (Context) contextProviderFactory.provideInstance(Context.class);
            if (context != null) {
                int i = C1543300q9d.LIZ;
                if (i <= 0) {
                    Object systemService = context.getSystemService("window");
                    if (systemService != null) {
                        Point point = new Point();
                        ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
                        int i2 = point.x;
                        C1543300q9d.LIZ = i2;
                        int i3 = point.y;
                        C1543300q9d.LIZIZ = i3;
                        if (i2 == 0 || i3 == 0) {
                            Resources resources = context.getResources();
                            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
                            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                            C1543300q9d.LIZ = displayMetrics.widthPixels;
                            C1543300q9d.LIZIZ = displayMetrics.heightPixels;
                        }
                        i = C1543300q9d.LIZ;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
                    }
                }
                iPx2dip2 = UIUtils.px2dip(context, i);
                int i4 = C1543300q9d.LIZIZ;
                if (i4 <= 0) {
                    Object systemService2 = context.getSystemService("window");
                    if (systemService2 != null) {
                        Point point2 = new Point();
                        ((WindowManager) systemService2).getDefaultDisplay().getRealSize(point2);
                        int i5 = point2.x;
                        C1543300q9d.LIZ = i5;
                        int i6 = point2.y;
                        C1543300q9d.LIZIZ = i6;
                        if (i5 == 0 || i6 == 0) {
                            Resources resources2 = context.getResources();
                            Intrinsics.checkExpressionValueIsNotNull(resources2, "context.resources");
                            DisplayMetrics displayMetrics2 = resources2.getDisplayMetrics();
                            C1543300q9d.LIZ = displayMetrics2.widthPixels;
                            C1543300q9d.LIZIZ = displayMetrics2.heightPixels;
                        }
                        i4 = C1543300q9d.LIZIZ;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
                    }
                }
                iPx2dip = UIUtils.px2dip(context, i4);
            } else {
                iPx2dip = 0;
                iPx2dip2 = 0;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("screenWidth", Integer.valueOf(iPx2dip2));
            linkedHashMap.put("screenHeight", Integer.valueOf(iPx2dip));
            linkedHashMap.put("os", "android");
            String str = Build.VERSION.RELEASE;
            Intrinsics.checkExpressionValueIsNotNull(str, "android.os.Build.VERSION.RELEASE");
            linkedHashMap.put("osVersion", str);
            linkedHashMap.put("channel", iHostContextDepend.getChannel());
            linkedHashMap.put("region", iHostContextDepend.getRegion());
            linkedHashMap.put("appName", iHostContextDepend.getAppName());
            linkedHashMap.put("appVersion", iHostContextDepend.getVersionName());
            linkedHashMap.put("updateVersionCode", iHostContextDepend.getUpdateVersion());
            RifleUtils rifleUtils = RifleUtils.LIZLLL;
            Context applicationContext = iHostContextDepend.getApplication().getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "it.getApplication().applicationContext");
            rifleUtils.getClass();
            if (Build.VERSION.SDK_INT >= 24) {
                Resources resources3 = applicationContext.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources3, "context.resources");
                Configuration configuration = resources3.getConfiguration();
                Intrinsics.checkExpressionValueIsNotNull(configuration, "context.resources.configuration");
                locale = configuration.getLocales().get(0);
            } else {
                Resources resources4 = applicationContext.getResources();
                Intrinsics.checkExpressionValueIsNotNull(resources4, "context.resources");
                locale = resources4.getConfiguration().locale;
            }
            linkedHashMap.put("language", String.valueOf(locale));
            linkedHashMap.put("appLanguage", iHostContextDepend.getLanguage());
            linkedHashMap.put("aid", Integer.valueOf(iHostContextDepend.getAppId()));
            Context context2 = iHostContextDepend.getApplication().getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            linkedHashMap.put("statusBarHeight", Integer.valueOf(UIUtils.px2dip(context2, C853510XTm.LIZ(context2))));
            linkedHashMap.put("deviceId", iHostContextDepend.getDeviceId());
            linkedHashMap.put("appTheme", iHostContextDepend.getSkinName());
            try {
                linkedHashMap.put("maxMemory", Long.valueOf(Runtime.getRuntime().maxMemory() / 1048576));
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.RifleDefaultLynxGlobalConfigServiceProvider", "gcon50", "java/lang/ClassCastException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (NullPointerException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.RifleDefaultLynxGlobalConfigServiceProvider", "gcon50", "java/lang/NullPointerException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            C497980JYb c497980JYb = (C497980JYb) contextProviderFactory.provideInstance(C497980JYb.class);
            if (c497980JYb != null && (map = c497980JYb.LIZ) != null) {
                linkedHashMap.putAll(map);
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }
}
