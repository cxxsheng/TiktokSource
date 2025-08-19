package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.vs.panel.statemachine.helper.GiftReceiverStateHelperKt;
import com.bytedance.android.livesdk.message.model.IGroupShowUserUpdateMessage;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0srN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647300srN extends AbsGiftStateMachineViewModel implements OnMessageListener {
    public static final /* synthetic */ int h = 0;
    public final CompositeDisposable e;
    public final IMessageManager f;
    public final StateMachine<AbstractC1648330st2, GiftStateMachineConfig.Event, AbstractC1648580stR> g;

    public final AbstractC1648330st2 LIZLLL() {
        return this.g.LIZIZ();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZ() {
        super.LIZ();
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.interfaces.OnMessageListener");
            iMessageManager.removeMessageListener(this);
        }
        this.e.clear();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZJ(GiftStateMachineConfig.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.g.transition(event, null);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        ArrayList arrayList;
        List<C21241117xe> list;
        List<C21241117xe> list2;
        Object objLJFF;
        long j;
        C266510APu c266510APuLJIIJJI;
        if (iMessage instanceof IGroupShowUserUpdateMessage) {
            C266510APu info = ((IGroupShowUserUpdateMessage) iMessage).getInfo();
            if (info != null) {
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
                } else {
                    objLJFF = null;
                }
                GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF;
                if (giftReceiverRepoService != null && (c266510APuLJIIJJI = giftReceiverRepoService.LJIIJJI()) != null) {
                    j = c266510APuLJIIJJI.LJIIIIZZ;
                } else {
                    j = 0;
                }
                info.LJIIIIZZ = j;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("groupShowUsers size = ");
            if (info != null && (list2 = info.LIZ) != null) {
                numValueOf = Integer.valueOf(list2.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C21223317um.LIZLLL("GiftReceiverViewModel", StringBuilderCache.release(sb));
            if (((Number) C1646450sq0.LIZLLL.getValue(null, C1646450sq0.LIZ[2])).intValue() == 1 && info != null && info.LJFF == 2) {
                return;
            }
            StateMachine<AbstractC1648330st2, GiftStateMachineConfig.Event, AbstractC1648580stR> stateMachine = this.g;
            if (info != null && (list = info.LIZ) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C21241117xe) it.next()).LIZ);
                }
            } else {
                arrayList = new ArrayList();
            }
            stateMachine.transition(new C1648560stP(info, arrayList), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1647300srN(DataCenter dataCenter, LifecycleOwner owner) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = new CompositeDisposable();
        this.f = (IMessageManager) dataCenter.get("data_message_manager");
        this.g = GiftReceiverStateHelperKt.LIZ(new ALambdaS916S0100000_32(this, 447));
    }
}
