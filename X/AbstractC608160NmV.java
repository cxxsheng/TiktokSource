package X;

import android.graphics.Rect;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC608160NmV {
    public abstract void LIZLLL(List<InterfaceC611420Nrl> list, AbstractC608170NmW abstractC608170NmW, Rect rect);

    public static InterfaceC611420Nrl LIZ(List items) {
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator it = items.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                InterfaceC611420Nrl interfaceC611420Nrl = (InterfaceC611420Nrl) next;
                if (interfaceC611420Nrl.LJLJJLL() == WindowPlayAbleType.VIDEO && interfaceC611420Nrl.isPlaying()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC611420Nrl) next;
    }

    public static InterfaceC611420Nrl LIZIZ(List items) {
        Object next;
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator it = items.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InterfaceC611420Nrl) next).LJLJJLL() == WindowPlayAbleType.VIDEO) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC611420Nrl) next;
    }

    public static InterfaceC611420Nrl LIZJ(Rect area, AbstractC608170NmW mgr) {
        Rect rectLJJLIIIIJ;
        Intrinsics.checkNotNullParameter(area, "area");
        Intrinsics.checkNotNullParameter(mgr, "mgr");
        InterfaceC611420Nrl interfaceC611420NrlLIZIZ = LIZIZ(mgr.LIZ());
        if (interfaceC611420NrlLIZIZ != null && interfaceC611420NrlLIZIZ.isPlaying() && interfaceC611420NrlLIZIZ.LJLJJLL() == WindowPlayAbleType.VIDEO && (rectLJJLIIIIJ = interfaceC611420NrlLIZIZ.LJJLIIIIJ()) != null && rectLJJLIIIIJ.intersect(area)) {
            return interfaceC611420NrlLIZIZ;
        }
        return null;
    }
}
