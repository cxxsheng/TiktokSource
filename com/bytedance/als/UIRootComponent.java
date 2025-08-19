package com.bytedance.als;

import X.AbstractC2274651Dts;
import X.C0GY5;
import X.C2269451DlU;
import X.C2273651DsG;
import X.C2273761DsR;
import X.C2274291DtI;
import X.C2274301DtJ;
import X.C2274671Dtu;
import X.C680170QfM;
import X.C689760Qup;
import X.C703120RbH;
import X.C716760RxH;
import X.C717470RyQ;
import X.InterfaceC680210QfQ;
import X.InterfaceC682590QjG;
import X.InterfaceC703110RbG;
import X.InterfaceC709770Rm0;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.als.UIRootComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public abstract class UIRootComponent<T extends InterfaceC682590QjG> extends LogicComponent<T> implements InterfaceC682590QjG, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty activity$delegate;
    public Bundle arguments;
    public boolean clickedOpen;
    public final Lazy containerGroupScene$delegate;
    public InterfaceC703110RbG delegate;
    public final ObjectContainer diContainer;
    public final AbstractC2274651Dts groupSceneContainer;
    public boolean hasOpen;
    public C689760Qup scene;

    public static /* synthetic */ void getScene$annotations() {
    }

    public abstract void buildUIComponents();

    public abstract int layoutId();

    public abstract int viewId();

    public final Bundle getArguments() {
        return this.arguments;
    }

    public final InterfaceC703110RbG getDelegate() {
        return this.delegate;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.diContainer;
    }

    public final boolean getHasOpen() {
        return this.hasOpen;
    }

    public final boolean isUIRootContainerGroupSceneInitialized() {
        if (this.scene != null) {
            return true;
        }
        return false;
    }

    public final AppCompatActivity getActivity() {
        return (AppCompatActivity) this.activity$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final AbstractC2274651Dts getContainerGroupScene() {
        return (AbstractC2274651Dts) this.containerGroupScene$delegate.getValue();
    }

    public final C689760Qup getScene() {
        C689760Qup c689760Qup = this.scene;
        if (c689760Qup != null) {
            return c689760Qup;
        }
        Intrinsics.throwUninitializedPropertyAccessException(Scene.SCENE_SERVICE);
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(UIRootComponent.class, "activity", "getActivity()Landroidx/appcompat/app/AppCompatActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public void close() {
        AbstractC2274651Dts abstractC2274651Dts = this.groupSceneContainer;
        if (abstractC2274651Dts != null) {
            abstractC2274651Dts.remove(getScene());
            return;
        }
        InterfaceC703110RbG interfaceC703110RbG = this.delegate;
        if (interfaceC703110RbG != null) {
            interfaceC703110RbG.LIZ();
        }
        this.delegate = null;
    }

    public final List<LogicComponent<?>> componentList() {
        if (this.scene == null) {
            return new ArrayList();
        }
        return new ArrayList(AlsDSLKt.LIZLLL(getScene()).LIZLLL());
    }

    @Override // X.InterfaceC682590QjG
    public boolean onBackPressed() {
        NavigationScene navigationSceneLIZ;
        InterfaceC703110RbG interfaceC703110RbG = this.delegate;
        if (interfaceC703110RbG != null) {
            Intrinsics.checkNotNull(interfaceC703110RbG);
            return interfaceC703110RbG.onBackPressed();
        }
        AbstractC2274651Dts abstractC2274651Dts = this.groupSceneContainer;
        if (abstractC2274651Dts != null && (navigationSceneLIZ = C0GY5.LIZ(abstractC2274651Dts)) != null) {
            return navigationSceneLIZ.onBackPressed();
        }
        return false;
    }

    public void open() {
        if (this.clickedOpen) {
            return;
        }
        this.clickedOpen = true;
        if (this.groupSceneContainer != null) {
            this.hasOpen = true;
            C689760Qup c689760Qup = new C689760Qup();
            Bundle arguments = c689760Qup.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
                arguments.putInt("layoutId", layoutId());
            }
            c689760Qup.setArguments(arguments);
            setScene(c689760Qup);
            final NavigationScene navigationScene = new NavigationScene();
            C2274671Dtu c2274671Dtu = new C2274671Dtu((Class<? extends Scene>) C689760Qup.class, (Bundle) null);
            c2274671Dtu.LIZJ = false;
            c2274671Dtu.LIZLLL = false;
            navigationScene.setArguments(c2274671Dtu.LIZ());
            navigationScene.b = new InterfaceC709770Rm0() { // from class: X.0RbE
                @Override // X.InterfaceC709770Rm0
                public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle) {
                    return UIRootComponent.open$lambda$2(this.LIZ, classLoader, str, bundle);
                }
            };
            navigationScene.registerChildSceneLifecycleCallbacks(new C703120RbH() { // from class: X.0RbD
                @Override // X.C703120RbH, X.InterfaceC2274701Dtx
                public final void LJIJJ(Scene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    if (scene instanceof C689760Qup) {
                        navigationScene.unregisterChildSceneLifecycleCallbacks(this);
                        this.buildUIComponents();
                    }
                }
            }, false);
            this.groupSceneContainer.add(viewId(), navigationScene, "UIRootContainerGroupScene");
            return;
        }
        C2273761DsR c2273761DsRLIZ = C2273651DsG.LIZ(getActivity(), C689760Qup.class);
        c2273761DsRLIZ.LJI = new InterfaceC709770Rm0() { // from class: X.0RbF
            @Override // X.InterfaceC709770Rm0
            public final Scene LIZ(ClassLoader classLoader, String str, Bundle bundle) {
                return UIRootComponent.open$lambda$5(this.LIZ, classLoader, str, bundle);
            }
        };
        c2273761DsRLIZ.LIZJ = false;
        c2273761DsRLIZ.LIZLLL = false;
        c2273761DsRLIZ.LJ = viewId();
        c2273761DsRLIZ.LJIIIIZZ = false;
        c2273761DsRLIZ.LJFF = false;
        InterfaceC703110RbG interfaceC703110RbGLIZ = c2273761DsRLIZ.LIZ();
        this.delegate = interfaceC703110RbGLIZ;
        NavigationScene navigationSceneLJJIJ = interfaceC703110RbGLIZ.LJJIJ();
        if (navigationSceneLJJIJ == null) {
            return;
        }
        navigationSceneLJJIJ.registerChildSceneLifecycleCallbacks(new C703120RbH(this) { // from class: X.0RbC
            public final /* synthetic */ UIRootComponent<T> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.C703120RbH, X.InterfaceC2274701Dtx
            public final void LJIJJ(Scene scene) {
                NavigationScene navigationSceneLJJIJ2;
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (scene instanceof C689760Qup) {
                    InterfaceC703110RbG delegate = this.LIZ.getDelegate();
                    if (delegate != null && (navigationSceneLJJIJ2 = delegate.LJJIJ()) != null) {
                        navigationSceneLJJIJ2.unregisterChildSceneLifecycleCallbacks(this);
                    }
                    this.LIZ.buildUIComponents();
                }
            }
        }, false);
    }

    public final void setArguments(Bundle bundle) {
        this.arguments = bundle;
    }

    public final void setDelegate(InterfaceC703110RbG interfaceC703110RbG) {
        this.delegate = interfaceC703110RbG;
    }

    public final void setHasOpen(boolean z) {
        this.hasOpen = z;
    }

    public final void setScene(C689760Qup c689760Qup) {
        Intrinsics.checkNotNullParameter(c689760Qup, "<set-?>");
        this.scene = c689760Qup;
    }

    public UIRootComponent(ObjectContainer diContainer, AbstractC2274651Dts abstractC2274651Dts) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.diContainer = diContainer;
        this.groupSceneContainer = abstractC2274651Dts;
        this.activity$delegate = C680170QfM.LIZ(getDiContainer(), AppCompatActivity.class);
        this.containerGroupScene$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16((UIRootComponent) this, 1));
    }

    public final void config(UIRootComponent<?> uIRootComponent, Function1<? super C2274301DtJ, Unit> configInit) {
        Intrinsics.checkNotNullParameter(uIRootComponent, "<this>");
        Intrinsics.checkNotNullParameter(configInit, "configInit");
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(uIRootComponent.getScene(), AlsVMContainer.class);
        C2274301DtJ c2274301DtJ = new C2274301DtJ(0);
        configInit.invoke(c2274301DtJ);
        alsVMContainer.getClass();
        alsVMContainer.a = c2274301DtJ;
    }

    public final AlsComponentBuilder attach(UIRootComponent<?> uIRootComponent, String str, Function1<? super AlsComponentBuilder, Unit> init) {
        Intrinsics.checkNotNullParameter(uIRootComponent, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        AlsComponentBuilder alsComponentBuilder = new AlsComponentBuilder(AlsDSLKt.LJIIJ(str, uIRootComponent.getScene(), null));
        init.invoke(alsComponentBuilder);
        alsComponentBuilder.LIZ.LJII();
        return alsComponentBuilder;
    }

    public final ObjectContainer data(UIRootComponent<?> uIRootComponent, String str, Function1<? super C716760RxH, Unit> init) {
        Intrinsics.checkNotNullParameter(uIRootComponent, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        C717470RyQ c717470RyQLIZLLL = C2274291DtI.LIZLLL(str, uIRootComponent.getScene(), false, uIRootComponent.diContainer, 20);
        C716760RxH c716760RxH = c717470RyQLIZLLL.c;
        Intrinsics.checkExpressionValueIsNotNull(c716760RxH.LIZJ(AbstractC2274651Dts.class, uIRootComponent.getScene(), null), "this.registerInstance(T:…ass.java, null, instance)");
        init.invoke(c716760RxH);
        return c717470RyQLIZLLL.Yk1();
    }

    public static final Scene open$lambda$2(UIRootComponent this$0, ClassLoader classLoader, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(classLoader, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
        return this$0.getScene();
    }

    public static final Scene open$lambda$5(UIRootComponent this$0, ClassLoader classLoader, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(classLoader, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 1>");
        C689760Qup c689760Qup = new C689760Qup();
        Bundle arguments = c689760Qup.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            arguments.putInt("layoutId", this$0.layoutId());
        }
        c689760Qup.setArguments(arguments);
        this$0.setScene(c689760Qup);
        this$0.hasOpen = true;
        return this$0.getScene();
    }

    public static /* synthetic */ AlsComponentBuilder attach$default(UIRootComponent uIRootComponent, UIRootComponent uIRootComponent2, String str, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return uIRootComponent.attach(uIRootComponent2, str, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attach");
    }

    public static /* synthetic */ ObjectContainer data$default(UIRootComponent uIRootComponent, UIRootComponent uIRootComponent2, String str, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = null;
            }
            return uIRootComponent.data(uIRootComponent2, str, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: data");
    }
}
