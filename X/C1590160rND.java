package X;

import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessagePriority;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS31S0000100_32;
import kotlin.jvm.internal.ALambdaS348S0300000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rND, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590160rND {
    public final PSMessageAction LIZ;
    public final C1590300rNR LIZIZ;
    public final List<InterfaceC1590150rNC> LIZJ;
    public final int LIZLLL;
    public final C1590270rNO LJ;
    public final C1590270rNO LJFF;
    public final C1590270rNO LJI;
    public final List<C1590270rNO> LJII;

    public final int LIZ(PSMessageHeatState heatState) {
        Intrinsics.checkNotNullParameter(heatState, "heatState");
        C1590200rNH c1590200rNHLIZ = this.LIZIZ.LIZ.LIZ(heatState);
        int size = 0;
        for (C1590270rNO c1590270rNO : this.LJII) {
            if (c1590200rNHLIZ.LIZIZ(c1590270rNO.a) > 0) {
                size += c1590270rNO.size();
            }
        }
        return size;
    }

    public final void LIZJ(AbstractC1587520rIx<?> message) {
        C1590270rNO c1590270rNO;
        Intrinsics.checkNotNullParameter(message, "message");
        PSMessagePriority pSMessagePriority = message.LJJIFFI;
        Intrinsics.checkNotNullExpressionValue(pSMessagePriority, "getPriority(...)");
        int i = C1590210rNI.LIZ[pSMessagePriority.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c1590270rNO = this.LJFF;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c1590270rNO = this.LJI;
            }
        } else {
            c1590270rNO = this.LJ;
        }
        c1590270rNO.getClass();
        C1590170rNE.LIZ(c1590270rNO.b, c1590270rNO.c, message, new ALambdaS348S0300000_32(c1590270rNO.d, (C1590160rND) message, (AbstractC1587520rIx<?>) c1590270rNO, (C1590270rNO) 4));
    }

    public final void LIZIZ(PSMessageHeatState heatState, List pollList, boolean z) {
        C1589840rMh c1589840rMh;
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(pollList, "pollList");
        Intrinsics.checkNotNullParameter(heatState, "heatState");
        if (z) {
            c1589840rMh = this.LIZIZ.LIZIZ;
        } else {
            c1589840rMh = this.LIZIZ.LIZ;
        }
        C1590200rNH pollConfig = c1589840rMh.LIZ(heatState);
        int i = 0;
        for (C1590270rNO c1590270rNO : this.LJII) {
            c1590270rNO.getClass();
            Intrinsics.checkNotNullParameter(pollConfig, "pollConfig");
            List listLIZJ = C1590170rNE.LIZJ(c1590270rNO.b, new ALambdaS31S0000100_32(System.currentTimeMillis() - (c1590270rNO.d.LIZLLL * 1000), 5));
            C1590160rND c1590160rND = c1590270rNO.d;
            Iterator it = ((ArrayList) listLIZJ).iterator();
            while (it.hasNext()) {
                AbstractC1587520rIx<?> message = (AbstractC1587520rIx) it.next();
                c1590160rND.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                Iterator<T> it2 = c1590160rND.LIZJ.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1590150rNC) it2.next()).LIZ(message, 1);
                }
            }
            int iLIZIZ2 = pollConfig.LIZIZ(c1590270rNO.a);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iLIZIZ2, c1590270rNO.b.size());
            if (iCoerceAtMost > 0) {
                int i2 = 0;
                do {
                    AbstractC1587520rIx<?> abstractC1587520rIxPoll = c1590270rNO.b.poll();
                    if (abstractC1587520rIxPoll != null) {
                        ((ArrayList) pollList).add(abstractC1587520rIxPoll);
                    }
                    i2++;
                } while (i2 < iCoerceAtMost);
            }
            i += iLIZIZ2 - iCoerceAtMost;
        }
        for (C1590270rNO c1590270rNO2 : this.LJII) {
            c1590270rNO2.getClass();
            Intrinsics.checkNotNullParameter(pollConfig, "pollConfig");
            if (i > 0 && pollConfig.LIZIZ(c1590270rNO2.a) > 0) {
                iLIZIZ = C1590170rNE.LIZIZ(i, pollList, c1590270rNO2);
            } else {
                iLIZIZ = 0;
            }
            i -= iLIZIZ;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1590160rND(PSMessageAction actionType, C1590300rNR pollConfig, List<? extends InterfaceC1590150rNC> listeners, int i) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(pollConfig, "pollConfig");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.LIZ = actionType;
        this.LIZIZ = pollConfig;
        this.LIZJ = listeners;
        this.LIZLLL = i;
        C1590270rNO c1590270rNO = new C1590270rNO(this, PSMessagePriority.HIGH, new ArrayDeque(), pollConfig.LIZJ);
        this.LJ = c1590270rNO;
        C1590270rNO c1590270rNO2 = new C1590270rNO(this, PSMessagePriority.NORMAL, new ArrayDeque(), pollConfig.LIZJ);
        this.LJFF = c1590270rNO2;
        C1590270rNO c1590270rNO3 = new C1590270rNO(this, PSMessagePriority.LOW, new ArrayDeque(), pollConfig.LIZJ);
        this.LJI = c1590270rNO3;
        this.LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new C1590270rNO[]{c1590270rNO, c1590270rNO2, c1590270rNO3});
    }
}
