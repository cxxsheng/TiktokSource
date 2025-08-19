package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15eL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20611815eL {
    public static final Keva LIZ = Keva.getRepo("main_page_left_corner");

    @JvmStatic
    public static final boolean LIZJ() {
        C20611915eM.LIZ.getClass();
        if (C20611915eM.LIZIZ != null && LIZ.getBoolean("is_main_page_corner_view_attached", false)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        String strLIZIZ;
        C20611915eM.LIZ.getClass();
        C19511811Fh c19511811Fh = C20611915eM.LIZIZ;
        if (c19511811Fh != null && (strLIZIZ = c19511811Fh.LIZIZ()) != null && Intrinsics.areEqual(strLIZIZ, "icon_camera")) {
            return true;
        }
        return false;
    }

    public static Integer LIZIZ() {
        String strLIZIZ;
        C20611915eM.LIZ.getClass();
        C19511811Fh c19511811Fh = C20611915eM.LIZIZ;
        if (c19511811Fh == null || (strLIZIZ = c19511811Fh.LIZIZ()) == null) {
            return null;
        }
        int iHashCode = strLIZIZ.hashCode();
        if (iHashCode != -1390547552) {
            if (iHashCode != -963954261) {
                if (iHashCode != -699077824 || !strLIZIZ.equals("icon_nav_list")) {
                    return null;
                }
                return Integer.valueOf(R.drawable.__res_0x7f081e4b);
            }
            if (!strLIZIZ.equals("icon_camera")) {
                return null;
            }
            return Integer.valueOf(R.drawable.__res_0x7f081db6);
        }
        if (!strLIZIZ.equals("icon_plus")) {
            return null;
        }
        return Integer.valueOf(R.drawable.__res_0x7f081df5);
    }

    public static List LIZ() {
        List<C11FU> listEmptyList;
        C20611915eM.LIZ.getClass();
        C19511811Fh c19511811Fh = C20611915eM.LIZIZ;
        if (c19511811Fh == null || (listEmptyList = c19511811Fh.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (AvOutsideServiceImpl.LIZ().abTestService().abHitCameraScan()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listEmptyList) {
                if (Intrinsics.areEqual(((C19512011Fj) obj).LIZ(), "scan")) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C19512011Fj) it.next()).LIZ = "aweme://studio/create?enter_scan=1&enter_scan_from=plus_entrance&shoot_way=reality";
            }
        }
        ArrayList arrayList2 = new ArrayList();
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        for (C19512011Fj c19512011Fj : listEmptyList) {
            if (Intrinsics.areEqual(c19512011Fj.LIZ(), "start_group")) {
                iIMServiceCreateIIMServicebyMonsterPlugin.getGroupService().LJIILJJIL();
            }
            arrayList2.add(c19512011Fj);
        }
        return arrayList2;
    }
}
