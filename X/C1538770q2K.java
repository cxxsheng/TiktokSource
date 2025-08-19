package X;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q2K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538770q2K extends AbstractC1535220pwb {
    public final AnnieXLiveContext LIZ;
    public final AbstractC1535220pwb LIZIZ;
    public final InterfaceC1538840q2R LIZJ;
    public IContainer LIZLLL;

    @Override // X.AbstractC1535220pwb
    public final void LJIIIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZIZ.LJIIIZ(schema);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onRelease: ");
        sb.append(schema);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLifeCycle", StringBuilderCache.release(sb), this.LIZ);
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZJ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onRelease();
        }
    }

    public C1538770q2K(AnnieXLiveContext annieXLiveContext, AbstractC1535220pwb containerLifeCycle) {
        InterfaceC1538840q2R commonLifecycle;
        Intrinsics.checkNotNullParameter(containerLifeCycle, "containerLifeCycle");
        this.LIZ = annieXLiveContext;
        this.LIZIZ = containerLifeCycle;
        if (annieXLiveContext != null) {
            commonLifecycle = annieXLiveContext.getCommonLifecycle();
        } else {
            commonLifecycle = null;
        }
        this.LIZJ = commonLifecycle;
    }

    @Override // X.AbstractC1535220pwb
    public final void LIZ(String schema, IContainer container) {
        InterfaceC1538840q2R interfaceC1538840q2R;
        IHybridComponent.HybridType hybridType;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LIZ(schema, container);
        this.LIZIZ.LIZ(schema, container);
        View kitView = container.getKitView();
        if (kitView != null && (interfaceC1538840q2R = this.LIZJ) != null) {
            if (container.getKitType() == KitType.LYNX) {
                hybridType = IHybridComponent.HybridType.LYNX;
            } else {
                hybridType = IHybridComponent.HybridType.H5;
            }
            interfaceC1538840q2R.onAttachView(kitView, hybridType, container.getViewType());
        }
    }

    @Override // X.AbstractC1535220pwb
    public final void LJ(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJ(schema, container);
        this.LIZIZ.LJ(schema, container);
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZJ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareComponentEnd();
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onKitViewCreate: ");
        sb.append(schema);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLifeCycle", StringBuilderCache.release(sb), this.LIZ);
    }

    @Override // X.AbstractC1535220pwb
    public final void LJFF(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJFF(schema, container);
        this.LIZIZ.LJFF(schema, container);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onKitViewDestroy: ");
        sb.append(schema);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLifeCycle", StringBuilderCache.release(sb), this.LIZ);
    }

    @Override // X.AbstractC1535220pwb
    public final void LJII(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJII(schema, container);
        this.LIZIZ.LJII(schema, container);
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZJ;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onPrepareComponentStart();
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onLoadStart: ");
        sb.append(schema);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLifeCycle", StringBuilderCache.release(sb), this.LIZ);
    }

    @Override // X.AbstractC1535220pwb
    public final void LJIIIIZZ(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJIIIIZZ(schema, container);
        this.LIZIZ.LJIIIIZZ(schema, container);
        container.hideError();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onLoadSuccess: ");
        sb.append(schema);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLifeCycle", StringBuilderCache.release(sb), this.LIZ);
    }

    @Override // X.AbstractC1535220pwb
    public final void LJIIJ(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJIIJ(schema, container);
        this.LIZIZ.LJIIJ(schema, container);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onRuntimeReady: ");
        sb.append(schema);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLifeCycle", StringBuilderCache.release(sb), this.LIZ);
    }

    @Override // X.AbstractC1535220pwb
    public final void LIZIZ(int i, String errorMessage) {
        String containerId;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.LIZIZ.LIZIZ(i, errorMessage);
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZJ;
        View kitView = null;
        if (interfaceC1538840q2R != null) {
            interfaceC1538840q2R.onContainerError(null, i, errorMessage);
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message: ");
        sb.append(errorMessage);
        hybridLogger.e("AnnieXLifeCycle", StringBuilderCache.release(sb), null, null);
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        IContainer iContainer = this.LIZLLL;
        if (iContainer != null) {
            kitView = iContainer.getKitView();
        }
        IContainer iContainer2 = this.LIZLLL;
        if (iContainer2 == null || (containerId = iContainer2.getContainerId()) == null) {
            containerId = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZLLL);
        sb2.append(" onContainerError fail:");
        sb2.append(errorMessage);
        String strRelease = StringBuilderCache.release(sb2);
        containerStandardMonitorWrapper.getClass();
        ContainerStandardMonitorWrapper.LIZJ(kitView, containerId, strRelease);
    }

    @Override // X.AbstractC1535220pwb
    public final void LIZJ(String schema, AnnieXContainer container, Throwable throwable) {
        InterfaceC1538840q2R interfaceC1538840q2R;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super.LIZJ(schema, container, throwable);
        this.LIZIZ.LIZJ(schema, container, throwable);
        if (!(container instanceof InterfaceC1535690pxM) && (interfaceC1538840q2R = this.LIZJ) != null) {
            String message = throwable.getMessage();
            if (message == null) {
                message = "unknow message";
            }
            interfaceC1538840q2R.onFallback(LivePhotoEditExperiments.DEFAULT, message);
        }
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        String containerId = container.getContainerId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieXLiveFragment onFallback: ");
        sb.append(throwable.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        containerStandardMonitorWrapper.getClass();
        ContainerStandardMonitorWrapper.LIZJ(null, containerId, strRelease);
    }

    @Override // X.AbstractC1535220pwb
    public final void LJI(String schema, IContainer container, Throwable throwable) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super.LJI(schema, container, throwable);
        this.LIZIZ.LJI(schema, container, throwable);
        InterfaceC1538840q2R interfaceC1538840q2R = this.LIZJ;
        if (interfaceC1538840q2R != null) {
            View kitView = container.getKitView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnnieXLiveCard onLoadFailed:");
            sb.append(throwable.getMessage());
            interfaceC1538840q2R.onLoadFail(kitView, schema, StringBuilderCache.release(sb));
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("===onLoadFail: throwable is ");
        sb2.append(throwable.getMessage());
        sb2.append(' ');
        sb2.append(schema);
        C0XNP.LIZIZ(hybridLogger, "AnnieXLifeCycle", StringBuilderCache.release(sb2), this.LIZ);
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        View kitView2 = container.getKitView();
        String containerId = container.getContainerId();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("AnnieXLiveCard onLoadFailed:");
        sb3.append(throwable.getMessage());
        String strRelease = StringBuilderCache.release(sb3);
        containerStandardMonitorWrapper.getClass();
        ContainerStandardMonitorWrapper.LIZJ(kitView2, containerId, strRelease);
    }
}
