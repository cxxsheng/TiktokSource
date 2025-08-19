package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.commodity.mob.ECSearchSrpStatusMonitor;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Z5C, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z5C {
    public static final LinkedList<C0Z5B> LIZ = new LinkedList<>();

    public static C0Z5B LIZ() {
        LinkedList<C0Z5B> linkedList = LIZ;
        if (linkedList.isEmpty()) {
            return null;
        }
        return (C0Z5B) CollectionsKt___CollectionsKt.lastOrNull((List) linkedList);
    }

    public static void LIZIZ(boolean z) {
        C0Z5B c0z5b;
        String str;
        LinkedList<C0Z5B> linkedList = LIZ;
        if (!linkedList.isEmpty() && (c0z5b = (C0Z5B) CollectionsKt__MutableCollectionsKt.removeLastOrNull(linkedList)) != null) {
            ECSearchSrpStatusMonitor eCSearchSrpStatusMonitor = new ECSearchSrpStatusMonitor();
            boolean z2 = c0z5b.LJI;
            String str2 = ProfileManager.VERSION;
            if (!z2) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eCSearchSrpStatusMonitor.LJJI("is_saas", str);
            eCSearchSrpStatusMonitor.LJJI("saas_page_type", String.valueOf(c0z5b.LJII));
            eCSearchSrpStatusMonitor.LJJI("srp_status", String.valueOf(c0z5b.LIZLLL));
            if (!z) {
                str2 = "0";
            }
            eCSearchSrpStatusMonitor.LJJI("is_in_srp", str2);
            eCSearchSrpStatusMonitor.LJJLL(c0z5b.LJ);
            eCSearchSrpStatusMonitor.LJJIJIIJI(c0z5b.LIZJ);
            eCSearchSrpStatusMonitor.LJJI("search_source", c0z5b.LIZIZ);
            eCSearchSrpStatusMonitor.LJJZ(c0z5b.LJFF);
            eCSearchSrpStatusMonitor.LJJJLIIL(System.currentTimeMillis() - c0z5b.LIZ);
            eCSearchSrpStatusMonitor.post();
        }
    }
}
