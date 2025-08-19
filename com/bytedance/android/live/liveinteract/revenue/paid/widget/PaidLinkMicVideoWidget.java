package com.bytedance.android.live.liveinteract.revenue.paid.widget;

import X.C0C5M;
import X.C0CAV;
import X.C0CCE;
import X.C294930BaS;
import X.C307040Btz;
import X.C309360Bxj;
import X.C312800C7v;
import X.C313420CAf;
import X.InterfaceC1702406ep;
import X.InterfaceC307300BuP;
import X.InterfaceC309610By8;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PaidLinkMicVideoWidget extends BasePaidLinkMicWidget implements InterfaceC309610By8 {
    public final InterfaceC307300BuP g = C307040Btz.LIZ();

    @Override // X.InterfaceC309610By8
    public final void LJJLI(long j) {
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        InterfaceC307300BuP interfaceC307300BuP = this.g;
        if (interfaceC307300BuP != null) {
            interfaceC307300BuP.LIZIZ(this);
        }
    }

    public final C0CAV Lg() {
        C0CAV c0cavLJJIJIIJI;
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ == null || (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) == null) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                return interfaceC309910BycLIZ.LJJIJIIJI();
            }
            return null;
        }
        return c0cavLJJIJIIJI;
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        super.onCreate();
        InterfaceC307300BuP interfaceC307300BuP = this.g;
        if (interfaceC307300BuP != null) {
            interfaceC307300BuP.LIZ(this);
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJI(this).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new AnonymousClass1(this), 169))) != null) {
            this.c.add(disposableSubscribe);
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.revenue.paid.widget.PaidLinkMicVideoWidget$onCreate$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0C5M, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, PaidLinkMicVideoWidget.class, "uiLayoutChanged", "uiLayoutChanged(Lcom/bytedance/android/livesdk/chatroom/viewmodel/SwitchSceneWithPlayModeEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0C5M c0c5m) {
            invoke2(c0c5m);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0C5M p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            BasePaidLinkMicWidget basePaidLinkMicWidget = (BasePaidLinkMicWidget) this.receiver;
            basePaidLinkMicWidget.getClass();
            basePaidLinkMicWidget.Kg(p0.LIZ, p0.LIZJ);
        }
    }

    @Override // X.InterfaceC309610By8
    public final void LLZZZIL(Map<String, Long> guestTimeRemaining) {
        Intrinsics.checkNotNullParameter(guestTimeRemaining, "guestTimeRemaining");
        C0CAV c0cavLg = Lg();
        if (c0cavLg != null) {
            c0cavLg.LLZZZIL(guestTimeRemaining);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget
    public final void Jg(C294930BaS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.Jg(state);
        if (state.LIZ) {
            C0CAV c0cavLg = Lg();
            if (c0cavLg != null) {
                c0cavLg.f();
                return;
            }
            return;
        }
        C0CAV c0cavLg2 = Lg();
        if (c0cavLg2 == null) {
            return;
        }
        c0cavLg2.t();
    }
}
