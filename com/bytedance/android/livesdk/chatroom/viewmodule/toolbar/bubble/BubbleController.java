package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble;

import X.AbstractC1443570nYm;
import X.C07BK;
import X.C07C4;
import X.C0PBC;
import X.InterfaceC1162704Zy;
import X.InterfaceC1865507Cg;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BubbleController {
    public final BubbleEnv LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final CompositeDisposable LJ;

    public final void LIZIZ() {
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        C07C4 c07c4 = (C07C4) MorePanelDynamicControllerViewModel.w.getInstance(this.LIZ.LIZIZ);
        if (c07c4 != null) {
            c07c4.Vg1(this.LIZ);
            PublishSubject publishSubjectWJ0 = c07c4.WJ0();
            if (publishSubjectWJ0 != null && (disposableSubscribe2 = publishSubjectWJ0.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 603), 377))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.LJ);
            }
            PublishSubject publishSubjectLS = c07c4.lS();
            if (publishSubjectLS != null && (disposableSubscribe = publishSubjectLS.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 604), 377))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJ);
            }
        }
    }

    public final void LIZJ() {
        InterfaceC1162704Zy<Room> interactionDataPrepared;
        Observable observableLJ;
        Disposable disposableSubscribe;
        if (!C07BK.LIZ() && this.LIZ.LIZ().LIZLLL()) {
            MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL(this.LIZIZ);
            simpleAlogArgsBuilder.LIZJ("受频控影响无法加载气泡");
            MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
            return;
        }
        ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 271);
        RoomContext roomContext = this.LIZ.LIZ;
        if (roomContext != null && (interactionDataPrepared = roomContext.getInteractionDataPrepared()) != null) {
            if (interactionDataPrepared.getValue() != null) {
                aLambdaS834S0100000_3.invoke();
                return;
            }
            Observable<AbstractC1443570nYm<Room>> observableOnValueChanged = interactionDataPrepared.onValueChanged();
            if (observableOnValueChanged == null || (observableLJ = RxUtilKt.LJ(observableOnValueChanged)) == null || (disposableSubscribe = observableLJ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(aLambdaS834S0100000_3, (Function0<Unit>) 93), 377))) == null) {
                return;
            }
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJ);
            return;
        }
        aLambdaS834S0100000_3.invoke();
    }

    public BubbleController(BubbleEnv env) {
        Intrinsics.checkNotNullParameter(env, "env");
        this.LIZ = env;
        this.LIZIZ = "BubbleController";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 269));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 270));
        this.LJ = new CompositeDisposable();
    }

    public final void LIZ(ToolbarBubbleManager.BubbleInfo<?> bubbleInfo, InterfaceC1865507Cg bubble) {
        Intrinsics.checkNotNullParameter(bubbleInfo, "bubbleInfo");
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        this.LJ.add(C0PBC.LIZJ(bubbleInfo.LJII).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, bubble, 76), 377), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(387), 377)));
    }
}
