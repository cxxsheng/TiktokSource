package X;

import Y.AObjectS286S0100000_16;
import Y.AObjectS287S0100000_17;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.livenoticesticker.controler.LiveNoticeStickerController;
import com.ss.android.ugc.aweme.livenoticesticker.main.EditLiveNoticeStickerComponent;
import com.ss.android.ugc.aweme.livenoticesticker.main.EditLiveNoticeStickerState;
import com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerLayout;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RG2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RG2 extends UIScene<EditLiveNoticeStickerState, Unit> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final C0RBV b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final C680150QfK g;
    public final Lazy h;
    public final C680160QfL i;
    public final C680150QfK j;
    public ViewGroup k;
    public C728850Sbg l;

    /* renamed from: m, reason: collision with root package name */
    public LiveNoticeStickerLayout f2066m;
    public final Lazy n;
    public final Lazy o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC689590QuY LLJJIJIIJIL() {
        return (InterfaceC689590QuY) this.d.getValue(this, p[1]);
    }

    public final InterfaceC685800QoR LLJJIJIL() {
        return (InterfaceC685800QoR) this.e.getValue(this, p[2]);
    }

    public final LiveNoticeStickerController LLJJJ() {
        return (LiveNoticeStickerController) this.o.getValue();
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        super.onDestroyView();
        LiveNoticeStickerLayout liveNoticeStickerLayout = LLJJJ().n;
        if (liveNoticeStickerLayout != null) {
            liveNoticeStickerLayout.LJFF();
        }
    }

    public final boolean LLJJL() {
        String strP1;
        InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL = LLJJIJIIJIL();
        if (interfaceC689590QuYLLJJIJIIJIL != null) {
            strP1 = interfaceC689590QuYLLJJIJIIJIL.P1();
        } else {
            strP1 = null;
        }
        InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL2 = LLJJIJIIJIL();
        if (interfaceC689590QuYLLJJIJIIJIL2 == null || !interfaceC689590QuYLLJJIJIIJIL2.mH()) {
            FamiliarRecordPageUtil.LIZJ.getClass();
            if (!Intrinsics.areEqual(strP1, FamiliarRecordPageUtil.LJ)) {
                InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.f.getValue(this, p[3]);
                if (interfaceC687510QrC != null && interfaceC687510QrC.Kd1()) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0RG2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0RG2.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0RG2.class, "newBottomRootApi", "getNewBottomRootApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/NewBottomTabRootApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0RG2.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0RG2.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C0RG2.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C0RG2.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void LLJJJIL() {
        if (LLJJL()) {
            InterfaceC688340QsX interfaceC688340QsX = (InterfaceC688340QsX) this.h.getValue();
            if (interfaceC688340QsX != null) {
                interfaceC688340QsX.l90(false);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL = LLJJIJIIJIL();
            if (interfaceC689590QuYLLJJIJIIJIL != null) {
                interfaceC689590QuYLLJJIJIIJIL.LJJJLIIL(false);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL2 = LLJJIJIIJIL();
            if (interfaceC689590QuYLLJJIJIIJIL2 != null) {
                interfaceC689590QuYLLJJIJIIJIL2.n7(false);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL3 = LLJJIJIIJIL();
            if (interfaceC689590QuYLLJJIJIIJIL3 != null) {
                interfaceC689590QuYLLJJIJIIJIL3.k7(false);
            }
            InterfaceC685800QoR interfaceC685800QoRLLJJIJIL = LLJJIJIL();
            if (interfaceC685800QoRLLJJIJIL != null) {
                interfaceC685800QoRLLJJIJIL.LJJJLIIL(false);
            }
            InterfaceC685800QoR interfaceC685800QoRLLJJIJIL2 = LLJJIJIL();
            if (interfaceC685800QoRLLJJIJIL2 != null) {
                interfaceC685800QoRLLJJIJIL2.eo(false);
                return;
            }
            return;
        }
        View view = (View) this.n.getValue();
        if (view != null) {
            view.setAlpha(0.0f);
        }
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = p;
        ((C0R1H) c680150QfK.getValue(this, kPropertyArr[6])).gR(new C704130Rcu(false, false, false));
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.i.getValue(this, kPropertyArr[5]);
        if (interfaceC690730QwO == null) {
            return;
        }
        interfaceC690730QwO.Qb(false);
    }

    public final void LLJLIL() {
        C742870SyI c742870SyI = LLJJJ().f;
        if (c742870SyI != null) {
            c742870SyI.setAlpha(0.75f);
        }
        if (LLJJL()) {
            InterfaceC688340QsX interfaceC688340QsX = (InterfaceC688340QsX) this.h.getValue();
            if (interfaceC688340QsX != null) {
                interfaceC688340QsX.l90(true);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL = LLJJIJIIJIL();
            if (interfaceC689590QuYLLJJIJIIJIL != null) {
                interfaceC689590QuYLLJJIJIIJIL.LJJJLIIL(true);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL2 = LLJJIJIIJIL();
            if (interfaceC689590QuYLLJJIJIIJIL2 != null) {
                interfaceC689590QuYLLJJIJIIJIL2.n7(true);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJIJIIJIL3 = LLJJIJIIJIL();
            if (interfaceC689590QuYLLJJIJIIJIL3 != null) {
                interfaceC689590QuYLLJJIJIIJIL3.k7(true);
            }
            InterfaceC685800QoR interfaceC685800QoRLLJJIJIL = LLJJIJIL();
            if (interfaceC685800QoRLLJJIJIL != null) {
                interfaceC685800QoRLLJJIJIL.LJJJLIIL(true);
            }
            InterfaceC685800QoR interfaceC685800QoRLLJJIJIL2 = LLJJIJIL();
            if (interfaceC685800QoRLLJJIJIL2 != null) {
                interfaceC685800QoRLLJJIJIL2.eo(true);
                return;
            }
            return;
        }
        View view = (View) this.n.getValue();
        if (view != null) {
            view.setAlpha(1.0f);
        }
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = p;
        ((C0R1H) c680150QfK.getValue(this, kPropertyArr[6])).gR(new C704130Rcu(true, false, false));
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) this.i.getValue(this, kPropertyArr[5]);
        if (interfaceC690730QwO == null) {
            return;
        }
        interfaceC690730QwO.Qb(true);
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ViewGroup viewGroup = this.k;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup = null;
        }
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.l = new C728850Sbg(context);
        ViewGroup viewGroup2 = this.k;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
            viewGroup2 = null;
        }
        C728850Sbg c728850Sbg = this.l;
        if (c728850Sbg == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDeleteComponent");
            c728850Sbg = null;
        }
        viewGroup2.addView(c728850Sbg.getContentView());
        LiveNoticeStickerController liveNoticeStickerControllerLLJJJ = LLJJJ();
        C728850Sbg c728850Sbg2 = this.l;
        if (c728850Sbg2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDeleteComponent");
            c728850Sbg2 = null;
        }
        liveNoticeStickerControllerLLJJJ.b = c728850Sbg2;
        LiveNoticeStickerController liveNoticeStickerControllerLLJJJ2 = LLJJJ();
        C0RBV liveNoticeStickerViewModel = this.b;
        liveNoticeStickerControllerLLJJJ2.getClass();
        Intrinsics.checkNotNullParameter(liveNoticeStickerViewModel, "liveNoticeStickerViewModel");
        liveNoticeStickerControllerLLJJJ2.o = liveNoticeStickerViewModel;
        this.b.NE0().observe(this, new AObjectS287S0100000_17(this, 14));
        this.b.SU().observe(this, new AObjectS286S0100000_16(this, 93));
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 276));
        ((InterfaceC684500QmL) this.g.getValue(this, p[4])).rw().observe(this, new AObjectS287S0100000_17(this, 15));
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.livenoticesticker.main.EditLiveNoticeStickerScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((EditLiveNoticeStickerState) obj).getViewAlpha());
            }
        }, null, new ALambdaS900S0100000_16(this, 277), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.livenoticesticker.main.EditLiveNoticeStickerScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditLiveNoticeStickerState) obj).getEnableEdit();
            }
        }, null, new ALambdaS900S0100000_16(this, 278), 2, null);
        Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII2).IE0(C0R03.class, new ALambdaS900S0100000_16(this, 275));
    }

    public C0RG2(ObjectContainer diContainer, EditLiveNoticeStickerComponent liveNoticeApiComponent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(liveNoticeApiComponent, "liveNoticeApiComponent");
        this.a = diContainer;
        this.b = liveNoticeApiComponent;
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC685800QoR.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.h = GamoraAlsExtKt.LIZIZ(this, InterfaceC688340QsX.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC690730QwO.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 324));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(239));
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        LayoutInflater layoutInflater = getLayoutInflater();
        View view = (View) this.n.getValue();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2251, (ViewGroup) view, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.livenoticesticker.widget.stickerpanel.LiveNoticeStickerLayout");
        this.f2066m = (LiveNoticeStickerLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FrameLayout frameLayout = (FrameLayout) container;
        Activity activity = getActivity();
        LiveNoticeStickerLayout liveNoticeStickerLayout = null;
        if (activity != null) {
            LiveNoticeStickerLayout liveNoticeStickerLayout2 = this.f2066m;
            if (liveNoticeStickerLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countdownStickerLayout");
                liveNoticeStickerLayout2 = null;
            }
            liveNoticeStickerLayout2.setShortVideoContext((ShortVideoContext) this.c.getValue(this, p[0]));
            LiveNoticeStickerController liveNoticeStickerControllerLLJJJ = LLJJJ();
            liveNoticeStickerControllerLLJJJ.k = activity;
            liveNoticeStickerControllerLLJJJ.a = frameLayout;
            LiveNoticeStickerController liveNoticeStickerControllerLLJJJ2 = LLJJJ();
            LiveNoticeStickerLayout liveNoticeStickerLayout3 = this.f2066m;
            if (liveNoticeStickerLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countdownStickerLayout");
                liveNoticeStickerLayout3 = null;
            }
            liveNoticeStickerControllerLLJJJ2.LIZJ(activity, liveNoticeStickerLayout3);
            LLJJJ().getClass();
        }
        this.k = container;
        LiveNoticeStickerLayout liveNoticeStickerLayout4 = this.f2066m;
        if (liveNoticeStickerLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countdownStickerLayout");
        } else {
            liveNoticeStickerLayout = liveNoticeStickerLayout4;
        }
        container.addView(liveNoticeStickerLayout);
        LiveNoticeStickerController liveNoticeStickerControllerLLJJJ3 = LLJJJ();
        Context context = frameLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        liveNoticeStickerControllerLLJJJ3.getClass();
        liveNoticeStickerControllerLLJJJ3.k = context;
        liveNoticeStickerControllerLLJJJ3.a = frameLayout;
        Pair pair = new Pair(Integer.valueOf(C706770RhA.LJIIIZ(context)), Integer.valueOf(C706770RhA.LJI(context) - AVScreenAdaptPresenter.LIZ.LIZLLL()));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i = C743860Szt.C;
        InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
        if (interfaceC726820SWf != null) {
            iIntValue2 = interfaceC726820SWf.LIZ();
        }
        C743860Szt c743860SztLIZ = C743500SzJ.LIZ(context, iIntValue, iIntValue2, 0, 1, r6.LIZLLL(), Float.valueOf(201.0f));
        liveNoticeStickerControllerLLJJJ3.i = c743860SztLIZ;
        ViewGroup.LayoutParams layoutParams = c743860SztLIZ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        C743860Szt c743860Szt = liveNoticeStickerControllerLLJJJ3.i;
        if (c743860Szt != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c743860Szt, layoutParams);
        }
        frameLayout.addView(liveNoticeStickerControllerLLJJJ3.i);
        return new FrameLayout(frameLayout.getContext());
    }
}
