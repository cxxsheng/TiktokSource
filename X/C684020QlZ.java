package X;

import Y.AObjectS286S0100000_16;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanRecordRootScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684020QlZ extends UIStateComponent<InterfaceC684090Qlg, C684000QlX, C684030Qla> implements InterfaceC684090Qlg, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C684020QlZ d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final Function0<C684000QlX> g;
    public final Function0<C684030Qla> h;
    public final Lazy i;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684000QlX> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684030Qla> getSceneActions() {
        return this.h;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C684020QlZ.class, "orientationApiComponent", "getOrientationApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/question/ScanOrientationApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C684020QlZ.class, "bottomTabComponent", "getBottomTabComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yR0;
        C692300Qyv c692300QyvSO;
        C692300Qyv c692300QyvVI0;
        super.onCreate();
        if (!this.a.isAdded((Scene) this.i.getValue())) {
            C1382280lxv.LIZ(this.a, this.c, (Scene) this.i.getValue(), "ScanCenterShootHintScene");
        }
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = j;
        InterfaceC684040Qlb interfaceC684040Qlb = (InterfaceC684040Qlb) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC684040Qlb != null && (c692300QyvVI0 = interfaceC684040Qlb.vI0()) != null) {
            c692300QyvVI0.observe(this, new AObjectS286S0100000_16(this, 251));
        }
        InterfaceC684040Qlb interfaceC684040Qlb2 = (InterfaceC684040Qlb) this.e.getValue(this, kPropertyArr[0]);
        if (interfaceC684040Qlb2 != null && (c692300QyvSO = interfaceC684040Qlb2.SO()) != null) {
            c692300QyvSO.observe(this, new AObjectS286S0100000_16(this, 252));
        }
        InterfaceC684120Qlj interfaceC684120Qlj = (InterfaceC684120Qlj) this.f.getValue(this, kPropertyArr[1]);
        if (interfaceC684120Qlj != null && (c694510R5yR0 = interfaceC684120Qlj.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 253));
        }
    }

    @Override // X.InterfaceC684090Qlg
    public final void wY0(boolean z) {
        ((Scene) this.i.getValue()).requireViewById(R.id._1u__res_0x7f0ab51c).setVisibility(0);
    }

    public C684020QlZ(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo8;
        this.d = this;
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684040Qlb.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
        this.g = AFLambdaS314S0000000_16.get$arr$(580);
        this.h = AFLambdaS314S0000000_16.get$arr$(581);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 624));
    }
}
