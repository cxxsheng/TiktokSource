package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Ty9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768260Ty9 extends LogicComponent<InterfaceC768240Ty7> implements InterfaceC680210QfQ, InterfaceC1882870yzK, InterfaceC768240Ty7 {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "AIEnhanceCompatDraftComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC768240Ty7
    public final void KZ() {
        InterfaceC1374430llG interfaceC1374430llG = (InterfaceC1374430llG) this.d.getValue(this, e[3]);
        if (interfaceC1374430llG != null) {
            interfaceC1374430llG.dz(false);
        }
    }

    @Override // X.InterfaceC768240Ty7
    public final void t81() {
        InterfaceC768280TyB interfaceC768280TyB = (InterfaceC768280TyB) this.c.getValue(this, e[2]);
        if (interfaceC768280TyB != null) {
            interfaceC768280TyB.Ko0(false);
        }
    }

    @Override // X.InterfaceC768240Ty7
    public final boolean Zv() {
        InterfaceC1374430llG interfaceC1374430llG;
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = e;
        if (!((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).fromDraft() || (interfaceC1374430llG = (InterfaceC1374430llG) this.d.getValue(this, kPropertyArr[3])) == null || !interfaceC1374430llG.m10()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC768240Ty7
    public final boolean l01() {
        InterfaceC768280TyB interfaceC768280TyB;
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = e;
        if (!((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[0])).fromDraft() || (interfaceC768280TyB = (InterfaceC768280TyB) this.c.getValue(this, kPropertyArr[2])) == null || !interfaceC768280TyB.Lh0()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C768260Ty9.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C768260Ty9.class, "hdrApi", "getHdrApi()Lcom/ss/android/ugc/aweme/tools/infini/enhancehdr/InfiniEnhanceHDRApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C768260Ty9.class, "smartBeautyApi", "getSmartBeautyApi()Lcom/ss/android/ugc/aweme/tools/infini/smartbeauty/InfiniSmartBeautyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C768260Ty9.class, "aiEnhanceApi", "getAiEnhanceApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/apply/AiEnhanceApplyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C768260Ty9(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC730560SeR.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC768280TyB.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC1374430llG.class);
    }
}
