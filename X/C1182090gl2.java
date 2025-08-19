package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.commodity.helper.RealTimeRankPitayaHelper;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182090gl2 {
    @JvmStatic
    public static C1222910hos LIZIZ() {
        int iIntValue;
        Integer numPeekLast = C1222910hos.LJII.peekLast();
        if (numPeekLast != null) {
            iIntValue = numPeekLast.intValue();
        } else {
            iIntValue = 0;
        }
        return (C1222910hos) ((LinkedHashMap) C1222910hos.LJI).get(Integer.valueOf(iIntValue));
    }

    @JvmStatic
    public static void LIZ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        C1222910hos.LJI.put(Integer.valueOf(fragment.hashCode()), new C1222910hos());
        C1222910hos.LJII.addLast(Integer.valueOf(fragment.hashCode()));
    }

    @JvmStatic
    public static void LIZJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        C1222910hos c1222910hosRemove = C1222910hos.LJI.remove(Integer.valueOf(fragment.hashCode()));
        if (c1222910hosRemove != null) {
            c1222910hosRemove.LIZIZ = false;
            c1222910hosRemove.LIZJ = 0;
            c1222910hosRemove.LIZLLL = 0;
            c1222910hosRemove.LJ.clear();
            c1222910hosRemove.LJFF.clear();
            RealTimeRankPitayaHelper.LIZIZ("leave_search");
        }
        LinkedList<Integer> linkedList = C1222910hos.LJII;
        Integer numPeekLast = linkedList.peekLast();
        int iHashCode = fragment.hashCode();
        if (numPeekLast != null && numPeekLast.intValue() == iHashCode) {
            linkedList.pollLast();
        }
    }
}
