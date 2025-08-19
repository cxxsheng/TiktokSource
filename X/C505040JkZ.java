package X;

import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505040JkZ {
    public List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public Set<String> LIZIZ = SetsKt__SetsKt.emptySet();
    public Set<String> LIZJ = SetsKt__SetsKt.emptySet();

    public static void LIZ(List list, List list2, Set set, int i) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (Intrinsics.areEqual(((IMSessionInteract) next).LJIJI().getConversationId(), obj)) {
                        if (next != null) {
                            arrayList.add(next);
                        }
                    }
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IMSessionInteract iMSessionInteract = (IMSessionInteract) it2.next();
            if (set.contains(iMSessionInteract.LJIJI().getConversationId())) {
                FastMediaState fastMediaStateLJI = iMSessionInteract.LJIJJ().LJI();
                if (fastMediaStateLJI != null) {
                    fastMediaStateLJI.LJ = true;
                }
            } else if (set.size() < i) {
                String conversationId = iMSessionInteract.LJIJI().getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                set.add(conversationId);
                FastMediaState fastMediaStateLJI2 = iMSessionInteract.LJIJJ().LJI();
                if (fastMediaStateLJI2 != null) {
                    fastMediaStateLJI2.LJ = true;
                }
            } else {
                FastMediaState fastMediaStateLJI3 = iMSessionInteract.LJIJJ().LJI();
                if (fastMediaStateLJI3 != null) {
                    fastMediaStateLJI3.LJ = false;
                }
            }
        }
    }
}
