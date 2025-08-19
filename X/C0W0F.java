package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabKevaUtil;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.base.NormalRequestAction;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* renamed from: X.0W0F, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W0F extends BaseViewModel implements NormalRequestAction<Pair<? extends String, ? extends Integer>> {
    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Unit Hr() {
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Object pv(Object obj, Continuation<? super Unit> continuation) {
        return NormalRequestAction.DefaultImpls.LIZ(this, obj, continuation);
    }

    @Override // com.ss.android.ugc.aweme.utils.base.NormalRequestAction
    public final Object Qr0(Pair<? extends String, ? extends Integer> pair, Continuation continuation) {
        Pair<? extends String, ? extends Integer> pair2 = pair;
        if (C2397761Imx.LIZIZ.setSettings(pair2.getFirst(), pair2.getSecond().intValue()).status_code == 0) {
            Lazy lazy = EntertainmentTabKevaUtil.LIZ;
            C0W1N.LIZIZ.LIZJ(pair2.getSecond().intValue(), "entertainment_tab");
            EventBusWrapper.post(new C0W0G());
            Event event = new Event("entertainment_tab_privacy_status_change", System.currentTimeMillis(), null);
            event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_public", Boxing.boxBoolean(EntertainmentTabKevaUtil.LIZ()))));
            EventCenter.enqueueEvent(event);
        }
        return Unit.INSTANCE;
    }
}
