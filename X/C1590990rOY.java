package X;

import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.selectedmessage.SelectedMsgABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.publicscreen.selectedmessage.strategy.SelectedMsgBuffer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590990rOY extends C06GX<InterfaceC1591160rOp> implements InterfaceC1589870rMk {
    public final InterfaceC1588880rL9 b;
    public boolean c;
    public final SelectedMsgBuffer d;
    public final C1591090rOi e;
    public final List<AbstractC1587520rIx<?>> f;
    public final C1591560rPT g;
    public final C1591960rQ7 h;

    @Override // X.InterfaceC1589870rMk
    public final void LJJIJIIJI(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.c) {
            return;
        }
        this.d.LIZ(message);
    }

    @Override // X.InterfaceC1589870rMk
    public final void LJJIIZI(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.c) {
            return;
        }
        LJJJJL(CollectionsKt__CollectionsJVMKt.listOf(message));
    }

    @Override // X.InterfaceC1589870rMk
    public final void LJJIL(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.c) {
            return;
        }
        C1591960rQ7 c1591960rQ7 = this.h;
        c1591960rQ7.getClass();
        ((LinkedList) c1591960rQ7.LJ).add(message);
    }

    @Override // X.InterfaceC1589870rMk
    public final void LJJIFFI(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.c) {
            return;
        }
        SelectedMsgBuffer selectedMsgBuffer = this.d;
        selectedMsgBuffer.getClass();
        ((ArrayDeque) selectedMsgBuffer.LIZLLL).add(message);
        Iterator it = ((ArrayList) selectedMsgBuffer.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1590980rOX) it.next()).LIZ(message, ((ArrayDeque) selectedMsgBuffer.LIZLLL).size());
        }
    }

    public final void LJJJJL(List<? extends AbstractC1587520rIx<?>> list) {
        int size = ((ArrayList) this.f).size();
        C1591090rOi c1591090rOi = this.e;
        if (size >= c1591090rOi.LIZIZ) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(c1591090rOi.LIZLLL, list.size());
            ((ArrayList) this.f).subList(0, iCoerceAtMost).clear();
            if (getViewInterface() != null) {
                getViewInterface().va(iCoerceAtMost);
            }
            C1591040rOd.LIZ(iCoerceAtMost, "list full");
        }
        int size2 = ((ArrayList) this.f).size();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((ArrayList) this.f).add(it.next());
        }
        InterfaceC1591160rOp viewInterface = getViewInterface();
        if (viewInterface != null) {
            viewInterface.wa(size2, list.size());
        }
    }

    public C1590990rOY(InterfaceC1588880rL9 mTextMessageConfig, TransmitHandler mMainHandler, DataCenter dataCenter, C1591000rOZ selectedDataSource) {
        Intrinsics.checkNotNullParameter(mTextMessageConfig, "mTextMessageConfig");
        Intrinsics.checkNotNullParameter(mMainHandler, "mMainHandler");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(selectedDataSource, "selectedDataSource");
        this.b = mTextMessageConfig;
        this.c = true;
        SelectedMsgBuffer selectedMsgBuffer = new SelectedMsgBuffer(selectedDataSource);
        this.d = selectedMsgBuffer;
        this.e = SelectedMsgABHelper.LIZIZ();
        this.f = new ArrayList();
        C1591560rPT c1591560rPT = new C1591560rPT(dataCenter, PublicScreenABHelper.LIZLLL(DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false)), new C1591140rOn(this));
        this.g = c1591560rPT;
        InterfaceC1591580rPV<C2007307mu> interfaceC1591580rPV = new InterfaceC1591580rPV<C2007307mu>() { // from class: X.0rOc
            @Override // X.InterfaceC1591580rPV
            public final void LIZ(C2007307mu c2007307mu) {
                C2007307mu updateInfo = c2007307mu;
                Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
                SelectedMsgBuffer selectedMsgBuffer2 = this.LIZ.d;
                selectedMsgBuffer2.getClass();
                ArrayList arrayList = new ArrayList();
                if (selectedMsgBuffer2.LIZ.LIZIZ()) {
                    int i = updateInfo.LIZ;
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = i;
                    if (i > 0) {
                        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) ((ArrayDeque) selectedMsgBuffer2.LIZLLL).poll();
                        if (abstractC1587520rIx != null) {
                            arrayList.add(abstractC1587520rIx);
                            intRef.element--;
                            C1591040rOd.LIZIZ(abstractC1587520rIx);
                        }
                        while (intRef.element > 0 && (!((ArrayDeque) selectedMsgBuffer2.LIZJ).isEmpty())) {
                            AbstractC1587520rIx abstractC1587520rIx2 = (AbstractC1587520rIx) ((ArrayDeque) selectedMsgBuffer2.LIZJ).poll();
                            if (abstractC1587520rIx2 != null) {
                                arrayList.add(abstractC1587520rIx2);
                                intRef.element--;
                                C1591040rOd.LIZIZ(abstractC1587520rIx2);
                            }
                        }
                        while (intRef.element > 0 && (!((ArrayDeque) selectedMsgBuffer2.LIZLLL).isEmpty())) {
                            AbstractC1587520rIx abstractC1587520rIx3 = (AbstractC1587520rIx) ((ArrayDeque) selectedMsgBuffer2.LIZLLL).poll();
                            if (abstractC1587520rIx3 != null) {
                                arrayList.add(abstractC1587520rIx3);
                                intRef.element--;
                                C1591040rOd.LIZIZ(abstractC1587520rIx3);
                            }
                        }
                    }
                } else {
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(updateInfo.LIZ, ((ArrayDeque) selectedMsgBuffer2.LIZJ).size());
                    if (iCoerceAtMost > 0) {
                        int i2 = 0;
                        do {
                            AbstractC1587520rIx abstractC1587520rIx4 = (AbstractC1587520rIx) ((ArrayDeque) selectedMsgBuffer2.LIZJ).poll();
                            if (abstractC1587520rIx4 != null) {
                                arrayList.add(abstractC1587520rIx4);
                                C1591040rOd.LIZIZ(abstractC1587520rIx4);
                            }
                            i2++;
                        } while (i2 < iCoerceAtMost);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object message = it.next();
                    C1590990rOY c1590990rOY = this.LIZ;
                    c1590990rOY.getClass();
                    Intrinsics.checkNotNullParameter(message, "message");
                    C1591960rQ7 c1591960rQ7 = c1590990rOY.h;
                    c1591960rQ7.getClass();
                    ((LinkedList) c1591960rQ7.LJ).add(message);
                }
                this.LIZ.h.LIZ();
            }
        };
        C1588840rL5 c1588840rL5 = C1588840rL5.LIZ;
        this.h = new C1591960rQ7(mTextMessageConfig, mMainHandler, new ALambdaS916S0100000_32(this, 846));
        ((ArrayList) selectedMsgBuffer.LIZIZ).add(new InterfaceC1590980rOX() { // from class: X.0rNk
            @Override // X.InterfaceC1590980rOX
            public final void LIZ(AbstractC1587520rIx<?> absTextMessage, int i) {
                String messageMethod;
                Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queue_size: ");
                sb.append(i);
                sb.append(", msg_id: ");
                sb.append(absTextMessage.LIZIZ.getMessageId());
                sb.append(", msg_type：");
                T t2 = absTextMessage.LIZIZ;
                if (t2 != 0) {
                    messageMethod = t2.getMessageMethod();
                } else {
                    messageMethod = null;
                }
                sb.append(messageMethod);
                C1585590rFq.LIZ("chosen_screen_message_enqueue", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1590980rOX
            public final void LIZIZ(AbstractC1587520rIx<?> absTextMessage, SelectedMsgBuffer.DropReason reason) {
                Intrinsics.checkNotNullParameter(absTextMessage, "absTextMessage");
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reason: ");
                sb.append(reason.name());
                sb.append(",msg_type: ");
                sb.append(absTextMessage.LIZIZ.getMessageMethod());
                sb.append(", msg_id: ");
                sb.append(absTextMessage.LIZIZ.getMessageId());
                sb.append(", msg_drop_diff_time: ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long lLJIIZILJ = absTextMessage.LJIIZILJ();
                Intrinsics.checkNotNullExpressionValue(lLJIIZILJ, "getMessageReceiveTime(...)");
                sb.append(jCurrentTimeMillis - lLJIIZILJ.longValue());
                C1585590rFq.LIZ("chosen_screen_message_drop", StringBuilderCache.release(sb));
            }
        });
        ((ArrayList) c1591560rPT.LIZ).add(interfaceC1591580rPV);
    }
}
