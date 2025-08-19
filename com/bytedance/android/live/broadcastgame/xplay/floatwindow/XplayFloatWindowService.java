package com.bytedance.android.live.broadcastgame.xplay.floatwindow;

import X.C07VH;
import X.C0PBC;
import X.C1460770o0W;
import X.C1461840o2F;
import X.C1464610o6i;
import X.C1465740o8X;
import X.C1467250oAy;
import X.C1558305wg;
import X.InterfaceC1467050oAe;
import X.InterfaceC639360Ovj;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.BiPredicate;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayFloatWindowService implements C07VH {
    public final C1464610o6i a;
    public final InterfaceC1467050oAe b;
    public final InterfaceC639360Ovj c;
    public final C1461840o2F d;
    public final CompositeDisposable e;
    public C1467250oAy f;
    public C1460770o0W g;
    public final PropertyOwner<Boolean> h;

    @Override // X.C07VH
    public final void onStop() {
        this.e.dispose();
        this.h.onComplete();
    }

    @Override // X.C07VH
    public final void onStart() {
        XplayGuestType xplayGuestType;
        IInteractService iInteractService;
        if (this.d.Zk1().getValue() == XplayScene.RevenueLink) {
            return;
        }
        XplayScene value = this.d.Zk1().getValue();
        XplayScene xplayScene = XplayScene.TalkRoom;
        if (value != xplayScene || ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService.isEnableDanmuGameClearScreen())) {
            C1467250oAy c1467250oAy = null;
            if (this.d.Zk1().getValue() == xplayScene) {
                C1465740o8X c1465740o8X = this.a.LJIIIZ;
                if (c1465740o8X != null) {
                    xplayGuestType = c1465740o8X.LJIIIIZZ;
                } else {
                    xplayGuestType = null;
                }
                if (xplayGuestType == XplayGuestType.SILENCE) {
                    return;
                }
            }
            this.f = new C1467250oAy(this.a.LIZ);
            DataCenter dataCenter = this.a.LJIIIIZZ;
            Intrinsics.checkNotNull(dataCenter);
            this.g = new C1460770o0W(dataCenter, this.h, this.a);
            ViewGroup viewGroupLIZ = this.b.LIZ();
            Context context = this.a.LIZ;
            C1460770o0W c1460770o0W = this.g;
            if (c1460770o0W == null) {
                Intrinsics.throwUninitializedPropertyAccessException("floatWindowContext");
                c1460770o0W = null;
            }
            XplayFloatWindowLayer xplayFloatWindowLayer = new XplayFloatWindowLayer(context, c1460770o0W, this.d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(xplayFloatWindowLayer, new FrameLayout.LayoutParams(-1, -1));
            C1467250oAy c1467250oAy2 = this.f;
            if (c1467250oAy2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
            } else {
                c1467250oAy = c1467250oAy2;
            }
            if (!Intrinsics.areEqual(c1467250oAy.LJ, xplayFloatWindowLayer)) {
                c1467250oAy.LJ = xplayFloatWindowLayer;
                c1467250oAy.LIZ();
            }
            viewGroupLIZ.addView(xplayFloatWindowLayer);
            this.b.LJIIIZ().subscribe(this.h);
            RxUtilKt.LIZIZ(C0PBC.LIZJ(this.h).subscribe(new AConsumerS117S0100000_30((Function1) new AnonymousClass1(this), 318)), this.e);
            RxUtilKt.LIZIZ(this.c.LIZJ().subscribe(new AConsumerS117S0100000_30((Function1) new AnonymousClass2(this), 318)), this.e);
            DataCenter dataCenter2 = this.a.LJIIIIZZ;
            if (dataCenter2 != null) {
                Observable observableAsObservable = RxUtilKt.asObservable(dataCenter2, "cmd_data_interact_public_screen_height_change", true);
                final AFLambdaS443S0000000_30 aFLambdaS443S0000000_30 = AFLambdaS443S0000000_30.get$arr$(8);
                RxUtilKt.LIZIZ(observableAsObservable.distinctUntilChanged(new BiPredicate(aFLambdaS443S0000000_30) { // from class: X.0oB2
                    public final /* synthetic */ Function2 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS443S0000000_30, "function");
                        this.LIZ = aFLambdaS443S0000000_30;
                    }

                    @Override // io.reactivex.functions.BiPredicate
                    public final /* synthetic */ boolean test(Object obj, Object obj2) {
                        return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
                    }
                }).subscribe(new AConsumerS117S0100000_30((Function1) new AnonymousClass4(this), 318)), this.e);
                return;
            }
            XplayLog.LIZIZ("XplayFloatWindowService", "cannot obtain dataCenter, public screen adaption is disabled");
        }
    }

    /* renamed from: com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowService$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Unit, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, XplayFloatWindowService.class, "onLittleWindowSpecChanged", "onLittleWindowSpecChanged(Lkotlin/Unit;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
            invoke2(unit);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Unit p0) {
            int iHeight;
            Intrinsics.checkNotNullParameter(p0, "p0");
            XplayFloatWindowService xplayFloatWindowService = (XplayFloatWindowService) this.receiver;
            C1467250oAy c1467250oAy = xplayFloatWindowService.f;
            if (c1467250oAy == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                c1467250oAy = null;
            }
            LittleWindowPos littleWindowPosLJFF = xplayFloatWindowService.c.LJFF();
            Rect rectLIZIZ = xplayFloatWindowService.c.LIZIZ();
            if (rectLIZIZ != null) {
                iHeight = rectLIZIZ.height();
            } else {
                iHeight = 0;
            }
            Pair<? extends LittleWindowPos, Integer> value = TuplesKt.to(littleWindowPosLJFF, Integer.valueOf(iHeight));
            c1467250oAy.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            if (!Intrinsics.areEqual(c1467250oAy.LJI, value)) {
                c1467250oAy.LJI = value;
                c1467250oAy.LIZ();
            }
        }
    }

    /* renamed from: com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowService$onStart$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<C1558305wg, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, XplayFloatWindowService.class, "onPublicScreenHeightChanged", "onPublicScreenHeightChanged(Lcom/bytedance/android/livesdk/interactivity/api/enteranim/PublicScreenHeightUpdateData;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C1558305wg c1558305wg) {
            invoke2(c1558305wg);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C1558305wg p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            C1467250oAy c1467250oAy = ((XplayFloatWindowService) this.receiver).f;
            if (c1467250oAy == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                c1467250oAy = null;
            }
            int i = p0.LIZ;
            if (c1467250oAy.LJII != i) {
                c1467250oAy.LJII = i;
                c1467250oAy.LIZ();
            }
        }
    }

    /* renamed from: com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, XplayFloatWindowService.class, "onInteractivityChanged", "onInteractivityChanged(Z)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            XplayFloatWindowService xplayFloatWindowService = (XplayFloatWindowService) this.receiver;
            C1467250oAy c1467250oAy = xplayFloatWindowService.f;
            if (c1467250oAy == null) {
                Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                c1467250oAy = null;
            }
            if (c1467250oAy.LJFF != z) {
                c1467250oAy.LJFF = z;
                c1467250oAy.LIZ();
            }
            if (z != xplayFloatWindowService.b.LJIIJJI()) {
                xplayFloatWindowService.b.LJIIJ(z);
            }
        }
    }

    public XplayFloatWindowService(C1464610o6i env, InterfaceC1467050oAe xplayContainerService, InterfaceC639360Ovj xplayLittleWindowService, C1461840o2F internalContext) {
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(xplayContainerService, "xplayContainerService");
        Intrinsics.checkNotNullParameter(xplayLittleWindowService, "xplayLittleWindowService");
        Intrinsics.checkNotNullParameter(internalContext, "internalContext");
        this.a = env;
        this.b = xplayContainerService;
        this.c = xplayLittleWindowService;
        this.d = internalContext;
        this.e = new CompositeDisposable();
        this.h = new PropertyOwner<>(Boolean.valueOf(xplayContainerService.LJIIJJI()), AFLambdaS417S0000000_4.get$arr$(5));
    }
}
