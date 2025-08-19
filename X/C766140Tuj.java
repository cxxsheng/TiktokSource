package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.NewCoverEditRootScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.FeatureTabScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766140Tuj extends LogicComponent<C0U0X> implements C0U0X, InterfaceC680210QfQ, InterfaceC763910Tr8 {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public EffectTextManager f;
    public EffectTextViewModel g;
    public final Lazy h;

    @Override // X.C0U0X
    public final void IS0() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC763910Tr8
    public final boolean onBackPressed() {
        return false;
    }

    @Override // X.C0U0X
    public final EffectTextManager Mx() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        EffectTextManager effectTextManager = this.f;
        if (effectTextManager != null) {
            effectTextManager.LIZJ().LJIIJJI(effectTextManager);
        }
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C766140Tuj.class, "previewNLEImageRender", "getPreviewNLEImageRender()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/nle/IPreviewNleImageRender;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C766140Tuj.class, "backPressProcessorManager", "getBackPressProcessorManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/BackPressProcessorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C766140Tuj.class, "mob", "getMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.C0U0X
    public final void gW() throws Resources.NotFoundException {
        if (!this.a.isAdded((Scene) this.h.getValue())) {
            this.a.add(R.id.b3p, (Scene) this.h.getValue(), "feature_scene");
        }
        ((FeatureTabScene) this.h.getValue()).LLJLLIL(0);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        Context context;
        Context context2;
        Context context3;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData;
        super.onCreate();
        View view = this.a.getView();
        Context context4 = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context instanceof FragmentActivity) {
            AbstractC2274651Dts abstractC2274651Dts = this.a;
            View view2 = abstractC2274651Dts.getView();
            if (view2 != null) {
                context2 = view2.getContext();
            } else {
                context2 = null;
            }
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.g = (EffectTextViewModel) C0R63.LIZLLL(abstractC2274651Dts, (FragmentActivity) context2, null).get(EffectTextViewModel.class);
            View view3 = this.a.getView();
            if (view3 != null) {
                context3 = view3.getContext();
            } else {
                context3 = null;
            }
            Intrinsics.checkNotNull(context3);
            ObjectContainer objectContainer = this.b;
            C680150QfK c680150QfK = this.c;
            KProperty<?>[] kPropertyArr = i;
            this.f = new EffectTextManager(context3, objectContainer, (InterfaceC769530U0m) c680150QfK.getValue(this, kPropertyArr[0]), this.g, (NewCoverMob) this.e.getValue(this, kPropertyArr[2]));
            EffectTextViewModel effectTextViewModel = this.g;
            if (effectTextViewModel != null && (mutableLiveData = effectTextViewModel.j) != null) {
                View view4 = this.a.getView();
                if (view4 != null) {
                    context4 = view4.getContext();
                }
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                mutableLiveData.observe((ComponentActivity) context4, new C1183104dG(new ALambdaS902S0100000_18(this, 106)));
            }
        }
        ((C763960TrD) this.d.getValue(this, i[1])).LIZ(this);
        gW();
    }

    public C766140Tuj(NewCoverEditRootScene parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC769530U0m.class);
        this.d = C680170QfM.LIZ(diContainer, C763960TrD.class);
        this.e = C680170QfM.LIZ(diContainer, NewCoverMob.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 46));
    }
}
