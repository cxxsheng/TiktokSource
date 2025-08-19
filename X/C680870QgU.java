package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.topbar.AIGCTopBarScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680870QgU extends UIStateComponent<InterfaceC683200QkF, C680840QgR, C1247004nZ> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final Function0<C680840QgR> i;
    public final Function0<C1247004nZ> j;
    public final C680480Qfr k;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C680840QgR> getDefaultStates() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1247004nZ> getSceneActions() {
        return this.j;
    }

    public final InterfaceC680880QgV s0() {
        return (InterfaceC680880QgV) this.d.getValue(this, l[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C680870QgU.class, "aigcShootModeApi", "getAigcShootModeApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/AIGCShootModeApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C680870QgU.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C680870QgU.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C680870QgU.class, "businessParams", "getBusinessParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraBusinessParams;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C680870QgU.class, "mobParams", "getMobParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraMobParams;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C680870QgU.class, Scene.SCENE_SERVICE, "getScene()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/topbar/AIGCTopBarScene;", 0);
        Reflection.property1(propertyReference1Impl6);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        AbstractC2274651Dts abstractC2274651Dts = this.a;
        int i = this.b;
        C680480Qfr c680480Qfr = this.k;
        KProperty<?>[] kPropertyArr = l;
        abstractC2274651Dts.add(i, (Scene) c680480Qfr.getValue(this, kPropertyArr[5]), "aigc_topBar_ui");
        s0().s6().observe(this, new AObjectS286S0100000_16(this, 156));
        s0().ud1().observe(this, new AObjectS286S0100000_16(this, 157));
        ((InterfaceC684500QmL) this.e.getValue(this, kPropertyArr[1])).yH().observe(this, new AObjectS286S0100000_16(this, 158));
    }

    public C680870QgU(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC680880QgV.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.g = C680170QfM.LIZIZ(diContainer, AICreationLoraBusinessParams.class);
        this.h = C680170QfM.LIZIZ(diContainer, AICreationLoraMobParams.class);
        this.i = new ALambdaS847S0100000_16(this, 423);
        this.j = new ALambdaS847S0100000_16(this, 425);
        this.k = new C680480Qfr(this, AIGCTopBarScene.class);
    }
}
