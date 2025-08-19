package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState;
import com.bytedance.android.livesdk.interactivity.common.StateReportApi;
import com.bytedance.android.livesdk.interactivity.publicscreen.repository.IPSMessageRepoManager;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.waitbuffer.MultiActionAndPriorityMessageBuffer;
import com.bytedance.android.livesdk.interactivity.utils.PublicScreenMessageMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0rKY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588510rKY extends C1589580rMH implements InterfaceC1588550rKc {
    public final PublicScreenContext U;
    public final Collection<InterfaceC1588530rKa> V;
    public final Map<String, InterfaceC1588440rKR> W;

    /* renamed from: X, reason: collision with root package name */
    public final Set<String> f3466X;

    @Override // X.InterfaceC1588550rKc
    public final void Xd0() {
        this.A.i61("WebcastPublicAreaHoverMessage");
    }

    @Override // X.C1589580rMH
    public final void LJJLIL() {
        Iterator<T> it = this.f3466X.iterator();
        while (it.hasNext()) {
            this.A.i61((String) it.next());
        }
    }

    @Override // X.C1589580rMH
    public final void LJJLIIIJILLIZJL() {
        super.LJJLIIIJILLIZJL();
        Iterator<T> it = this.U.al1().getValue().iterator();
        while (it.hasNext()) {
            ((InterfaceC1588520rKZ) it.next()).LIZIZ();
        }
    }

    @Override // X.C1589580rMH
    public final void LJJLIIIJJI() {
        Iterator<T> it = this.U.al1().getValue().iterator();
        while (it.hasNext()) {
            ((InterfaceC1588520rKZ) it.next()).LIZLLL();
        }
    }

    @Override // X.C1589580rMH, X.InterfaceC1587330rIe
    public final void unloadModel() {
        super.unloadModel();
        C1588500rKX value = this.U.cl1().getValue();
        value.getClass();
        if (!value.b) {
            ((ArrayList) value.a).remove(this);
        }
        PublicScreenContext publicScreenContext = this.U;
        ((InterfaceC1588540rKb) ((InterfaceC1702506eq) publicScreenContext.f6572t.LIZ(publicScreenContext, PublicScreenContext.x[18])).getValue()).unload();
    }

    @Override // X.C1589580rMH
    public final boolean LJJJZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (!(abstractC1587520rIx instanceof C1588430rKQ)) {
            return super.LJJJZ(abstractC1587520rIx);
        }
        C1588430rKQ c1588430rKQ = (C1588430rKQ) abstractC1587520rIx;
        boolean zLJIIIIZZ = c1588430rKQ.LJJIJIIJI.LJIIIIZZ();
        c1588430rKQ.LJJI = zLJIIIIZZ;
        return zLJIIIIZZ;
    }

    @Override // X.C1589580rMH
    public final boolean LJJLIIIJJIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<T> it = this.V.iterator();
        while (it.hasNext()) {
            if (((InterfaceC1588530rKa) it.next()).LIZIZ(abstractC1587520rIx)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1588550rKc
    public final void Y8(AbstractC1588420rKP messageModel) {
        Intrinsics.checkNotNullParameter(messageModel, "messageModel");
        LJLIIIL(new C1588430rKQ(new C0AD7(), messageModel));
    }

    @Override // X.C1589580rMH
    public final void LJJJJLL(IBaseLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator<T> it = this.U.al1().getValue().iterator();
        while (it.hasNext()) {
            ((InterfaceC1588520rKZ) it.next()).LJI(message);
        }
    }

    @Override // X.C1589580rMH
    public final boolean LJJJLZIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        C261490A6m c261490A6mLJIJJLI;
        if (!(abstractC1587520rIx instanceof C1588430rKQ)) {
            return super.LJJJLZIJ(abstractC1587520rIx);
        }
        if (this.f3470O && (c261490A6mLJIJJLI = abstractC1587520rIx.LJIJJLI()) != null && Intrinsics.areEqual(c261490A6mLJIJJLI.b, Boolean.TRUE)) {
            return super.LJJJLZIJ(abstractC1587520rIx);
        }
        C1588430rKQ c1588430rKQ = (C1588430rKQ) abstractC1587520rIx;
        if (c1588430rKQ.LJIIZILJ == null) {
            c1588430rKQ.LJIIZILJ = Boolean.valueOf(c1588430rKQ.LJJIJIIJI.LJII());
        }
        Boolean isFold = c1588430rKQ.LJIIZILJ;
        Intrinsics.checkNotNullExpressionValue(isFold, "isFold");
        return isFold.booleanValue();
    }

    @Override // X.C1589580rMH
    public final void LJJLI(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<T> it = this.U.al1().getValue().iterator();
        while (it.hasNext()) {
            ((InterfaceC1588520rKZ) it.next()).LJIIL(abstractC1587520rIx);
        }
    }

    @Override // X.C1589580rMH
    public final void LJJLIIIJL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<T> it = this.U.al1().getValue().iterator();
        while (it.hasNext()) {
            ((InterfaceC1588520rKZ) it.next()).LJIIJ(abstractC1587520rIx);
        }
    }

    @Override // X.C1589580rMH
    public final void LJJLJ(int i) {
        if (i > 0 && !this.U.isCleared() && this.U.qQ().getValue().booleanValue()) {
            this.U.qQ().setValue(Boolean.FALSE);
        }
    }

    @Override // X.C1589580rMH
    public final boolean LJJZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (!(abstractC1587520rIx instanceof C1588430rKQ)) {
            return false;
        }
        Iterator<T> it = this.V.iterator();
        while (it.hasNext()) {
            ((InterfaceC1588530rKa) it.next()).LIZLLL(((C1588430rKQ) abstractC1587520rIx).LJJIJIIJI);
        }
        return false;
    }

    @Override // X.C1589580rMH
    public final boolean LJJZZI(AbstractC1587520rIx<?> abstractC1587520rIx) {
        for (Object obj : this.V) {
            if (((InterfaceC1588530rKa) obj).LIZ(abstractC1587520rIx, ShowArea.Fold)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.C1589580rMH
    public final boolean LJJZZIII(AbstractC1587520rIx<?> abstractC1587520rIx) {
        for (Object obj : this.V) {
            if (((InterfaceC1588530rKa) obj).LIZ(abstractC1587520rIx, ShowArea.Scroll)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void LJLIIIL(C1588430rKQ c1588430rKQ) {
        if (c1588430rKQ.LJJIJIIJI.LJ()) {
            LJJLI(c1588430rKQ);
            if (C1588460rKT.LIZIZ(c1588430rKQ)) {
                return;
            }
            LJJJJZ(c1588430rKQ, true, true);
            LJJJJLL(c1588430rKQ.LJJIJ);
            return;
        }
        Iterator<T> it = this.V.iterator();
        while (it.hasNext()) {
            ((InterfaceC1588530rKa) it.next()).LIZJ(c1588430rKQ.LJJIJIIJI);
        }
        LJJJJLI(c1588430rKQ);
        LJJJJLL(c1588430rKQ.LJJIJ);
    }

    @Override // X.C1589580rMH, X.InterfaceC1587330rIe
    public final void LJJJJJ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LJJJJJ(dataCenter);
        C1588500rKX value = this.U.cl1().getValue();
        value.getClass();
        if (!value.b && !((ArrayList) value.a).contains(this)) {
            ((ArrayList) value.a).add(this);
        }
        PublicScreenContext publicScreenContext = this.U;
        ((InterfaceC1588540rKb) ((InterfaceC1702506eq) publicScreenContext.f6572t.LIZ(publicScreenContext, PublicScreenContext.x[18])).getValue()).load();
    }

    @Override // X.C1589580rMH
    public final void LJJLIIIIJ(AbstractC1587520rIx<?> abstractC1587520rIx, ShowArea showArea) {
        Intrinsics.checkNotNullParameter(showArea, "showArea");
        if (abstractC1587520rIx == null) {
            return;
        }
        Iterator<T> it = this.U.al1().getValue().iterator();
        while (it.hasNext()) {
            ((InterfaceC1588520rKZ) it.next()).LJ(abstractC1587520rIx, showArea);
        }
    }

    @Override // X.C1589580rMH
    public final void LJJLIIIJLJLI(int i, long j) {
        if (!this.U.isCleared()) {
            PublicScreenContext publicScreenContext = this.U;
            C951570alE c951570alE = publicScreenContext.d;
            KProperty<?>[] kPropertyArr = PublicScreenContext.x;
            ((InterfaceC1162304Zu) c951570alE.LIZ(publicScreenContext, kPropertyArr[2])).setValue(Integer.valueOf(i));
            PublicScreenContext publicScreenContext2 = this.U;
            ((InterfaceC1162304Zu) publicScreenContext2.e.LIZ(publicScreenContext2, kPropertyArr[3])).setValue(Long.valueOf(j));
        }
    }

    @Override // X.C1589580rMH
    public final boolean LJJLIIJ(IBaseLiveMessage message, long j) {
        String messageMethod;
        PSMessageAction pSMessageActionLIZ;
        Set<String> set = this.f3466X;
        String messageMethod2 = null;
        if (message != null) {
            messageMethod = message.getMessageMethod();
        } else {
            messageMethod = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(set, messageMethod)) {
            return false;
        }
        Map<String, InterfaceC1588440rKR> map = this.W;
        if (message != null) {
            messageMethod2 = message.getMessageMethod();
        }
        InterfaceC1588440rKR interfaceC1588440rKR = (InterfaceC1588440rKR) ((LinkedHashMap) map).get(messageMethod2);
        if (interfaceC1588440rKR != null) {
            Intrinsics.checkNotNull(message, "null cannot be cast to non-null type com.bytedance.android.live.base.model.message.IBaseLiveMessage");
            C1587080rIF c1587080rIFLIZ = interfaceC1588440rKR.LIZ(message);
            if (c1587080rIFLIZ != null) {
                PSMessageAction pSMessageAction = c1587080rIFLIZ.LJIIIZ;
                PSMessageAction pSMessageAction2 = PSMessageAction.UNKNOW;
                if (pSMessageAction == pSMessageAction2) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    if (message instanceof IPublicScreenMessage) {
                        pSMessageActionLIZ = C1588460rKT.LIZ(((IPublicScreenMessage) message).getOrInitPublicAreaCommon());
                    } else {
                        pSMessageActionLIZ = pSMessageAction2;
                    }
                    if (pSMessageActionLIZ != pSMessageAction2 && pSMessageActionLIZ != null) {
                        c1587080rIFLIZ.LJIIIZ = pSMessageActionLIZ;
                    }
                }
                c1587080rIFLIZ.LIZ = message.isFromFirstRequest();
                c1587080rIFLIZ.LIZIZ = j;
                LJLIIIL(new C1588430rKQ(new C0AD7(), c1587080rIFLIZ));
            }
        }
        return true;
    }

    @Override // X.C1589580rMH
    public final void LJJLJLI(Boolean bool, PublicScreenHeatState publicScreenHeatState, C1594360rTz c1594360rTz, PSMessageHeatState pSMessageHeatState) {
        if (this.U.isCleared()) {
            return;
        }
        if (bool != null) {
            bool.booleanValue();
            PublicScreenContext publicScreenContext = this.U;
            ((InterfaceC1162304Zu) publicScreenContext.c.LIZ(publicScreenContext, PublicScreenContext.x[1])).setValue(bool);
        }
        if (publicScreenHeatState != null) {
            DataCenter dataCenter = this.mDataCenter;
            if (dataCenter != null) {
                if (publicScreenHeatState == PublicScreenHeatState.COLD && LJJJLL()) {
                    StateReportApi stateReportApi = (StateReportApi) LiveClient.get().getService(StateReportApi.class);
                    long roomId = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getRoomId();
                    long roomId2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getRoomId();
                    String ownerUserIdString = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getOwnerUserIdString();
                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                    Observable<C941030aUE<Object>> observableRoomEventReport = stateReportApi.roomEventReport(10, roomId, 21, roomId2, 1L, ownerUserIdString);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Observable<R> observableCompose = observableRoomEventReport.compose(new C945080aal());
                    if (observableCompose != 0) {
                        observableCompose.subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS388S0000000_30.get$arr$(304), 365), new AConsumerS119S0100000_32((Function1) AFLambdaS388S0000000_30.get$arr$(305), 365));
                    }
                } else if (publicScreenHeatState == PublicScreenHeatState.HOT && LJJJLL()) {
                    StateReportApi stateReportApi2 = (StateReportApi) LiveClient.get().getService(StateReportApi.class);
                    long roomId3 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getRoomId();
                    long roomId4 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getRoomId();
                    String ownerUserIdString2 = DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getOwnerUserIdString();
                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
                    Observable<C941030aUE<Object>> observableRoomEventReport2 = stateReportApi2.roomEventReport(10, roomId3, 22, roomId4, 1L, ownerUserIdString2);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    Observable<R> observableCompose2 = observableRoomEventReport2.compose(new C945080aal());
                    if (observableCompose2 != 0) {
                        observableCompose2.subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS388S0000000_30.get$arr$(306), 365), new AConsumerS119S0100000_32((Function1) AFLambdaS388S0000000_30.get$arr$(307), 365));
                    }
                }
            }
            this.U.IL0().setValue(publicScreenHeatState);
        }
        if (c1594360rTz != null) {
            this.U.S3().setValue(c1594360rTz);
        }
        if (pSMessageHeatState != null) {
            PublicScreenMessageMonitor publicScreenMessageMonitor = PublicScreenMessageMonitor.LIZ;
            PublicScreenMessageMonitor.LJIJI = pSMessageHeatState;
            PublicScreenContext publicScreenContext2 = this.U;
            ((InterfaceC1162304Zu) publicScreenContext2.h.LIZ(publicScreenContext2, PublicScreenContext.x[6])).setValue(pSMessageHeatState);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1588510rKY(PublicScreenContext publicScreenContext, IPSMessageRepoManager repoManager, DynamicSpeedMessageUpdaterV2 updater, AbstractC1590110rN8 waitBuffer, C1589640rMN config) {
        MultiActionAndPriorityMessageBuffer multiActionAndPriorityMessageBuffer;
        super(repoManager, updater, waitBuffer, config);
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(repoManager, "repoManager");
        Intrinsics.checkNotNullParameter(updater, "updater");
        Intrinsics.checkNotNullParameter(waitBuffer, "waitBuffer");
        Intrinsics.checkNotNullParameter(config, "config");
        this.U = publicScreenContext;
        C951570alE c951570alE = publicScreenContext.f6571m;
        KProperty<?>[] kPropertyArr = PublicScreenContext.x;
        this.V = ((LinkedHashMap) ((C1588710rKs) ((InterfaceC1702506eq) c951570alE.LIZ(publicScreenContext, kPropertyArr[11])).getValue()).a).values();
        Map map = ((C1588710rKs) ((InterfaceC1702506eq) publicScreenContext.i.LIZ(publicScreenContext, kPropertyArr[7])).getValue()).a;
        this.W = map;
        this.f3466X = ((LinkedHashMap) map).keySet();
        if ((waitBuffer instanceof MultiActionAndPriorityMessageBuffer) && (multiActionAndPriorityMessageBuffer = (MultiActionAndPriorityMessageBuffer) waitBuffer) != null) {
            InterfaceC1162204Zt<? extends PSMessageHeatState> source = (InterfaceC1162204Zt) publicScreenContext.h.LIZ(publicScreenContext, kPropertyArr[6]);
            Intrinsics.checkNotNullParameter(source, "source");
            multiActionAndPriorityMessageBuffer.LJIIJJI = source;
        }
        publicScreenContext.Pz0().LIZLLL(this);
    }
}
