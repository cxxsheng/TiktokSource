package X;

import Y.AObjectS282S0100000_9;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428530GkS extends LogicComponent<InterfaceC428550GkU> implements InterfaceC680210QfQ, InterfaceC428550GkU, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C428530GkS d;
    public final AObjectS282S0100000_9 e;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "AigcTemplateAsyncCloseForDraftComponent";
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

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC740260Su5) this.b.getValue(this, f[0])).eO().observe(this, this.e);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC740260Su5) this.b.getValue(this, f[0])).eO().LIZ(this.e);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C428530GkS.class, "templateLoadingApi", "getTemplateLoadingApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/ui/TemplateLoadingApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C428530GkS.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C428530GkS(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC740260Su5.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = this;
        this.e = new AObjectS282S0100000_9(this, 6);
    }
}
