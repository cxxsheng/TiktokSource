package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.globalconfig.CreationGlobalConfig;
import com.ss.android.ugc.aweme.publish.HealthScoreSwitch;
import com.ss.android.ugc.aweme.punished.CreativePunishedPromptComponent;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QR1, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QR1 extends CreativePunishedPromptComponent implements InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer b;
    public final String c;
    public final C680150QfK d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC683370QkW
    public final void z31(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QR1.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        CreationGlobalConfig.LIZLLL();
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = e;
        C0RYO.LIZIZ((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0]), "shoot_from_third");
        if (HealthScoreSwitch.LIZ().LIZJ() && Intrinsics.areEqual(C0RYO.LIZ((BaseShortVideoContext) this.d.getValue(this, kPropertyArr[0])), "shoot_from_third")) {
            t0("shoot_from_third");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QR1(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = diContainer;
        this.c = "HealthScoreSupportEditComponent";
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
    }
}
