package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141X, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C141X {
    public static int LIZ(List roomList) {
        String idStr;
        Room roomLIZJ;
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = roomList.iterator();
        while (it.hasNext()) {
            C141Y c141y = (C141Y) it.next();
            if (c141y.LIZ == 1) {
                C939740aS9 c939740aS9 = c141y.LIZIZ;
                if (c939740aS9 != null && (roomLIZJ = c939740aS9.LIZJ()) != null) {
                    idStr = roomLIZJ.getIdStr();
                } else {
                    idStr = null;
                }
                linkedHashSet.add(idStr);
            }
        }
        return linkedHashSet.size();
    }

    public static boolean LIZIZ(List roomList) {
        C141Y c141y;
        SkylightUnreadResp skylightUnreadResp;
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : roomList) {
            if (((C141Y) obj).LIZIZ()) {
                arrayList.add(obj);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList == null || (c141y = (C141Y) arrayList.get(0)) == null || (skylightUnreadResp = c141y.LIZJ) == null) {
            return false;
        }
        return skylightUnreadResp.LJJZ();
    }
}
