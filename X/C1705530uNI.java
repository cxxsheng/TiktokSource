package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.readedpage.ReadStateSyncDelegate;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705530uNI extends ViewModel implements InterfaceC1714450ubg {
    public static final /* synthetic */ int c = 0;
    public AdapterController<Message> a;
    public Message b;

    @Override // X.InterfaceC1714450ubg
    public final /* synthetic */ void QZ0() {
    }

    @Override // X.InterfaceC1714450ubg
    public final /* synthetic */ void nP() {
    }

    public final void Yk1(Message message) {
        if (message == null) {
            return;
        }
        AdapterController<Message> adapterController = this.a;
        AdapterController<Message> adapterController2 = null;
        if (adapterController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterController");
            adapterController = null;
        }
        int iLJIJJ = adapterController.LJIJJ(message, AdapterController.TypeEnum.IN_MEMORY);
        if (iLJIJJ < 0) {
            return;
        }
        AdapterController<Message> adapterController3 = this.a;
        if (adapterController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterController");
            adapterController3 = null;
        }
        int iLIZJ = adapterController3.LIZJ(iLJIJJ);
        if (iLIZJ < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("message not found in adapterController at position:");
            sb.append(iLJIJJ);
            C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
            return;
        }
        AdapterController<Message> adapterController4 = this.a;
        if (adapterController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapterController");
        } else {
            adapterController2 = adapterController4;
        }
        adapterController2.LJIIJJI(iLIZJ, "IMAiChatViewModel");
    }

    @Override // X.InterfaceC1714450ubg
    public final void p1(List<Message> list) {
        String uuid;
        Object next;
        String uuid2;
        String uuid3;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                uuid = null;
                if (it.hasNext()) {
                    next = it.next();
                    Message message = (Message) next;
                    if (!ArraysKt___ArraysKt.contains(ReadStateSyncDelegate.w, Integer.valueOf(message.getMsgType())) && !C1706850uPQ.LJ(message)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Message message2 = (Message) next;
            if (message2 == null || !C1729600v07.LJJIIJ(message2)) {
                message2 = null;
            }
            StringBuilder sb = new StringBuilder("new:");
            if (message2 != null) {
                uuid2 = message2.getUuid();
            } else {
                uuid2 = null;
            }
            sb.append(uuid2);
            sb.append(" msgList.size=");
            sb.append(list.size());
            IMLog.LIZ(sb.toString());
            Message message3 = this.b;
            if (message3 != null && message2 != null && Intrinsics.areEqual(message3.getUuid(), message2.getUuid())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("current not change, current:");
                sb2.append(message2.getUuid());
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("current changed, old:");
            if (message2 != null) {
                uuid3 = message2.getUuid();
            } else {
                uuid3 = null;
            }
            sb3.append(uuid3);
            sb3.append(" new:");
            if (message2 != null) {
                uuid = message2.getUuid();
            }
            sb3.append(uuid);
            IMLog.i(StringBuilderCache.release(sb3));
            this.b = message2;
            Yk1(message3);
            Yk1(message2);
        }
    }
}
