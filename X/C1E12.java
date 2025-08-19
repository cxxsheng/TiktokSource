package X;

import Y.AConsumerS136S0100000_49;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1E12, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E12 {
    public final C1E13 LIZ;
    public final IFormatLiveMessageApi LIZIZ;
    public final FormatLiveServiceLogic LIZJ;
    public boolean LIZLLL;
    public Disposable LJ;

    public final void LIZ() {
        C1E1A c1e1a;
        FormatLiveBaseMessage formatLiveBaseMessage = (FormatLiveBaseMessage) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZ.c);
        if (formatLiveBaseMessage instanceof C1E1A) {
            c1e1a = (C1E1A) formatLiveBaseMessage;
        } else {
            c1e1a = null;
        }
        if (c1e1a != null && c1e1a.LJII) {
            C1E13 c1e13 = this.LIZ;
            int itemCount = c1e13.getItemCount() - 1;
            if (itemCount >= 0 && itemCount < c1e13.c.size()) {
                c1e13.c.remove(itemCount);
                c1e13.notifyItemRemoved(itemCount);
            }
        }
        this.LIZLLL = false;
    }

    public final void LIZIZ() {
        String value;
        C2277931DzA c2277931DzA;
        InterfaceC1162204Zt<String> interfaceC1162204ZtVl1;
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observableTimer = Observable.timer(15000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LJ = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 41), 18));
        if (!this.LIZLLL) {
            C1E13 c1e13 = this.LIZ;
            int itemCount = c1e13.getItemCount();
            C1E1A c1e1a = new C1E1A();
            c1e1a.LJ = false;
            c1e1a.LJII = true;
            FormatLiveServiceLogic formatLiveServiceLogic = this.LIZJ;
            if (formatLiveServiceLogic == null || (c2277931DzA = formatLiveServiceLogic.c) == null || (interfaceC1162204ZtVl1 = c2277931DzA.vl1()) == null || (value = interfaceC1162204ZtVl1.getValue()) == null) {
                value = "";
            }
            c1e1a.LIZJ = value;
            c1e13.LLLLIL(itemCount, c1e1a);
            this.LIZIZ.tryScrollToBottomWhenMessageUpdate();
            this.LIZLLL = true;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277131Dxs event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ();
    }

    public C1E12(C1E13 adapter, IFormatLiveMessageApi messageApi) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(messageApi, "messageApi");
        this.LIZ = adapter;
        this.LIZIZ = messageApi;
        this.LIZJ = (FormatLiveServiceLogic) RipsDslKt.getRipsService(adapter.a, FormatLiveServiceLogic.class, RipsScene.FamiliarList);
        EventBusWrapper.register(this);
    }
}
