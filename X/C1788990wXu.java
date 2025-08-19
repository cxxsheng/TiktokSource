package X;

import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0wXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788990wXu {
    public static InterfaceC1789650wYy LIZ(ColorRingScene colorRingScene) {
        Object next;
        Iterator<T> it = C1853140yDN.LJFF.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (CollectionsKt___CollectionsKt.contains(((InterfaceC1789650wYy) next).LIZJ(), colorRingScene)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (InterfaceC1789650wYy) next;
    }
}
