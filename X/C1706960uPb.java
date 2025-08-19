package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706960uPb {
    public static final boolean LIZ(List<CellInteract> list, Message message) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<CellInteract> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().b.LIZ, message)) {
                return true;
            }
        }
        return false;
    }
}
