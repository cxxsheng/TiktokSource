package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.guide.AIGCCameraGuideScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680970Qge extends UIStateComponent<InterfaceC683190QkE, C680980Qgf, C681000Qgh> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;
    public final Lazy e;
    public final Function0<C680980Qgf> f;
    public final Function0<C681000Qgh> g;
    public final C680470Qfq h;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C680980Qgf> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C681000Qgh> getSceneActions() {
        return this.g;
    }

    public final InterfaceC680880QgV s0() {
        return (InterfaceC680880QgV) this.d.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C680970Qge.class, "aigcShootModeApi", "getAigcShootModeApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/AIGCShootModeApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C680970Qge.class, Scene.SCENE_SERVICE, "getScene()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/camera/component/guide/AIGCCameraGuideScene;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.a.add(this.b, (Scene) this.h.getValue(this, i[1]), "aigc_guide_ui");
        s0().HB0().observe(this, new AObjectS286S0100000_16(this, 150));
        s0().s6().observe(this, new AObjectS286S0100000_16(this, 151));
        s0().ud1().observe(this, new AObjectS286S0100000_16(this, 152));
    }

    public C680970Qge(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC680880QgV.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(441));
        this.f = new ALambdaS847S0100000_16(this, 421);
        this.g = AFLambdaS314S0000000_16.get$arr$(442);
        this.h = new C680470Qfq(this, AIGCCameraGuideScene.class);
    }
}
