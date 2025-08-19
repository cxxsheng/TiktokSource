package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.nita.Nita;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.performance.PreloadSceneConfigId;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385670m3O extends LogicComponent<C0SP7> implements C0SP7, InterfaceC1882870yzK, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "CreationScenePreloadComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    public C1385670m3O(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // X.C0SP7
    public final void gX0(final C0SRC config) {
        Intrinsics.checkNotNullParameter(config, "config");
        AbstractC1680290tia abstractC1680290tia = new AbstractC1680290tia() { // from class: X.0SRD
            @Override // X.AbstractC1680290tia, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.AbstractC1680280tiZ, com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return CollectionsKt___CollectionsKt.toIntArray(config.LIZIZ);
            }

            @Override // com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return config.LIZ.name();
            }

            @Override // X.AbstractC1680280tiZ, com.bytedance.nita.api.INitaView
            public final ViewGroup parent(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ViewGroup viewGroupInvoke = config.LIZJ.invoke();
                if (viewGroupInvoke == null) {
                    return new FrameLayout(context);
                }
                return viewGroupInvoke;
            }
        };
        abstractC1680290tia.b = C2274291DtI.LJ(this);
        abstractC1680290tia.c = config.LIZLLL;
        LifecycleOwner lifecycleOwnerInvoke = config.LJ.invoke();
        if (lifecycleOwnerInvoke != null) {
            abstractC1680290tia.d = lifecycleOwnerInvoke;
            lifecycleOwnerInvoke.getLifecycle().addObserver(abstractC1680290tia);
        }
        abstractC1680290tia.LIZ();
    }

    @Override // X.C0SP7
    public final View hA(PreloadSceneConfigId id, int i) {
        Intrinsics.checkNotNullParameter(id, "id");
        Nita nita = Nita.INSTANCE;
        String strName = id.name();
        Activity activityLJ = C2274291DtI.LJ(this);
        nita.getClass();
        if (Nita.LJIIJJI(i, activityLJ, strName)) {
            return nita.getNitaView(id.name()).getView(i, C2274291DtI.LJ(this), true);
        }
        return null;
    }
}
