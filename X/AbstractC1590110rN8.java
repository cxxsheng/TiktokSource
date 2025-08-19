package X;

import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenIndividualPriorityState;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rN8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1590110rN8 implements InterfaceC1589700rMT {
    public final List<InterfaceC1590150rNC> LIZ;
    public final List<InterfaceC1590150rNC> LIZIZ;

    @Override // X.InterfaceC1589700rMT
    public void LIZLLL(PublicScreenIndividualPriorityState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.InterfaceC1589700rMT
    public void onLoad() {
    }

    public AbstractC1590110rN8() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = arrayList;
    }

    public static boolean LJIILJJIL(AbstractC1587520rIx message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C1591610rPY.LIZ()) {
            return false;
        }
        if (message instanceof C1588430rKQ) {
            return ((C1588430rKQ) message).LJJIJIIJI.LIZ;
        }
        return message.LIZIZ.isFromFirstRequest();
    }

    public final void LJIILL(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator<InterfaceC1590150rNC> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(message);
        }
    }

    public final void LJIILLIIL(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator<InterfaceC1590150rNC> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(message, 2);
        }
    }

    public final void LJIIZILJ(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1590150rNC) it.next()).LIZIZ();
        }
    }

    public static boolean LJIILIIL(AbstractC1587520rIx message) {
        IPublicScreenMessage iPublicScreenMessage;
        IPublicAreaCommon orInitPublicAreaCommon;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(message, "message");
        T t2 = message.LIZIZ;
        if (t2 instanceof IPublicScreenMessage) {
            iPublicScreenMessage = (IPublicScreenMessage) t2;
        } else {
            iPublicScreenMessage = null;
        }
        if (iPublicScreenMessage == null || (orInitPublicAreaCommon = iPublicScreenMessage.getOrInitPublicAreaCommon()) == null) {
            return false;
        }
        if (!orInitPublicAreaCommon.isFirstFetchBatchMsg() && !orInitPublicAreaCommon.isFirstFetchPartialBatchMsg()) {
            z = false;
        } else {
            z = true;
        }
        if (orInitPublicAreaCommon.isFirstAggregateHistoryMessage() && C1591610rPY.LIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = !orInitPublicAreaCommon.isFirstAggregateHistoryMessage();
        if (!z) {
            return false;
        }
        if (!z2 && !z3) {
            return false;
        }
        return true;
    }
}
