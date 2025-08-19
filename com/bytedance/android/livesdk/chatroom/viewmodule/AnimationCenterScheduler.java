package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C078V;
import X.C07GT;
import X.C1673506aA;
import X.C1888807Lf;
import X.C1935007bF;
import X.C1938407bn;
import X.C1GPE;
import X.C274780Aj3;
import X.InterfaceC18534077p;
import X.InterfaceC1940407c7;
import X.InterfaceC1940507c8;
import Y.AComparatorS790S0100000_3;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.config.LIVE_ANIMATION_CENTER_CONTROLLER;
import com.bytedance.android.livesdk.config.LIVE_USE_NEW_TOOLBAR_ANIMATION;
import com.bytedance.android.livesdk.config.LiveAnimationRuleConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS416S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AnimationCenterScheduler extends ViewModel implements IAnimationScheduler {
    public final PriorityQueue<InterfaceC1940407c7> a;
    public boolean b;
    public final ArrayList<InterfaceC1940507c8> c;
    public final C1GPE d;
    public boolean e;
    public final CompositeDisposable f;
    public boolean g;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        AFLambdaS299S0000000_3.get$arr$(192);
        this.c.clear();
        this.a.clear();
        this.f.dispose();
        C1GPE c1gpe = this.d;
        if (c1gpe != null) {
            c1gpe.LJ.clear();
            c1gpe.LIZLLL = false;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler
    public final void Jk0() {
        IAnimationScheduler.LLJILJIL.getClass();
        Integer value = LIVE_USE_NEW_TOOLBAR_ANIMATION.INSTANCE.getValue();
        boolean z = false;
        if (value != null && value.intValue() == 1) {
            z = true;
        }
        this.e = z;
        RxUtilKt.LIZIZ(Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 545), 350)), this.f);
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.AnimationCenterScheduler$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, AnimationCenterScheduler.class, "onSchedule", "onSchedule(J)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j) {
            AnimationCenterScheduler animationCenterScheduler = (AnimationCenterScheduler) this.receiver;
            if (!animationCenterScheduler.g) {
                PriorityQueue<InterfaceC1940407c7> priorityQueue = animationCenterScheduler.a;
                if (!priorityQueue.isEmpty()) {
                    priorityQueue.clear();
                    return;
                }
                return;
            }
            if (animationCenterScheduler.a.size() == 0) {
                AFLambdaS299S0000000_3.get$arr$(193);
                C1GPE c1gpe = animationCenterScheduler.d;
                if (c1gpe != null) {
                    c1gpe.LJ.clear();
                    c1gpe.LIZLLL = false;
                }
            }
            if (animationCenterScheduler.e) {
                InterfaceC1940407c7 interfaceC1940407c7Peek = animationCenterScheduler.a.peek();
                if (interfaceC1940407c7Peek == null || !interfaceC1940407c7Peek.LIZ(j)) {
                    return;
                }
                AFLambdaS299S0000000_3.get$arr$(194);
                AnimationCenterScheduler.Yk1(interfaceC1940407c7Peek);
                return;
            }
            Iterator<InterfaceC1940407c7> it = animationCenterScheduler.a.iterator();
            while (it.hasNext()) {
                InterfaceC1940407c7 next = it.next();
                if (next.LIZ(j)) {
                    new ALambdaS834S0100000_3(next, 258);
                    Intrinsics.checkNotNull(next);
                    AnimationCenterScheduler.Yk1(next);
                    if (!next.LIZJ()) {
                        return;
                    }
                    animationCenterScheduler.F11(next);
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler
    public final void pg1(boolean z) {
        this.g = z;
        if (!z) {
            this.a.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler
    public final void F11(InterfaceC1940407c7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        new ALambdaS834S0100000_3(listener, 260);
        if (this.a.remove(listener)) {
            Iterator<InterfaceC1940507c8> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler
    public final void Fk0(C1935007bF info) {
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC1940407c7 interfaceC1940407c7Peek = this.a.peek();
        if (interfaceC1940407c7Peek != null && Intrinsics.areEqual(interfaceC1940407c7Peek.getInfo(), info)) {
            AFLambdaS299S0000000_3.get$arr$(197);
            if (interfaceC1940407c7Peek.LIZ(-1L)) {
                Yk1(interfaceC1940407c7Peek);
            }
        }
    }

    public AnimationCenterScheduler(DataCenter dataCenter) {
        long j;
        LiveAnimationRuleConfig value;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = new PriorityQueue<>(10, new AComparatorS790S0100000_3(AFLambdaS416S0000000_3.get$arr$(12), 1));
        this.c = new ArrayList<>();
        this.f = new CompositeDisposable();
        this.g = true;
        IAnimationScheduler.LLJILJIL.getClass();
        try {
            value = LIVE_ANIMATION_CENTER_CONTROLLER.INSTANCE.getValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie1.ian", "ganiceint6", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "live animation center setting interval error.");
        }
        if (value != null) {
            j = value.interval;
            if (j <= 0) {
                j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
        } else {
            j = 5000;
        }
        this.d = new C1GPE(new AnonymousClass1(this), j);
    }

    public static void Yk1(InterfaceC1940407c7 interfaceC1940407c7) {
        int iLJIIIIZZ;
        C078V c078vLJFF = C1673506aA.LJFF();
        if ((c078vLJFF instanceof C078V) && c078vLJFF != null) {
            ExtendedToolbarButton extendedToolbarButtonExtended = interfaceC1940407c7.LIZIZ().extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
            InterfaceC18534077p interfaceC18534077p = c078vLJFF.LJIIIZ;
            if (interfaceC18534077p != null) {
                iLJIIIIZZ = interfaceC18534077p.LJIIIIZZ(extendedToolbarButtonExtended);
            } else {
                iLJIIIIZZ = -1;
            }
            C07GT.LIZLLL().getClass();
            String strLIZ = C07GT.LIZ(iLJIIIIZZ);
            C07GT.LIZLLL().getClass();
            Object obj = C07GT.LIZ.get(extendedToolbarButtonExtended);
            Object obj2 = "";
            if (!(obj instanceof String)) {
                obj = "";
            } else {
                if (obj != null) {
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_toolbar_icon_motion", MapsKt__MapsKt.mapOf(TuplesKt.to("icon_type", obj2), TuplesKt.to("icon_order", strLIZ)), C274780Aj3.class, IRoom.class);
            }
            obj2 = obj;
            MiddlewareLiveLogger.inst().sendLog("livesdk_toolbar_icon_motion", MapsKt__MapsKt.mapOf(TuplesKt.to("icon_type", obj2), TuplesKt.to("icon_order", strLIZ)), C274780Aj3.class, IRoom.class);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodel.IAnimationScheduler
    public final void Yj(InterfaceC1940407c7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!Intrinsics.areEqual(listener.getInfo(), C1938407bn.LIZIZ)) {
            IAnimationScheduler.LLJILJIL.getClass();
            if (!IAnimationScheduler.Companion.LIZIZ()) {
                return;
            }
        }
        new ALambdaS834S0100000_3(listener, 259);
        if (C1888807Lf.LIZIZ()) {
            Iterator<InterfaceC1940407c7> it = this.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC1940407c7 next = it.next();
                InterfaceC1940407c7 interfaceC1940407c7 = next;
                Intrinsics.checkNotNull(interfaceC1940407c7);
                if (listener.LIZIZ() == interfaceC1940407c7.LIZIZ()) {
                    if (next != null) {
                        this.a.remove(next);
                    }
                }
            }
        } else {
            Iterator<InterfaceC1940407c7> it2 = this.a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                InterfaceC1940407c7 next2 = it2.next();
                if (Intrinsics.areEqual(next2.getInfo(), listener.getInfo())) {
                    if (next2 != null) {
                        this.a.remove(next2);
                    }
                }
            }
        }
        this.a.add(listener);
        if (this.b) {
            AFLambdaS299S0000000_3.get$arr$(196);
            C1GPE c1gpe = this.d;
            if (c1gpe != null) {
                c1gpe.LIZ();
            }
        }
        Iterator<InterfaceC1940507c8> it3 = this.c.iterator();
        while (it3.hasNext()) {
            it3.next().LIZ();
        }
    }
}
