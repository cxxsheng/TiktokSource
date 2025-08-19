package com.bytedance.android.annie.business.lynx;

import X.C1486310ofi;
import X.InterfaceC1483570obI;
import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.monitor.deviceperf.ScrollInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.Behavior;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.xml.transform.Transformer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXLiveLynxGlobalConfigService extends BaseLynxGlobalConfigService {
    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final ILynxClientDelegate createGlobalClientDelegate(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new ILynxClientDelegate(providerFactory) { // from class: X.0pvm
            public final CopyOnWriteArrayList<C1538050q1A> a;

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void loadImage(IKitViewService iKitViewService, Context context, String str, String str2, float f, float f2, Transformer transformer, Function2<Object, ? super Throwable, Unit> handler) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(handler, "handler");
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onDataUpdated(IKitViewService iKitViewService) {
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onScrollStart(ScrollInfo scrollInfo) {
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onScrollStop(ScrollInfo scrollInfo) {
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingSetup(Map<String, Object> map) {
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final String shouldRedirectImageUrl(String str) {
                return null;
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onRuntimeReady(IKitViewService iKitViewService) {
                Iterator<C1538050q1A> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            {
                AnnieXLiveHybridComponent annieXLiveHybridComponent;
                CopyOnWriteArrayList<C1538050q1A> copyOnWriteArrayList;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                Object objProvideInstance = providerFactory.provideInstance(IHybridComponent.class);
                this.a = (!(objProvideInstance instanceof AnnieXLiveHybridComponent) || (annieXLiveHybridComponent = (AnnieXLiveHybridComponent) objProvideInstance) == null || (copyOnWriteArrayList = annieXLiveHybridComponent.q) == null) ? new CopyOnWriteArrayList<>() : copyOnWriteArrayList;
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
                LynxView lynxView;
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                    Iterator<C1538050q1A> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().LJIIIIZZ(lynxView);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                LynxView lynxView;
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                    Iterator<C1538050q1A> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().LJIIJ(lynxView);
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageUpdate(IKitViewService iKitViewService) {
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if ((viewRealView instanceof LynxView) && viewRealView != null) {
                    Iterator<C1538050q1A> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                View viewRealView;
                Iterator<C1538050q1A> it = this.a.iterator();
                while (it.hasNext()) {
                    C1538050q1A next = it.next();
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    next.LIZIZ(viewRealView, null, str);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if ((viewRealView instanceof LynxView) && viewRealView != null) {
                    Iterator<C1538050q1A> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                View viewRealView;
                Iterator<C1538050q1A> it = this.a.iterator();
                while (it.hasNext()) {
                    C1538050q1A next = it.next();
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    next.LJ(viewRealView, str, null, false);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, String str) {
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if ((viewRealView instanceof LynxView) && viewRealView != null) {
                    Iterator<C1538050q1A> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onUpdatePerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if ((viewRealView instanceof LynxView) && viewRealView != null) {
                    Iterator<C1538050q1A> it = this.a.iterator();
                    while (it.hasNext()) {
                        it.next().getClass();
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                LynxView lynxView;
                View viewRealView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                }
                if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                    Iterator<C1538050q1A> it = this.a.iterator();
                    while (it.hasNext()) {
                        C1538050q1A next = it.next();
                        if (lynxError != null) {
                            next.LJIIL(lynxView, new com.lynx.tasm.LynxError(lynxError.getMsg(), lynxError.getCode()));
                        }
                    }
                }
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
    public final List<Behavior> createBehaviors(ContextProviderFactory providerFactory) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        try {
            InterfaceC1483570obI interfaceC1483570obI = C1486310ofi.LIZ().LIZ;
            if (interfaceC1483570obI == null || (objCreateFailure = interfaceC1483570obI.provide()) == null) {
                objCreateFailure = CollectionsKt__CollectionsKt.emptyList();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.ly.ann61", "cbeh1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List) objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0112  */
    @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> getConstants(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r18) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.lynx.AnnieXLiveLynxGlobalConfigService.getConstants(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):java.util.Map");
    }
}
