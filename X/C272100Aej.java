package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.LiveRoomListDataSource;
import com.bytedance.common.utility.Lists;
import java.util.ArrayList;

/* renamed from: X.0Aej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272100Aej {
    public static void LIZ(C271670Ae2 c271670Ae2, long... jArr) {
        ArrayList arrayList = new ArrayList();
        for (long j : jArr) {
            Room room = C273650AhE.LIZ.LIZ.get(j);
            if (room != null) {
                arrayList.add(room);
            }
        }
        if (Lists.isEmpty(arrayList)) {
            return;
        }
        c271670Ae2.LIZJ.LJIJJ(arrayList);
        LiveRoomListDataSource.LIZIZ.LIZ = c271670Ae2.LIZJ;
    }
}
