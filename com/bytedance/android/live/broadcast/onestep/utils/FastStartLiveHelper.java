package com.bytedance.android.live.broadcast.onestep.utils;

import X.AbstractC1421000myN;
import X.C05B5;
import X.C0WW3;
import X.C1141404Rt;
import X.C1388505Ou;
import X.C1419230mvW;
import X.C1441520nVT;
import X.C1445710ncE;
import X.C1446450ndQ;
import X.C1446520ndX;
import X.C21244117y8;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1446490ndU;
import X.InterfaceC1446590nde;
import X.InterfaceC1447700nfR;
import X.InterfaceC1702406ep;
import X.InterfaceC1774330wAG;
import X.InterfaceC2273451Drw;
import Y.AConsumerS117S0100000_30;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FastStartLiveHelper implements InterfaceC1446590nde, ByteXGenericLifecycleObserver {
    public static final String[] p = {"android.permission.RECORD_AUDIO", "android.permission.CAMERA"};
    public static final String[] q = {"android.permission.RECORD_AUDIO"};
    public final FragmentActivity a;
    public final PublishSubject b;
    public final CompositeDisposable c;
    public FastStartLiveConfig d;
    public InterfaceC1446490ndU e;
    public AbstractC1421000myN f;
    public boolean g;
    public boolean h;
    public StartLiveViewModel i;
    public PreviewWidgetContext j;
    public final C1446520ndX k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final TokenCert f5604m;
    public Disposable n;
    public WidgetManager o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final PreInitFragmentContext LIZJ() {
        return (PreInitFragmentContext) this.l.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.h) {
            LJI();
            this.h = false;
        }
    }

    public final void LIZ() {
        FastStartLiveConfig fastStartLiveConfig = this.d;
        if (fastStartLiveConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
            fastStartLiveConfig = null;
        }
        if (fastStartLiveConfig.isTransparentPageForSchema() && !this.a.isFinishing()) {
            this.a.finish();
        }
    }

    @Override // X.InterfaceC1446590nde
    public final int getLinkMicScene() {
        Integer scene;
        PreviewSourceParam value = this.i.Vl1().getValue();
        if (value != null && (scene = value.getScene()) != null) {
            return scene.intValue();
        }
        return 0;
    }

    public final String LIZIZ() throws Resources.NotFoundException {
        FastStartLiveConfig fastStartLiveConfig = this.d;
        if (fastStartLiveConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
            fastStartLiveConfig = null;
        }
        if (fastStartLiveConfig.getLiveMode() == LiveMode.ACQUAINTANCE) {
            String string = this.a.getResources().getString(R.string.__res_0x7f1194c2);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = this.a.getResources().getString(R.string.__res_0x7f1194c1);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        if (C1441520nVT.LJIIIIZZ(false, false)) {
            PreInitFragmentContext preInitFragmentContextLIZJ = LIZJ();
            if (preInitFragmentContextLIZJ != null && (compositeDisposable2 = preInitFragmentContextLIZJ.b) != null) {
                compositeDisposable2.clear();
            }
        } else {
            PreInitFragmentContext preInitFragmentContextLIZJ2 = LIZJ();
            if (preInitFragmentContextLIZJ2 != null && (compositeDisposable = preInitFragmentContextLIZJ2.b) != null) {
                compositeDisposable.dispose();
            }
        }
        if (!this.c.isDisposed()) {
            this.c.dispose();
        }
    }

    public final void LJI() {
        LJII(0, "login");
        LJ(this.e, "requestPermission");
        FastStartLiveConfig fastStartLiveConfig = this.d;
        if (fastStartLiveConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
            fastStartLiveConfig = null;
        }
        final String[] targetPermissions = fastStartLiveConfig.getTargetPermissions();
        if (targetPermissions == null) {
            if (fastStartLiveConfig.getLiveMode() != LiveMode.AUDIO && fastStartLiveConfig.getLiveMode() != LiveMode.ACQUAINTANCE) {
                targetPermissions = p;
            } else {
                targetPermissions = q;
            }
        }
        FragmentActivity fragmentActivity = this.a;
        SettingKey<Boolean> settingKey = C0WW3.LIZ;
        new C21244117y8(fragmentActivity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0ndP
            @Override // X.InterfaceC1774330wAG
            public final void LIZ(String... permissions) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                this.LIZLLL(-2, null, "onPermissionDenied");
                this.LIZ();
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
            @Override // X.InterfaceC1774330wAG
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(java.lang.String... r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "permissions"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String[] r0 = r1
                    int r1 = r0.length
                    int r0 = r8.length
                    if (r1 != r0) goto Lc2
                    com.bytedance.android.live.broadcast.onestep.utils.FastStartLiveHelper r0 = r2
                    X.0ndU r0 = r0.e
                    java.lang.String r4 = "onPermissionGrant"
                    com.bytedance.android.live.broadcast.onestep.utils.FastStartLiveHelper.LJ(r0, r4)
                    com.bytedance.android.live.broadcast.onestep.utils.FastStartLiveHelper r5 = r2
                    com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext r1 = r5.LIZJ()
                    com.bytedance.android.live.broadcast.preview.PreviewWidgetContext r0 = r5.j
                    r1.al1(r0)
                    com.bytedance.android.livesdkapi.config.FastStartLiveConfig r0 = r5.d
                    java.lang.String r1 = "fastStartLiveConfig"
                    r6 = 0
                    if (r0 != 0) goto L2a
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r0 = r6
                L2a:
                    boolean r0 = r0.isPreInitCreateInfo()
                    if (r0 != 0) goto L48
                    com.bytedance.android.livesdkapi.config.FastStartLiveConfig r0 = r5.d
                    if (r0 != 0) goto L38
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
                    r0 = r6
                L38:
                    boolean r0 = r0.isPreInitUserPermission()
                    if (r0 != 0) goto L48
                    r5.LJFF()
                L41:
                    com.bytedance.android.live.broadcast.onestep.utils.FastStartLiveHelper r1 = r2
                    r0 = 0
                    r1.LJII(r0, r4)
                    return
                L48:
                    com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext r0 = r5.LIZJ()
                    X.04Zt r0 = r0.dl1()
                    java.lang.Object r3 = r0.getValue()
                    com.bytedance.android.live.broadcast.model.PreInitState r3 = (com.bytedance.android.live.broadcast.model.PreInitState) r3
                    com.bytedance.android.live.broadcast.model.PreInitState r0 = com.bytedance.android.live.broadcast.model.PreInitState.DISABLE
                    java.lang.String r2 = "FastStartLiveHelper"
                    if (r3 == r0) goto L99
                    com.bytedance.android.live.broadcast.model.PreInitState r0 = com.bytedance.android.live.broadcast.model.PreInitState.COMPLETE
                    if (r3 == r0) goto L99
                    com.bytedance.android.live.broadcast.model.PreInitState r0 = com.bytedance.android.live.broadcast.model.PreInitState.ERROR
                    if (r3 == r0) goto L99
                    com.bytedance.android.live.broadcast.model.PreInitState r0 = com.bytedance.android.live.broadcast.model.PreInitState.LOADING
                    if (r3 != r0) goto L41
                    java.lang.String r0 = "preInitContextState:LOADING"
                    com.bytedance.android.live.core.log.ALogger.d(r2, r0)
                    io.reactivex.disposables.Disposable r0 = r5.n
                    if (r0 != 0) goto L41
                    com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext r0 = r5.LIZJ()
                    X.04Zt r0 = r0.dl1()
                    io.reactivex.Observable r3 = r0.onValueChanged()
                    kotlin.jvm.internal.ALambdaS914S0100000_30 r2 = new kotlin.jvm.internal.ALambdaS914S0100000_30
                    r0 = 165(0xa5, float:2.31E-43)
                    r2.<init>(r5, r0)
                    Y.AConsumerS117S0100000_30 r1 = new Y.AConsumerS117S0100000_30
                    r0 = 101(0x65, float:1.42E-43)
                    r1.<init>(r2, r0)
                    io.reactivex.disposables.Disposable r1 = r3.subscribe(r1)
                    r5.n = r1
                    if (r1 == 0) goto L41
                    io.reactivex.disposables.CompositeDisposable r0 = r5.c
                    r0.add(r1)
                    goto L41
                L99:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "ready to realOnViewCreated, preInitContextState:"
                    r1.append(r0)
                    java.lang.String r0 = r3.name()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.bytedance.android.live.core.log.ALogger.d(r2, r0)
                    r5.LJFF()
                    io.reactivex.disposables.Disposable r1 = r5.n
                    if (r1 == 0) goto L41
                    io.reactivex.disposables.CompositeDisposable r0 = r5.c
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    r0.remove(r1)
                    r5.n = r6
                    goto L41
                Lc2:
                    com.bytedance.android.live.broadcast.onestep.utils.FastStartLiveHelper r0 = r2
                    r0.LIZ()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1446440ndP.LIZJ(java.lang.String[]):void");
            }
        }, new InterfaceC2273451Drw() { // from class: X.0ndT
            @Override // X.InterfaceC2273451Drw
            public final void LIZ() {
                this.LIZ.LIZ();
                this.LIZ.LIZLLL(-3, null, "onPermissionDenied to setting");
            }
        }, this.f5604m, (String[]) Arrays.copyOf(targetPermissions, targetPermissions.length));
    }

    public final void LJFF() {
        PreviewSourceParam value;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        InterfaceC1446490ndU interfaceC1446490ndU = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realFastStartLive isEntering=");
        sb.append(this.g);
        LJ(interfaceC1446490ndU, StringBuilderCache.release(sb));
        boolean z = true;
        this.g = true;
        FastStartLiveConfig fastStartLiveConfig = this.d;
        C1445710ncE c1445710ncELIZJ = null;
        if (fastStartLiveConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
            fastStartLiveConfig = null;
        }
        if (fastStartLiveConfig.getSourcePrams() != null) {
            InterfaceC1162204Zt<String> interfaceC1162204ZtUl1 = this.i.Ul1();
            FastStartLiveConfig fastStartLiveConfig2 = this.d;
            if (fastStartLiveConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
                fastStartLiveConfig2 = null;
            }
            interfaceC1162204ZtUl1.setValue(String.valueOf(fastStartLiveConfig2.getSourcePrams()));
            InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epVl1 = this.i.Vl1();
            C1419230mvW c1419230mvW = PreviewSourceParam.Companion;
            String value2 = this.i.Ul1().getValue();
            c1419230mvW.getClass();
            interfaceC1702406epVl1.LIZLLL(C1419230mvW.LIZIZ(value2));
        }
        PreviewSourceParam value3 = this.i.Vl1().getValue();
        if (value3 != null) {
            InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1 = this.j.gl1();
            FastStartLiveConfig fastStartLiveConfig3 = this.d;
            if (fastStartLiveConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
                fastStartLiveConfig3 = null;
            }
            LiveMode liveMode = fastStartLiveConfig3.getLiveMode();
            if (liveMode == null) {
                liveMode = C1141404Rt.LIZIZ(value3.getLiveType());
            }
            interfaceC1162204ZtGl1.setValue(liveMode);
            if (this.j.gl1().getValue() == LiveMode.VIDEO) {
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1 = this.i.gm1();
                Integer scene = value3.getScene();
                if (scene != null) {
                    iIntValue3 = scene.intValue();
                } else {
                    iIntValue3 = 0;
                }
                interfaceC1162204ZtGm1.setValue(Integer.valueOf(iIntValue3));
            } else {
                InterfaceC1162204Zt<Integer> interfaceC1162204ZtTl1 = this.i.tl1();
                Integer scene2 = value3.getScene();
                if (scene2 != null) {
                    iIntValue = scene2.intValue();
                } else {
                    iIntValue = 0;
                }
                interfaceC1162204ZtTl1.setValue(Integer.valueOf(iIntValue));
            }
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl1 = this.i.Nl1();
            Integer propsActivityType = value3.getPropsActivityType();
            if (propsActivityType != null) {
                iIntValue2 = propsActivityType.intValue();
            } else {
                iIntValue2 = 0;
            }
            interfaceC1162204ZtNl1.setValue(Integer.valueOf(iIntValue2));
            this.i.Gl1().setValue(value3.getPlayMode());
        }
        PreInitFragmentContext preInitFragmentContextLIZJ = LIZJ();
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 169);
        preInitFragmentContextLIZJ.getClass();
        aLambdaS914S0100000_30.invoke(((InterfaceC1162304Zu) preInitFragmentContextLIZJ.k.LIZ(preInitFragmentContextLIZJ, PreInitFragmentContext.s[1])).getValue());
        FragmentActivity fragmentActivity = this.a;
        FastStartLiveConfig fastStartLiveConfig4 = this.d;
        if (fastStartLiveConfig4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
            fastStartLiveConfig4 = null;
        }
        if (this.o == null) {
            this.o = WidgetManager.of(fragmentActivity, fragmentActivity.findViewById(android.R.id.content));
        }
        LJ(this.e, "loadWidget");
        AbstractC1421000myN abstractC1421000myN = this.f;
        if (abstractC1421000myN != null) {
            WidgetManager widgetManager = this.o;
            if (widgetManager != null) {
                widgetManager.unload(abstractC1421000myN);
            }
            this.f = null;
            this.c.clear();
        }
        InterfaceC1447700nfR interfaceC1447700nfR = new C1446450ndQ().LIZJ;
        if (interfaceC1447700nfR != null) {
            c1445710ncELIZJ = interfaceC1447700nfR.LIZJ(this.o, fastStartLiveConfig4, this.j);
        }
        this.f = c1445710ncELIZJ;
        WidgetManager widgetManager2 = this.o;
        if (widgetManager2 != null) {
            widgetManager2.load(this.f);
        }
        this.c.add(this.j.bl1(new ALambdaS914S0100000_30(this, 166)));
        Disposable disposableSubscribe = this.i.Xl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 167), 101));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c.add(disposableSubscribe);
        Disposable disposableSubscribe2 = this.i.getRoom().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 168), 101));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.c.add(disposableSubscribe2);
        RoomCreateInfo value4 = this.j.kl1().getValue();
        if (value4 != null && value4.b1 && (value = this.i.Vl1().getValue()) != null && value.isSubscribeLive() && Intrinsics.areEqual(C05B5.LIZ.getValue(), Boolean.TRUE)) {
            if (C1388505Ou.LIZ.getValue().booleanValue()) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOm1 = this.i.om1();
                PreviewSourceParam value5 = this.i.Vl1().getValue();
                if (value5 == null || !value5.m290isNoneVipTrailOpen()) {
                    z = false;
                }
                interfaceC1162204ZtOm1.setValue(Boolean.valueOf(z));
            }
            this.i.Rl1().setValue(5);
        }
        AbstractC1421000myN abstractC1421000myN2 = this.f;
        if (abstractC1421000myN2 != null) {
            int i = AbstractC1421000myN.p;
            abstractC1421000myN2.zh("live_take_page");
        }
        LJII(0, "onStartLiveBtnClick");
        LJ(this.e, "onStartLiveBtnClick");
    }

    public FastStartLiveHelper(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = new CompositeDisposable();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        activity.getLifecycle().addObserver(this);
        Disposable disposableSubscribe = publishSubjectCreate.throttleFirst(1000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 164), 101));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        compositeDisposable.add(disposableSubscribe);
        this.i = new StartLiveViewModel();
        this.j = new PreviewWidgetContext();
        this.k = new C1446520ndX(this);
        this.l = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(140));
        this.f5604m = TokenCert.Companion.with("bpea-live_fast_start_live_permission");
    }

    public static void LJ(InterfaceC1446490ndU interfaceC1446490ndU, String str) {
        ALogger.e("FastStartLiveHelper", str);
        if (interfaceC1446490ndU != null) {
            interfaceC1446490ndU.LIZIZ(str);
        }
    }

    public final void LJII(int i, String str) {
        FastStartLiveConfig fastStartLiveConfig = this.d;
        if (fastStartLiveConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastStartLiveConfig");
            fastStartLiveConfig = null;
        }
        Map<String, String> mapLIZ = C1141404Rt.LIZ(fastStartLiveConfig.getSourcePrams());
        if (mapLIZ != null) {
            HashMap map = (HashMap) mapLIZ;
            map.put("step", str);
            map.put("errorCode", String.valueOf(i));
            C2359291HGy.LIZLLL().sendLog("livesdk_fast_start_live_progress", mapLIZ, new Object[0]);
        }
    }

    public final void LIZLLL(int i, String str, String str2) {
        InterfaceC1446490ndU interfaceC1446490ndU = this.e;
        if (interfaceC1446490ndU != null) {
            interfaceC1446490ndU.LIZ(i, str);
        }
        InterfaceC1446490ndU interfaceC1446490ndU2 = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterBroadcastFail ");
        sb.append(str2);
        LJ(interfaceC1446490ndU2, StringBuilderCache.release(sb));
        this.g = false;
    }
}
