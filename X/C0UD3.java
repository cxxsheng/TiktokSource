package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.logic.StickerPanelLogicComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0UD3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UD3 extends LogicComponent<C0SPL> implements C0SPL, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C0UD3 d;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "StickerPanelFeatureComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0SPL
    public final boolean LJIIIIZZ() {
        return ((C0UD4) this.b.getValue(this, e[0])).LJIIIIZZ();
    }

    @Override // X.C0SPL
    public final C689040Qtf<Boolean> o0() {
        return ((C0UD4) this.b.getValue(this, e[0])).o0();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0UD3.class, "stickerPanelUIApi", "getStickerPanelUIApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/ui/StickerPanelUiComponentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0UD3.class, "stickerPanelLogicComponent", "getStickerPanelLogicComponent()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/feature/logic/StickerPanelLogicComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C0UD3(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0UD4.class);
        this.c = C680170QfM.LIZ(diContainer, StickerPanelLogicComponent.class);
        this.d = this;
    }

    @Override // X.C0SPL
    public final void LJJLIIJ(String str, boolean z) {
        ((C0UD4) this.b.getValue(this, e[0])).LJJLIIJ(str, z);
    }

    @Override // X.C0SPL
    public final void UY(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        ((StickerPanelLogicComponent) this.c.getValue(this, e[1])).UY(effect, z);
    }
}
