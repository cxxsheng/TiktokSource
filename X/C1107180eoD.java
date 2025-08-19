package X;

import X.C1107200eoF;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0eoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107180eoD extends AbstractC806900VeH<Boolean> implements C0UKN {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0eoE] */
    public C1107180eoD() {
        C1D5H.LIZIZ.LJIIIZ(new InterfaceC1109500erx() { // from class: X.0eoE
            @Override // X.InterfaceC1109500erx
            public final void LIZ(String from, final boolean z) {
                Intrinsics.checkNotNullParameter(from, "from");
                this.LIZ.getClass();
                ThreadUtilsKt.runOnMainThread(new Function0<Unit>() { // from class: com.ss.android.ugc.campaign.host.event.TopWindowLiveData$postTopWindowShowEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        EventBusWrapper.post(new C1107200eoF(z));
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTopWindowShowEvent(C1107200eoF event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(Boolean.valueOf(event.LIZ));
    }
}
