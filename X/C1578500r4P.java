package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578500r4P implements C07VH, C07KQ {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07KQ
    public final void LIZJ() {
        C1578730r4m.LJII("livesdk_match_chat_badgeview_click", new HashMap());
    }

    @Override // X.C07KQ
    public final boolean LIZ(DataCenter dataCenter) {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL == null || ChatChannelUtils.LIZIZ(roomContextLIZLLL) == null) {
            return false;
        }
        return true;
    }

    @Override // X.C07KQ
    public final Long LIZLLL(DataCenter dataCenter) {
        InterfaceC1162204Zt<C1578920r55> state;
        C1578920r55 value;
        InterfaceC1579360r5n interfaceC1579360r5nLJII = ChatChannelUtils.LJII(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2));
        if (interfaceC1579360r5nLJII != null && (state = interfaceC1579360r5nLJII.getState()) != null && (value = state.getValue()) != null) {
            return Long.valueOf(value.LIZIZ);
        }
        return null;
    }

    @Override // X.C07KQ
    public final void LIZIZ(DataCenter dataCenter, CompositeDisposable compositeDisposable, C07KS callback) {
        Maybe<AbstractC1443570nYm<InterfaceC1579000r5D>> maybeLIZIZ;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2));
        if (interfaceC1702406epLJIILL != null && (maybeLIZIZ = interfaceC1702406epLJIILL.LIZIZ()) != null && (disposableSubscribe = maybeLIZIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(compositeDisposable, callback, 86), 158))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }
}
