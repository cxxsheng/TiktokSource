package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.done.AIGCCameraDoneScene;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680860QgT extends UIStateComponent<InterfaceC683170QkC, C680850QgS, C1237704m4> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final Function0<C680850QgS> h;
    public final Function0<C1237704m4> i;
    public final C680460Qfp j;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C680850QgS> getDefaultStates() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1237704m4> getSceneActions() {
        return this.i;
    }

    public final InterfaceC680880QgV s0() {
        return (InterfaceC680880QgV) this.d.getValue(this, k[0]);
    }

    public final InterfaceC690730QwO t0() {
        return (InterfaceC690730QwO) this.g.getValue(this, k[3]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.b, (Scene) this.j.getValue(this, k[4]), "aigc_done_ui");
        s0().HB0().observe(this, new AObjectS286S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        s0().ud1().observe(this, new AObjectS286S0100000_16(this, 148));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C680860QgT.class, "aigcShootModeApi", "getAigcShootModeApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/AIGCShootModeApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C680860QgT.class, "businessParams", "getBusinessParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraBusinessParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C680860QgT.class, "mobParams", "getMobParams()Lcom/ss/android/ugc/aweme/aicreation/lora/model/AICreationLoraMobParams;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C680860QgT.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C680860QgT.class, Scene.SCENE_SERVICE, "getScene()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/done/AIGCCameraDoneScene;", 0);
        Reflection.property1(propertyReference1Impl5);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C680860QgT(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC680880QgV.class);
        this.e = C680170QfM.LIZIZ(diContainer, AICreationLoraBusinessParams.class);
        this.f = C680170QfM.LIZIZ(diContainer, AICreationLoraMobParams.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.h = AFLambdaS314S0000000_16.get$arr$(440);
        this.i = new ALambdaS847S0100000_16(this, 417);
        this.j = new C680460Qfp(this, AIGCCameraDoneScene.class);
    }
}
