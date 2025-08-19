package X;

import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.base.HybridKitError;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.hybrid.param.LoadSession;

/* renamed from: X.0qep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562640qep extends IHybridKitLifeCycle {
    public final HybridContext LIZ;
    public final IHybridKitLifeCycle LIZIZ;

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onPostKitCreated() {
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onPostKitCreated();
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onClearContext() {
        HybridContext hybridContext = this.LIZ;
        String containerId = hybridContext.LJIIIIZZ;
        if (containerId == null) {
            containerId = hybridContext.getContainerId();
        }
        HybridEnvironment.LJI.getClass();
        C1562830qf8.LIZ().LIZJ.remove(containerId);
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onDestroy();
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onDestroy() {
        HybridContext hybridContext = this.LIZ;
        String containerId = hybridContext.LJIIIIZZ;
        if (containerId == null) {
            containerId = hybridContext.getContainerId();
        }
        ContainerStandardApi.INSTANCE.invalidateID(containerId);
        HybridEnvironment.LJI.getClass();
        InterfaceC1563170qfg interfaceC1563170qfg = C1562830qf8.LIZ().LIZJ.get(containerId);
        if (interfaceC1563170qfg != null) {
            interfaceC1563170qfg.release();
        }
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onDestroy();
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onPreKitCreate() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContainerStandardApi.INSTANCE.collectString(this.LIZ.getContainerId(), "container_name", "HybridKit");
        C1562740qez.LIZ(this.LIZ.getContainerId(), "prepare_component_start", jCurrentTimeMillis);
        this.LIZ.LIZ(LoadSession.class);
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onPreKitCreate();
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFinish(IKitView iKitView) {
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadFinish(iKitView);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onRuntimeReady(HybridKitType hybridKitType) {
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onRuntimeReady(hybridKitType);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void LIZ(IKitView iKitView) {
        C1562740qez.LIZ(this.LIZ.getContainerId(), "prepare_component_end", System.currentTimeMillis());
        this.LIZ.LIZ(LoadSession.class);
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.LIZ(iKitView);
        }
    }

    public C1562640qep(HybridContext hybridContext, IHybridKitLifeCycle iHybridKitLifeCycle) {
        this.LIZ = hybridContext;
        this.LIZIZ = iHybridKitLifeCycle;
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadStart(IKitView iKitView, String str) {
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadStart(iKitView, str);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFailed(IKitView iKitView, String str) {
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadFailed(iKitView, str);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFailed(IKitView iKitView, String str, HybridKitError hybridKitError) {
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadFailed(iKitView, str, hybridKitError);
        }
    }

    @Override // com.bytedance.lynx.hybrid.base.IHybridKitLifeCycle
    public final void onLoadFailed(IKitView iKitView, String str, String str2) {
        IHybridKitLifeCycle iHybridKitLifeCycle = this.LIZIZ;
        if (iHybridKitLifeCycle != null) {
            iHybridKitLifeCycle.onLoadFailed(iKitView, str, str2);
        }
    }
}
