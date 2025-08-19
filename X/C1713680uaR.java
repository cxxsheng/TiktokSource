package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uaR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713680uaR extends AbstractC1714170ubE<C1713660uaP> {
    @Override // X.AbstractC1714550ubq
    public final boolean LJIIIZ() {
        if (LJII().LIZIZ != 6 && LJII().LIZIZ != 3) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1714550ubq
    public final C1713620uaL<C1713660uaP> LJIIJ() {
        for (Message message : LJII().LIZ) {
            Message messageLJJIL = null;
            for (Map.Entry<String, CellInteract> entry : LJI().b.entrySet()) {
                if (Intrinsics.areEqual(entry.getValue().LJJIL().getUniqueId(), message.getUniqueId())) {
                    messageLJJIL = entry.getValue().LJJIL();
                }
            }
            if (messageLJJIL != null) {
                IMLog2.LIZ(IMModuleTag.REFRESH, "UpdateMessageModelStep, delete cache", null);
                LJI().b.remove(messageLJJIL.getUniqueId());
            }
        }
        return new C1713620uaL<>(null, false, 3);
    }
}
