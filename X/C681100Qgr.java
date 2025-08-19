package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681100Qgr extends UIStateComponent<InterfaceC683160QkB, C681080Qgp, C1248004nj> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final Function0<C681080Qgp> g;
    public final Function0<C1248004nj> h;
    public final C680450Qfo i;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C681080Qgp> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1248004nj> getSceneActions() {
        return this.h;
    }

    public final InterfaceC680880QgV s0() {
        return (InterfaceC680880QgV) this.d.getValue(this, j[0]);
    }

    public final InterfaceC690560Qw7 t0() {
        return (InterfaceC690560Qw7) this.e.getValue(this, j[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681100Qgr.class, "aigcShootModeApi", "getAigcShootModeApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/AIGCShootModeApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C681100Qgr.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C681100Qgr.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C681100Qgr.class, "aigcPhotoPreviewApi", "getAigcPhotoPreviewApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/preview/AIGCPhotoPreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C681100Qgr.class, Scene.SCENE_SERVICE, "getScene()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/dockbar/AIGCDockUIScene;", 0);
        Reflection.property1(propertyReference1Impl5);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        int i = this.b;
        C680450Qfo c680450Qfo = this.i;
        KProperty<?>[] kPropertyArr = j;
        abstractC2274651Dts.add(i, (Scene) c680450Qfo.getValue(this, kPropertyArr[4]), "aigc_dock_ui");
        s0().HB0().observe(this, new AObjectS286S0100000_16(this, 143));
        s0().s6().observe(this, new AObjectS286S0100000_16(this, 144));
        ((InterfaceC681110Qgs) this.f.getValue(this, kPropertyArr[3])).J11().observe(this, new AObjectS286S0100000_16(this, 145));
        s0().ud1().observe(this, new AObjectS286S0100000_16(this, 146));
    }

    public C681100Qgr(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC680880QgV.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC681110Qgs.class);
        this.g = new ALambdaS847S0100000_16(this, 414);
        this.h = new ALambdaS847S0100000_16(this, 415);
        this.i = new C680450Qfo(this, C681070Qgo.class);
    }
}
