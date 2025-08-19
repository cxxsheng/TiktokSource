package X;

import Y.AObjectS286S0100000_16;
import Y.AObjectS350S0200000_16;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C687470Qr8 extends LogicComponent<C0GRP> implements C0GRP, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public static final String h;
    public final ObjectContainer a;
    public final C687470Qr8 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public String f;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC689590QuY s0() {
        return (InterfaceC689590QuY) this.c.getValue(this, g[0]);
    }

    public final InterfaceC687510QrC t0() {
        return (InterfaceC687510QrC) this.d.getValue(this, g[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C687470Qr8.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C687470Qr8.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C687470Qr8.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        h = "BackToRecordComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 != null) {
            interfaceC689590QuYS0.R0().observe(this, new AObjectS286S0100000_16(this, 624));
        }
        InterfaceC687510QrC interfaceC687510QrCT0 = t0();
        if (interfaceC687510QrCT0 != null) {
            interfaceC687510QrCT0.D11().observe(this, new AObjectS350S0200000_16(this, interfaceC687510QrCT0, 67));
        }
    }

    @Override // X.C0GRP
    public final void fr() {
        String uiTag;
        CameraShootMode cameraShootModeD2;
        String str;
        InterfaceC689590QuY interfaceC689590QuYS0 = s0();
        if (interfaceC689590QuYS0 == null || (uiTag = interfaceC689590QuYS0.P1()) == null) {
            InterfaceC687510QrC interfaceC687510QrCT0 = t0();
            if (interfaceC687510QrCT0 != null && (cameraShootModeD2 = interfaceC687510QrCT0.d2()) != null) {
                uiTag = cameraShootModeD2.getUiTag();
            } else {
                uiTag = null;
            }
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h);
        sb.append(" invoke backToRecordTab [preShootTab, currentTabTag]: [");
        sb.append(this.f);
        sb.append(", ");
        sb.append(uiTag);
        sb.append(']');
        ToolsLogUtil.d(c1339120kqJ, StringBuilderCache.release(sb));
        FamiliarRecordPageUtil.LIZJ.getClass();
        if (Intrinsics.areEqual(uiTag, FamiliarRecordPageUtil.LJIIJJI)) {
            str = "multi_photo_send_tab";
        } else if (Intrinsics.areEqual(uiTag, FamiliarRecordPageUtil.LJIIL)) {
            str = "mv_tab";
        } else if (Intrinsics.areEqual(uiTag, FamiliarRecordPageUtil.LJIILJJIL)) {
            str = "theme_tab";
        } else if (Intrinsics.areEqual(uiTag, FamiliarRecordPageUtil.LJIILIIL)) {
            str = "aigc_create";
        } else if (Intrinsics.areEqual(uiTag, CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag())) {
            str = "inspiration";
        } else {
            str = "";
        }
        CreativeMonitorExperiment.LJII("return_shoot", new ALambdaS141S1100000_16(this, str, 70));
        if (FamiliarRecordPageUtil.LJIIJ(this.f)) {
            InterfaceC689590QuY interfaceC689590QuYS02 = s0();
            if (interfaceC689590QuYS02 != null) {
                interfaceC689590QuYS02.E6(0, FamiliarRecordPageUtil.LJIIIZ);
            }
            InterfaceC687510QrC interfaceC687510QrCT02 = t0();
            if (interfaceC687510QrCT02 != null) {
                interfaceC687510QrCT02.pG(0, CameraShootModeKt.findCameraShootModeByTagNonNull(this.f), true);
                return;
            }
            return;
        }
        if (FamiliarRecordPageUtil.LJIIJJI(this.f)) {
            InterfaceC689590QuY interfaceC689590QuYS03 = s0();
            if (interfaceC689590QuYS03 != null) {
                interfaceC689590QuYS03.E6(0, C687760Qrb.LIZ);
            }
            InterfaceC687510QrC interfaceC687510QrCT03 = t0();
            if (interfaceC687510QrCT03 == null) {
                return;
            }
            interfaceC687510QrCT03.pG(0, CameraShootModeKt.findCameraShootModeByTagNonNull(this.f), true);
            return;
        }
        String str2 = this.f;
        if (!TextUtils.equals(str2, FamiliarRecordPageUtil.LJI) && !TextUtils.equals(str2, FamiliarRecordPageUtil.LJIIZILJ)) {
            InterfaceC689590QuY interfaceC689590QuYS04 = s0();
            if (interfaceC689590QuYS04 != null) {
                interfaceC689590QuYS04.E6(0, FamiliarRecordPageUtil.LJIIIZ);
            }
            InterfaceC687510QrC interfaceC687510QrCT04 = t0();
            if (interfaceC687510QrCT04 == null) {
                return;
            }
            interfaceC687510QrCT04.pG(0, CameraShootMode.SHOOT_MODE_PHOTO, true);
            return;
        }
        InterfaceC689590QuY interfaceC689590QuYS05 = s0();
        if (interfaceC689590QuYS05 != null) {
            interfaceC689590QuYS05.E6(0, this.f);
        }
        InterfaceC687510QrC interfaceC687510QrCT05 = t0();
        if (interfaceC687510QrCT05 == null) {
            return;
        }
        interfaceC687510QrCT05.pG(0, CameraShootModeKt.findCameraShootModeByTagNonNull(this.f), true);
    }

    public C687470Qr8(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.e = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.f = C739390Ssg.LIZJ(R.string.__res_0x7f117443);
    }
}
