package X;

import Y.AObjectS292S0100000_49;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.placeholder.SettingListPlaceHolderScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1EHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282911EHe extends UISlotComponent<InterfaceC2282931EHg, SettingListPlaceHolderScene, C0USU, C2282921EHf> implements InterfaceC2282931EHg, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final Function0<C0USU> c;
    public final Function0<C2282921EHf> d;
    public final String e;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0USU> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2282921EHf> getSceneActions() {
        return this.d;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C2282911EHe.class, "componentLoadConditions", "getComponentLoadConditions()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/ComponentLoadConditions;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((C0SRB) this.b.getValue(this, f[0])).LIZ.observe(this, new AObjectS292S0100000_49(this, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2282911EHe(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0SRB.class);
        this.c = AFLambdaS317S0000000_19.get$arr$(943);
        this.d = AFLambdaS347S0000000_49.get$arr$(161);
        this.e = "SettingsListPlaceHolderComponent";
    }
}
