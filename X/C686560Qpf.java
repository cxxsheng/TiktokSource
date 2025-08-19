package X;

import Y.AObjectS286S0100000_16;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent;
import com.ss.android.ugc.gamora.recorder.qrcode.impl.ScanQRCodeComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686560Qpf extends RecordStickerGreyCoreComponent<InterfaceC686430QpS> implements InterfaceC686430QpS {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C680160QfL a;
    public final C680160QfL b;
    public final C680390Qfi c;
    public final C686550Qpe d;
    public final C686560Qpf e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    public final InterfaceC697230RGk getStickerCoreApiComponent() {
        return (InterfaceC697230RGk) this.c.getValue(this, f[2]);
    }

    @Override // com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent
    public final boolean enableTryApplyGrayEffect() {
        ScanQRCodeComponent scanQRCodeComponent = (ScanQRCodeComponent) this.d.getValue(this, f[3]);
        boolean z = false;
        if (scanQRCodeComponent != null && (Intrinsics.areEqual(scanQRCodeComponent.h, new AbstractC686590Qpi() { // from class: X.0Qpg
        }) || Intrinsics.areEqual(scanQRCodeComponent.h, new AbstractC686590Qpi() { // from class: X.0Qph
        }))) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680160QfL c680160QfL = this.a;
        KProperty<?>[] kPropertyArr = f;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC689590QuY != null) {
            interfaceC689590QuY.R0().observe(this, new AObjectS286S0100000_16(this, 898));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.b.getValue(this, kPropertyArr[1]);
        if (interfaceC687510QrC != null) {
            interfaceC687510QrC.D11().observe(this, new AObjectS286S0100000_16(this, 899));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C686560Qpf.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C686560Qpf.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C686560Qpf.class, "stickerCoreApiComponent", "getStickerCoreApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C686560Qpf.class, "scanQRCodeComponent", "getScanQRCodeComponent()Lcom/ss/android/ugc/gamora/recorder/qrcode/impl/ScanQRCodeComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.sticker.grey.RecordStickerGreyCoreComponent
    public final boolean enableApplyEffect() {
        String bottomTab;
        CameraShootMode cameraShootModeD2;
        C680160QfL c680160QfL = this.a;
        KProperty<?>[] kPropertyArr = f;
        InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC689590QuY == null || (bottomTab = interfaceC689590QuY.P1()) == null) {
            InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.b.getValue(this, kPropertyArr[1]);
            if (interfaceC687510QrC != null && (cameraShootModeD2 = interfaceC687510QrC.d2()) != null) {
                bottomTab = cameraShootModeD2.getUiTag();
            } else {
                bottomTab = "";
            }
        }
        String str = C687760Qrb.LIZ;
        Intrinsics.checkNotNullParameter(bottomTab, "bottomTab");
        if (!Intrinsics.areEqual(C739390Ssg.LIZJ(R.string.__res_0x7f117443), bottomTab) && !Intrinsics.areEqual(C687760Qrb.LIZ, bottomTab)) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (!Intrinsics.areEqual(FamiliarRecordPageUtil.LIZLLL, bottomTab) && !Intrinsics.areEqual(FamiliarRecordPageUtil.LJFF, bottomTab)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C686560Qpf(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = C680170QfM.LIZIZ(getDiContainer(), InterfaceC689590QuY.class);
        this.b = C680170QfM.LIZIZ(getDiContainer(), InterfaceC687510QrC.class);
        this.c = new C680390Qfi(getDiContainer());
        this.d = new C686550Qpe(getDiContainer());
        this.e = this;
    }
}
