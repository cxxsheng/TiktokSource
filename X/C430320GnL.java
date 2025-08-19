package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0GnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430320GnL extends LogicComponent<InterfaceC430330GnM> implements InterfaceC680210QfQ, InterfaceC430330GnM, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C430320GnL b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C430320GnL.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C430320GnL.class, "splitResultApi", "getSplitResultApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseProcessApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C430320GnL(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZ(diContainer, InterfaceC1375810lnU.class);
        new MutableLiveData();
        new MutableLiveData();
        this.b = this;
        this.c = "InfiniEditPreloadComponent";
    }
}
