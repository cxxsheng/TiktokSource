package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.EnableSATCamera;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qmn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684780Qmn extends LogicComponent<InterfaceC684790Qmo> implements InterfaceC684790Qmo, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C684780Qmn c;
    public final C680150QfK d;
    public final C680160QfL e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.d.getValue(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C684780Qmn.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C684780Qmn.class, "recordRootSwitchApi", "getRecordRootSwitchApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordRootSwitchApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        if (EnableSATCamera.getValue()) {
            abstractC2274651Dts.add(R.id.voj, new C0QR4(getCameraApiComponent().c70()), "RecordSatCameraScene");
        }
        getCameraApiComponent().oS0().observe(this, new AObjectS286S0100000_16(this, 885));
    }

    public C684780Qmn(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parent;
        this.b = diContainer;
        this.c = this;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC688720Qt9.class);
    }
}
