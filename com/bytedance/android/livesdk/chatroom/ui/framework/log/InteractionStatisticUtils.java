package com.bytedance.android.livesdk.chatroom.ui.framework.log;

import X.C1544905uW;
import X.C1557005wT;
import X.C1571005yj;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractionStatisticUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1557005wT interactionContext) {
        Intrinsics.checkNotNullParameter(interactionContext, "interactionContext");
        if (C1571005yj.LIZ.getValue().LIZ()) {
            ((InterfaceC918970Zue) Observable.interval(r5.getValue().LIZIZ(), r5.getValue().LIZJ(), TimeUnit.SECONDS).take(r5.getValue().LJ()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(interactionContext.LIZ))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(interactionContext, 483), 262));
        }
    }

    public static void LIZIZ(C1544905uW interactionContext) {
        Intrinsics.checkNotNullParameter(interactionContext, "interactionContext");
        if (LiveFlavorUtils.isDouyin) {
            Observable observableDelay = Observable.just(1).delay(60000L, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            ((InterfaceC918970Zue) observableDelay.compose(new C945080aal()).as(C1634230sWI.LIZLLL(interactionContext.LIZ))).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(interactionContext, 484), 262), RxUtil.LIZIZ);
        }
    }
}
