package X;

import Y.AConsumerS91S0100000_3;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.paid.PaidReplayPresenter;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.replay.PaidReplayCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1910007Tj implements InterfaceC1913307Uq, C07VH {
    public static final ArrayList<PaidSceneEnum> c = CollectionsKt__CollectionsKt.arrayListOf(PaidSceneEnum.PAID_REPLAY_ROOM, PaidSceneEnum.PAID_REPLAY_CAMERA, PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA);
    public final IPaidScope a;
    public PaidReplayCallback b;

    @Override // X.InterfaceC1913307Uq
    public final ILivePlayerClient J7() {
        return null;
    }

    @Override // X.InterfaceC1913307Uq
    public final void LLJJ(Bundle bundle) {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1910007Tj(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        if (scope.getPaidSceneViewEntry().isReplay()) {
            C07NN.LIZIZ(scope).Lg(InterfaceC1913307Uq.class, this);
        }
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayPresenterCallbackDispatchAbility(");
        sb.append(hashCode());
        sb.append(')');
        ALogger.i(StringBuilderCache.release(sb), msg);
    }

    public final void LIZIZ(PaidReplayPresenter paidReplayPresenter) {
        C07U5 c07u5RL0;
        InterfaceC1162204Zt<Triple<Long, Long, Long>> interfaceC1162204ZtHl1;
        Observable<Triple<Long, Long, Long>> observableOnValueChanged;
        C07U5 c07u5RL02;
        InterfaceC1162204Zt<C07UR> interfaceC1162204ZtIl1;
        C07UR value;
        PaidReplayCallback paidReplayCallback = this.b;
        if (paidReplayCallback == null || !Intrinsics.areEqual(paidReplayCallback, paidReplayPresenter)) {
            Iterator<PaidSceneEnum> it = c.iterator();
            while (it.hasNext()) {
                PaidSceneEnum next = it.next();
                InterfaceC1910407Tn interfaceC1910407TnPg = C07NN.LIZIZ(this.a).Pg(next);
                if (interfaceC1910407TnPg != null && (c07u5RL02 = interfaceC1910407TnPg.RL0()) != null && (interfaceC1162204ZtIl1 = c07u5RL02.il1()) != null && (value = interfaceC1162204ZtIl1.getValue()) != null) {
                    value.LIZ(new ALambdaS476S0200000_3(this, next, 124));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("register transition Listener for ");
                    sb.append(next.name());
                    LIZ(StringBuilderCache.release(sb));
                }
                InterfaceC1910407Tn interfaceC1910407TnPg2 = C07NN.LIZIZ(this.a).Pg(next);
                if (interfaceC1910407TnPg2 != null && (c07u5RL0 = interfaceC1910407TnPg2.RL0()) != null && (interfaceC1162204ZtHl1 = c07u5RL0.hl1()) != null && (observableOnValueChanged = interfaceC1162204ZtHl1.onValueChanged()) != null) {
                    observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 915), 596));
                }
            }
        }
        this.b = paidReplayPresenter;
    }
}
