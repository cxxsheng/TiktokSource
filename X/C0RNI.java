package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.aweme.teen.smartscan.view.TeenSmartScanGuideView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.TTVideoEngine;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0RNI, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RNI extends Scene implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final ObjectContainer a;
    public boolean b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public volatile boolean g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680150QfK k;
    public TeenSmartScanGuideView l;

    /* renamed from: m, reason: collision with root package name */
    public final C0RNG f2076m;
    public final C0RNR n;
    public final C0RNK o;
    public final AObjectS286S0100000_16 p;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final Activity LLJJIJIIJIL() {
        return (Activity) this.h.getValue(this, q[0]);
    }

    public final InterfaceC688210QsK LLJJIJIL() {
        return (InterfaceC688210QsK) this.k.getValue(this, q[3]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C0GX3 c0gx3;
        super.onDestroyView();
        ComponentCallbacks2 componentCallbacks2LLJJIJIIJIL = LLJJIJIIJIL();
        if ((componentCallbacks2LLJJIJIIJIL instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LLJJIJIIJIL) != null) {
            c0gx3.LJJIJIIJIL(this.n);
        }
        ((InterfaceC682730QjU) this.j.getValue(this, q[2])).Bx0().LIZ(this.p);
        this.o.LIZ("click_shoot_subpage_tab");
    }

    @Override // com.bytedance.scene.Scene
    public final void onPause() {
        super.onPause();
        TeenSmartScanGuideView teenSmartScanGuideView = this.l;
        TeenSmartScanGuideView teenSmartScanGuideView2 = null;
        if (teenSmartScanGuideView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanGuideView");
            teenSmartScanGuideView = null;
        }
        TimonTransmit.android_animation_Animator_removeListener(teenSmartScanGuideView.f, teenSmartScanGuideView.g);
        teenSmartScanGuideView.f.end();
        TeenSmartScanGuideView teenSmartScanGuideView3 = this.l;
        if (teenSmartScanGuideView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanGuideView");
        } else {
            teenSmartScanGuideView2 = teenSmartScanGuideView3;
        }
        TimonTransmit.android_animation_Animator_removeListener(teenSmartScanGuideView2.h, teenSmartScanGuideView2.i);
        teenSmartScanGuideView2.h.end();
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        TeenSmartScanGuideView teenSmartScanGuideView = this.l;
        if (teenSmartScanGuideView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanGuideView");
            teenSmartScanGuideView = null;
        }
        ((TextView) teenSmartScanGuideView.D1(R.id._1k4_res_0x7f0ab37d)).setText(R.string.__res_0x7f1189f9);
        teenSmartScanGuideView.D1(R.id.mh8).setScaleX(1.0f);
        teenSmartScanGuideView.D1(R.id.mh8).setScaleY(1.0f);
        teenSmartScanGuideView.D1(R.id.mh8).setAlpha(1.0f);
        teenSmartScanGuideView.E1();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0RNI.class, "actContext", "getActContext()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0RNI.class, "planCUIApi", "getPlanCUIApi()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0RNI.class, "recordPermissionApi", "getRecordPermissionApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/RecordPermissionApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0RNI.class, "teenSmartScanApi", "getTeenSmartScanApi()Lcom/ss/android/ugc/aweme/teen/smartscan/TeenSmartScanApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public final void LLJJJ() {
        C14JC c14jc;
        TTVideoEngine tTVideoEngine;
        Context context;
        C680150QfK c680150QfK = this.j;
        KProperty<?>[] kPropertyArr = q;
        if (!((InterfaceC682780QjZ) c680150QfK.getValue(this, kPropertyArr[2])).Ey0()) {
            final C0RNK c0rnk = this.o;
            TeenSmartScanGuideView teenSmartScanGuideView = this.l;
            C14JC c14jc2 = null;
            if (teenSmartScanGuideView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scanGuideView");
                teenSmartScanGuideView = null;
            }
            if (!TextUtils.isEmpty(c0rnk.a) && new File(c0rnk.a).exists()) {
                Keva keva = C0RNS.LIZ;
                if (!keva.getBoolean("smart_scan_made_out", false)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("today_showed_");
                    sb.append(C682360Qit.LIZ());
                    if (!keva.getBoolean(StringBuilderCache.release(sb), false) && teenSmartScanGuideView != null) {
                        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(teenSmartScanGuideView.getContext()), R.layout.__res_0x7f0d2125, teenSmartScanGuideView, false);
                        c0rnk.b = viewGroup;
                        if (viewGroup != null) {
                            if (viewGroup.getContext() instanceof LifecycleOwner) {
                                Object context2 = viewGroup.getContext();
                                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                                ((LifecycleOwner) context2).getLifecycle().addObserver(c0rnk);
                            }
                            SurfaceView surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ke__res_0x7f0a46ea);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.mrj);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(c0rnk, 4194));
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4fc_res_0x7f0ac581), new ACListenerS40S0100000_2(c0rnk, 4195));
                            viewGroup.setFocusableInTouchMode(true);
                            viewGroup.requestFocus();
                            viewGroup.setOnKeyListener(new View.OnKeyListener() { // from class: X.04qw
                                @Override // android.view.View.OnKeyListener
                                public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                                    if (i == 4 && keyEvent.getAction() == 1) {
                                        c0rnk.LIZ("back");
                                        return true;
                                    }
                                    return false;
                                }
                            });
                            if (surfaceView != null) {
                                surfaceView.setZOrderMediaOverlay(true);
                            }
                            teenSmartScanGuideView.addView(c0rnk.b);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("today_showed_");
                            sb2.append(C682360Qit.LIZ());
                            keva.storeBoolean(StringBuilderCache.release(sb2), true);
                            if (surfaceView != null) {
                                ViewGroup viewGroup2 = c0rnk.b;
                                if (viewGroup2 != null && (context = viewGroup2.getContext()) != null) {
                                    SurfaceHolder holder = surfaceView.getHolder();
                                    Intrinsics.checkNotNullExpressionValue(holder, "getHolder(...)");
                                    c14jc2 = new C14JC(context, holder);
                                }
                                c0rnk.c = c14jc2;
                            }
                            C14JC c14jc3 = c0rnk.c;
                            if (c14jc3 != null) {
                                String str = c0rnk.a;
                                if (str == null) {
                                    str = "";
                                }
                                c14jc3.LIZLLL(str);
                            }
                            C14JC c14jc4 = c0rnk.c;
                            if (c14jc4 != null && (tTVideoEngine = c14jc4.LIZ) != null) {
                                tTVideoEngine.setIntOption(4, 2);
                            }
                            C14JC c14jc5 = c0rnk.c;
                            if (c14jc5 != null && !c14jc5.LIZJ() && (c14jc = c0rnk.c) != null) {
                                c14jc.LJI();
                            }
                            C0RNJ.LJFF = SystemClock.elapsedRealtime();
                            C0RNN c0rnnLIZLLL = TeenInnerServiceProxy.INSTANCE.LIZLLL();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "video_shoot_page");
                            eventMapBuilderNewBuilder.appendParam("guide_type", "recognize");
                            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                            c0rnnLIZLLL.onEvent("teen_guide_video_show", mapBuilder);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ((InterfaceC682730QjU) this.j.getValue(this, kPropertyArr[2])).Bx0().LIZIZ(this.p);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0RNG] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0RNR] */
    public C0RNI(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.c = C2276541Dwv.LIZIZ();
        this.d = C2276541Dwv.LIZJ();
        this.e = C2276541Dwv.LIZ();
        this.h = C680170QfM.LIZ(diContainer, Activity.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC682730QjU.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC688210QsK.class);
        this.f2076m = new Runnable() { // from class: X.0RNG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0RNI c0rni = this.a;
                if (!c0rni.b) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1189fd, c0rni.LLJJIJIIJIL());
                    this.a.b = true;
                }
            }
        };
        this.n = new C0GR3() { // from class: X.0RNR
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                if (i == 4) {
                    this.a.f = true;
                    return false;
                }
                return false;
            }
        };
        this.o = new C0RNK();
        this.p = new AObjectS286S0100000_16(this, 495);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        C0GX3 c0gx3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewRequireViewById = requireViewById(R.id.wup);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        TeenSmartScanGuideView teenSmartScanGuideView = (TeenSmartScanGuideView) viewRequireViewById;
        this.l = teenSmartScanGuideView;
        if (teenSmartScanGuideView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanGuideView");
            teenSmartScanGuideView = null;
        }
        teenSmartScanGuideView.setCloseAction(new ALambdaS847S0100000_16(this, 935));
        TeenSmartScanGuideView teenSmartScanGuideView2 = this.l;
        if (teenSmartScanGuideView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scanGuideView");
            teenSmartScanGuideView2 = null;
        }
        teenSmartScanGuideView2.setScanAction(new ALambdaS847S0100000_16(this, 936));
        ComponentCallbacks2 componentCallbacks2LLJJIJIIJIL = LLJJIJIIJIL();
        if ((componentCallbacks2LLJJIJIIJIL instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2LLJJIJIIJIL) != null) {
            c0gx3.LJJLIL(this.n);
        }
        this.f = false;
        LLJJJ();
        LLJJIJIL().Ya1().observe(this, new AObjectS286S0100000_16(this, 496));
        LLJJIJIL().mt0().observe(this, new AObjectS286S0100000_16(this, 497));
        LLJJIJIL().l61().observe(this, new AObjectS286S0100000_16(this, 498));
        LLJJIJIL().O60().observe(this, new AObjectS286S0100000_16(this, 499));
        C680150QfK c680150QfK = this.i;
        KProperty<?>[] kPropertyArr = q;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[1])).yH().observe(this, new AObjectS286S0100000_16(this, LivePhotoEditExperiments.DEFAULT));
        ((InterfaceC684500QmL) this.i.getValue(this, kPropertyArr[1])).rw().observe(this, new AObjectS286S0100000_16(this, 501));
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2eaa, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
