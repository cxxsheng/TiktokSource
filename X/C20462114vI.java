package X;

import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20462114vI {
    public static boolean LIZ(C157B countMessage) {
        Intrinsics.checkNotNullParameter(countMessage, "countMessage");
        List<C20461914vG> list = countMessage.LJIL;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C20461914vG) obj).LJIIJ()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List<Integer> listLIZLLL = ((C20461914vG) it.next()).LIZLLL();
                if (listLIZLLL == null || listLIZLLL.size() != 1) {
                    return false;
                }
                InterfaceC20461314vA noticeService = IMInternalProxy.get().getNoticeService();
                String strLJJJLL = AbstractC1867550yac.LJJJLL(listLIZLLL.get(0).intValue());
                Intrinsics.checkNotNullExpressionValue(strLJJJLL, "generateSessionId(...)");
                AbstractC1861480yQp abstractC1861480yQpLJ = noticeService.LJ(strLJJJLL);
                if (abstractC1861480yQpLJ == null || !(abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
                    return false;
                }
            }
        }
        return true;
    }
}
