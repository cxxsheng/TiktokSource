package X;

import X.AbstractC694000R3z;
import X.C0R40;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$refreshAdapterData$2;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.AICreationLoraPortraitManageParams;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.0GOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419170GOy extends UIStateComponent<InterfaceC419090GOq, C0GP5, C0GPJ> implements InterfaceC419090GOq, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final LifecycleCoroutineScope j;
    public final Lazy k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f1569m;
    public boolean n;
    public final Function0<C0GP5> o;
    public final Function0<C0GPJ> p;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GP5> getDefaultStates() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0GPJ> getSceneActions() {
        return this.p;
    }

    public final Activity getActivity() {
        return (Activity) this.f.getValue(this, q[3]);
    }

    public final C419150GOw s0() {
        return (C419150GOw) this.d.getValue(this, q[1]);
    }

    public final C419160GOx t0() {
        return (C419160GOx) this.e.getValue(this, q[2]);
    }

    public final InterfaceC419100GOr u0() {
        return (InterfaceC419100GOr) this.h.getValue(this, q[5]);
    }

    public final boolean x0() {
        return ((Boolean) this.f1569m.getValue()).booleanValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C419170GOy.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C419170GOy.class, "aiProfilePortraitConfig", "getAiProfilePortraitConfig()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/model/AIProfilePortraitConfig;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C419170GOy.class, "aiProfilePortraitMob", "getAiProfilePortraitMob()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/model/AIProfilePortraitMob;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C419170GOy.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C419170GOy.class, "activityDelegate", "getActivityDelegate()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C419170GOy.class, "aiProfilePortraitRootApi", "getAiProfilePortraitRootApi()Lcom/ss/android/ugc/aweme/servicimpl/aicreation/profile/component/AIProfilePortraitRootApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C419170GOy.class, "activityBusinessParams", "getActivityBusinessParams()Lcom/ss/android/ugc/gamora/recorder/aicreation/portrait/AICreationLoraPortraitManageParams;", 0);
        Reflection.property1(propertyReference1Impl7);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    @Override // X.InterfaceC419090GOq
    public final void vv0() {
        NavigationScene navigationSceneLIZ = C0GY5.LIZ(this.b);
        if (navigationSceneLIZ != null) {
            AIProfilePortraitArchivesScene aIProfilePortraitArchivesScene = new AIProfilePortraitArchivesScene();
            attachStateAndAction(aIProfilePortraitArchivesScene);
            C2268861DkX c2268861DkX = new C2268861DkX();
            c2268861DkX.LIZJ = new C2275051DuW();
            navigationSceneLIZ.LLLILZLLLI(aIProfilePortraitArchivesScene, c2268861DkX.LIZ());
        }
        BuildersKt__Builders_commonKt.launch$default(this.j, null, null, new AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1(this, "lora_ai_page", null), 3, null).invokeOnCompletion(new ALambdaS135S1100000_9(this, "lora_ai_page", 18));
        u0().JA(true, x0());
        this.l = System.currentTimeMillis();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC688480Qsl) this.g.getValue(this, q[4])).sy0().LIZIZ(new InterfaceC429690GmK() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitArchivesUIComponent$initObserver$1
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429690GmK
            public final void onConfigurationChanged(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                this.a.setState(new ALambdaS893S0100000_9(newConfig, 405));
            }
        });
        u0().T3().observe(this, new C421760GYx(new ALambdaS893S0100000_9(this, 407)));
        u0().NQ0().observe(this, new C421760GYx(new ALambdaS893S0100000_9(this, 409)));
        u0().getRecordList().observe(this, new C421760GYx(new ALambdaS893S0100000_9(this, 411)));
        u0().a6().observe(this, new C421760GYx(new ALambdaS893S0100000_9(this, 413)));
        u0().JA(false, x0());
    }

    @Override // X.InterfaceC419090GOq
    public final void LJJLIIIIJ(boolean z) throws Resources.NotFoundException {
        if (!this.b.isAdded((Scene) this.k.getValue())) {
            this.b.add(this.c, (Scene) this.k.getValue(), "Homepage");
            String str = t0().LIZ;
            BuildersKt__Builders_commonKt.launch$default(this.j, null, null, new AIProfilePortraitArchivesUIComponent$mobEnterLoraAiRecordPage$1(this, str, null), 3, null).invokeOnCompletion(new ALambdaS135S1100000_9(this, str, 18));
            return;
        }
        this.b.show((Scene) this.k.getValue());
    }

    public static Object z0(C419170GOy c419170GOy, String str, Continuation continuation) {
        c419170GOy.getClass();
        Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AIProfilePortraitArchivesUIComponent$refreshAdapterData$2(c419170GOy, str, false, null), continuation);
        if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return Unit.INSTANCE;
        }
        return objWithContext;
    }

    public C419170GOy(int i, ObjectContainer diContainer, C0GU4 parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = i;
        C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZ(diContainer, C419150GOw.class);
        this.e = C680170QfM.LIZ(diContainer, C419160GOx.class);
        this.f = C680170QfM.LIZ(diContainer, Activity.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC688480Qsl.class);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC419100GOr.class);
        this.i = C680170QfM.LIZIZ(diContainer, AICreationLoraPortraitManageParams.class);
        this.j = LifecycleKt.getCoroutineScope(getLifecycle());
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.l = System.currentTimeMillis();
        this.f1569m = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 146));
        this.o = new ALambdaS840S0100000_9(this, 145);
        this.p = new ALambdaS840S0100000_9(this, 152);
    }
}
