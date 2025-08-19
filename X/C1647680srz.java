package X;

import Y.AObjectS169S0100000_32;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.live.datacontext.EventMember;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647680srz implements Function1<GiftStateMachineConfig.Event, Boolean> {
    public final Map<Class<? extends InterfaceC1648120ssh>, Set<GiftStateMachineConfig.Event.LazyEvent>> a = new LinkedHashMap();

    public C1647680srz() {
        InterfaceC1616790s4A<GiftStateMachineConfig.Event> interfaceC1616790s4AJl1;
        EventMember.InterceptorSet interceptorSetLIZJ;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4AJl1 = giftContextLIZIZ.jl1()) != null && (interceptorSetLIZJ = interfaceC1616790s4AJl1.LIZJ()) != null) {
            interceptorSetLIZJ.LIZ(this);
        }
        C1644670sn8.LIZLLL("GiftListViewModel", null, new AObjectS169S0100000_32(this, 21), true);
        C1644670sn8.LIZLLL("GiftTabViewModel", null, new AObjectS169S0100000_32(this, 22), true);
        C1644670sn8.LIZLLL("GiftDialogViewModel", null, new AObjectS169S0100000_32(this, 23), true);
        C1644670sn8.LIZLLL("GiftComboViewModel", null, new AObjectS169S0100000_32(this, 24), true);
    }

    public final void LIZ(InterfaceC1648120ssh interfaceC1648120ssh) {
        if (interfaceC1648120ssh != null) {
            Set<GiftStateMachineConfig.Event.LazyEvent> set = (Set) ((LinkedHashMap) this.a).get(interfaceC1648120ssh.getClass());
            this.a.remove(interfaceC1648120ssh.getClass());
            if (set != null) {
                for (GiftStateMachineConfig.Event.LazyEvent lazyEvent : set) {
                    GiftStateMachineConfig.Event.LazyEvent.LazyEventState lazyEventState = lazyEvent.LIZLLL;
                    GiftStateMachineConfig.Event.LazyEvent.LazyEventState lazyEventState2 = GiftStateMachineConfig.Event.LazyEvent.LazyEventState.FINISH;
                    if (lazyEventState != lazyEventState2) {
                        Intrinsics.checkNotNullParameter(lazyEventState2, "<set-?>");
                        lazyEvent.LIZLLL = lazyEventState2;
                        C1644670sn8.LJFF(lazyEvent.LIZIZ);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(GiftStateMachineConfig.Event event) {
        GiftStateMachineConfig.Event event2 = event;
        Intrinsics.checkNotNullParameter(event2, "event");
        if (event2 instanceof GiftStateMachineConfig.Event.LazyEvent) {
            GiftStateMachineConfig.Event.LazyEvent lazyEvent = (GiftStateMachineConfig.Event.LazyEvent) event2;
            if (lazyEvent.LIZLLL == GiftStateMachineConfig.Event.LazyEvent.LazyEventState.INITIALIZE) {
                if (((LinkedHashMap) this.a).get(lazyEvent.LIZJ) == null) {
                    this.a.put(lazyEvent.LIZJ, SetsKt__SetsKt.mutableSetOf(event2));
                } else {
                    Set set = (Set) ((LinkedHashMap) this.a).get(lazyEvent.LIZJ);
                    if (set != null) {
                        set.add(event2);
                    }
                }
                return Boolean.TRUE;
            }
        } else if (event2 instanceof C1649070suE) {
            ((LinkedHashMap) this.a).clear();
        }
        return Boolean.FALSE;
    }
}
