package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.bytedance.android.sif.utils.SifUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.xelement.LynxAudio;
import com.bytedance.ies.xelement.LynxScrollView;
import com.bytedance.ies.xelement.audiott.LynxAudioTTView;
import com.bytedance.ies.xelement.banner.LynxSwiperItemView;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.ies.xelement.input.AutoHeightInputShadowNode;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ies.xelement.live.LynxLiveLight;
import com.bytedance.ies.xelement.live.LynxLiveView;
import com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy;
import com.bytedance.ies.xelement.text.inlineimage.LynxInlineImageShadowNode;
import com.bytedance.ies.xelement.text.inlinetext.LynxInlineTextShadowNode;
import com.bytedance.ies.xelement.text.inlinetruncation.LynxInlineTruncationShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextUI;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldHeader;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlot;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldSlotDrag;
import com.bytedance.ies.xelement.viewpager.childitem.LynxFoldToolbar;
import com.bytedance.ies.xelement.viewpager.foldview.LynxFoldViewNG;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.lynx.component.svg.UISvg;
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
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545910qDq extends BaseLynxGlobalConfigService {
    public final InterfaceC1545880qDn a;

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final Class<? extends ISchemaModel> getModelType() {
        return C1548510qI2.class;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    public final List<Class<? extends ISchemaModel>> getExtraModelType() {
        return CollectionsKt__CollectionsJVMKt.listOf(C1548490qI0.class);
    }

    public C1545910qDq(InterfaceC1545880qDn interfaceC1545880qDn) {
        this.a = interfaceC1545880qDn;
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final ILynxClientDelegate createGlobalClientDelegate(ContextProviderFactory providerFactory) {
        final C1548050qHI c1548050qHILIZ;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        InterfaceC1543700qAH interfaceC1543700qAH = (InterfaceC1543700qAH) providerFactory.provideInstance(InterfaceC1543700qAH.class);
        if (interfaceC1543700qAH != null) {
            c1548050qHILIZ = interfaceC1543700qAH.LIZ();
        } else {
            c1548050qHILIZ = null;
        }
        return new ILynxClientDelegate.Base() { // from class: X.0pmP
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onLoadSuccess(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageUpdate(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onPageUpdate(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onRuntimeReady(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onRuntimeReady(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onFirstScreen(iKitViewService);
                }
                InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
                if (interfaceC1542160q7n != null) {
                    interfaceC1542160q7n.LJJLIIIJLJLI();
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onFirstLoadPerfReady(iKitViewService, jSONObject);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onLoadFailed(iKitViewService, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onPageStart(iKitViewService, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onReceivedError(iKitViewService, lynxError);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onUpdatePerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onUpdatePerfReady(iKitViewService, jSONObject);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, String str) {
                ILynxClientDelegate iLynxClientDelegate = c1548050qHILIZ;
                if (iLynxClientDelegate != null) {
                    iLynxClientDelegate.onReceivedError(iKitViewService, str);
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
    public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
        final IBulletLoadLifeCycle iBulletLoadLifeCycleLIZJ;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        InterfaceC1543700qAH interfaceC1543700qAH = (InterfaceC1543700qAH) providerFactory.provideInstance(InterfaceC1543700qAH.class);
        if (interfaceC1543700qAH != null) {
            iBulletLoadLifeCycleLIZJ = interfaceC1543700qAH.LIZJ();
        } else {
            iBulletLoadLifeCycleLIZJ = null;
        }
        return new IBulletLoadLifeCycle.Base() { // from class: X.0cEM
            public WeakReference<IKitViewService> a;

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                IBulletLoadLifeCycle iBulletLoadLifeCycle = iBulletLoadLifeCycleLIZJ;
                if (iBulletLoadLifeCycle != null) {
                    iBulletLoadLifeCycle.onLoadUriSuccess(uri, iKitViewService);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFallback(uri, e);
                IBulletLoadLifeCycle iBulletLoadLifeCycle = iBulletLoadLifeCycleLIZJ;
                if (iBulletLoadLifeCycle != null) {
                    iBulletLoadLifeCycle.onFallback(uri, e);
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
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
                Intrinsics.checkNotNullParameter(uri, "uri");
                IBulletLoadLifeCycle iBulletLoadLifeCycle = iBulletLoadLifeCycleLIZJ;
                if (iBulletLoadLifeCycle != null) {
                    iBulletLoadLifeCycle.onKitViewDestroy(uri, iKitViewService, th);
                }
                WeakReference<IKitViewService> weakReference = this.a;
                if (weakReference != null) {
                    weakReference.clear();
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final List<?> createBehaviors(ContextProviderFactory providerFactory) {
        List<Object> listCreateBehaviors;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        final InterfaceC1545880qDn interfaceC1545880qDn = (InterfaceC1545880qDn) providerFactory.provideInstance(InterfaceC1545880qDn.class);
        providerFactory.registerHolder(InterfaceC1545880qDn.class, new InterfaceC1545880qDn() { // from class: X.0qDo
            @Override // X.InterfaceC1545880qDn
            public final List<Object> createBehaviors(ContextProviderFactory providerFactory2) {
                List<Object> listCreateBehaviors2;
                List<Object> listCreateBehaviors3;
                Intrinsics.checkNotNullParameter(providerFactory2, "providerFactory");
                ArrayList arrayList = new ArrayList();
                InterfaceC1545880qDn interfaceC1545880qDn2 = interfaceC1545880qDn;
                C1545910qDq c1545910qDq = this;
                if (interfaceC1545880qDn2 != null && (listCreateBehaviors3 = interfaceC1545880qDn2.createBehaviors(providerFactory2)) != null) {
                    arrayList.addAll(listCreateBehaviors3);
                }
                InterfaceC1545880qDn interfaceC1545880qDn3 = c1545910qDq.a;
                if (interfaceC1545880qDn3 != null && (listCreateBehaviors2 = interfaceC1545880qDn3.createBehaviors(providerFactory2)) != null) {
                    arrayList.addAll(listCreateBehaviors2);
                }
                return arrayList;
            }
        });
        List<?> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qs7
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new FlattenUIImage(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIImage(lynxContext);
            }
        }, new Behavior() { // from class: X.0qrt
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIFilterImage(lynxContext);
            }
        }, new Behavior() { // from class: X.0qs0
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new FrescoInlineImageShadowNode();
            }
        }, new Behavior() { // from class: X.0qEK
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIView(context);
            }
        }, new Behavior() { // from class: X.0qEL
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIView(context);
            }
        }, new Behavior() { // from class: X.0qrs
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIFilterImage(context);
            }
        }, new Behavior() { // from class: X.0qGG
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxBytedLottieView(context, "");
            }
        }, new Behavior() { // from class: X.1EhC
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxTextShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextUI(context);
            }
        }, new Behavior() { // from class: X.1EhI
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineTextShadowNode();
            }
        }, new Behavior() { // from class: X.0qZj
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineImageShadowNode();
            }
        }, new Behavior() { // from class: X.1EhJ
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineTruncationShadowNode();
            }
        }, new Behavior() { // from class: X.0qF5
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperView(context);
            }
        }, new Behavior() { // from class: X.0qF6
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperView(context);
            }
        }, new Behavior() { // from class: X.0qFw
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperItemView(context);
            }
        }, new Behavior() { // from class: X.0qFx
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperItemView(context);
            }
        }, new Behavior() { // from class: X.0aZ7
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxLiveView(context);
            }
        }, new Behavior() { // from class: X.0aYg
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxLiveLight(context);
            }
        }, new Behavior() { // from class: X.0qDx
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxAudio(context);
            }
        }, new Behavior() { // from class: X.0qEG
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxAudioTTView(context);
            }
        }, new Behavior() { // from class: X.0qEC
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxOverlayViewProxy(context);
            }
        }, new Behavior() { // from class: X.0qIa
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxInputView(context);
            }
        }, new Behavior() { // from class: X.0qZb
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoHeightInputShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextAreaView(context);
            }
        }, new Behavior() { // from class: X.0qZd
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoHeightInputShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextAreaView(context);
            }
        }, new Behavior() { // from class: X.0qDr
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UISvg(context);
            }
        }, new Behavior() { // from class: X.0qE6
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxScrollView(context);
            }
        }, new Behavior() { // from class: X.0qDs
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxFoldViewNG(context);
            }
        }, new Behavior() { // from class: X.0qDv
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxFoldToolbar(context);
            }
        }, new Behavior() { // from class: X.0qDw
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxFoldHeader(context);
            }
        }, new Behavior() { // from class: X.0qDt
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxFoldSlot(context);
            }
        }, new Behavior() { // from class: X.0qDu
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxFoldSlotDrag(context);
            }
        });
        InterfaceC1545880qDn interfaceC1545880qDn2 = (InterfaceC1545880qDn) providerFactory.provideInstance(InterfaceC1545880qDn.class);
        if (interfaceC1545880qDn2 != null && (listCreateBehaviors = interfaceC1545880qDn2.createBehaviors(providerFactory)) != null && (!listCreateBehaviors.isEmpty())) {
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
    public final Map<String, Object> getConstants(ContextProviderFactory providerFactory) {
        int iPx2dip;
        int iPx2dip2;
        Locale locale;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            Context context = (Context) providerFactory.provideInstance(Context.class);
            if (context != null) {
                iPx2dip2 = UIUtils.px2dip(context, ScreenUtils.INSTANCE.getScreenWidth(context));
                iPx2dip = UIUtils.px2dip(context, BulletDeviceUtils.INSTANCE.getScreenHeight(context));
            } else {
                iPx2dip = 0;
                iPx2dip2 = 0;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("screenWidth", Integer.valueOf(iPx2dip2));
            linkedHashMap.put("screenHeight", Integer.valueOf(iPx2dip));
            linkedHashMap.put("os", "android");
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            linkedHashMap.put("osVersion", RELEASE);
            linkedHashMap.put("channel", iHostContextDepend.getChannel());
            linkedHashMap.put("region", iHostContextDepend.getRegion());
            linkedHashMap.put("appName", iHostContextDepend.getAppName());
            linkedHashMap.put("appVersion", iHostContextDepend.getVersionName());
            linkedHashMap.put("updateVersionCode", iHostContextDepend.getUpdateVersion());
            Lazy lazy = SifUtils.LIZ;
            Context applicationContext = iHostContextDepend.getApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "it.getApplication().applicationContext");
            if (Build.VERSION.SDK_INT >= 24) {
                locale = applicationContext.getResources().getConfiguration().getLocales().get(0);
            } else {
                locale = applicationContext.getResources().getConfiguration().locale;
            }
            linkedHashMap.put("language", String.valueOf(locale));
            linkedHashMap.put("appLanguage", iHostContextDepend.getLanguage());
            linkedHashMap.put("aid", Integer.valueOf(iHostContextDepend.getAppId()));
            Context context2 = iHostContextDepend.getApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            linkedHashMap.put("statusBarHeight", Integer.valueOf(UIUtils.px2dip(context2, C452130HhQ.LIZ(context2))));
            linkedHashMap.put("deviceId", iHostContextDepend.getDeviceId());
            linkedHashMap.put("appTheme", iHostContextDepend.getSkinName());
            try {
                linkedHashMap.put("maxMemory", Long.valueOf(Runtime.getRuntime().maxMemory() / 1048576));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.SifDefaultLynxGlobalConfigServiceProvider", "gcon50", "java/lang/Exception", ProfileManager.VERSION);
            }
            C497970JYa c497970JYa = (C497970JYa) providerFactory.provideInstance(C497970JYa.class);
            if (c497970JYa != null && (map = c497970JYa.LIZ) != null) {
                linkedHashMap.putAll(map);
            }
            return linkedHashMap;
        }
        return new LinkedHashMap();
    }
}
