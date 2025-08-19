package X;

import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.157R, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C157R {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(int i) {
        if (i != 11) {
            if (i != 422) {
                return NoticeManager.LJIIIIZZ(i);
            }
            return AnonymousClass1569.LIZ().getSecond().booleanValue();
        }
        if (!NoticeManager.LJIIIIZZ(i) || !NoticeManager.LJIIIIZZ(998)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final int LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        RedPointManager redPointManager = RedPointManager.y;
        redPointManager.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!C1867430yaQ.LIZ()) {
            int iLIZJ = redPointManager.l.LIZJ();
            HashMap map = new HashMap();
            map.put("from", from);
            map.put("count", Integer.valueOf(iLIZJ));
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "RedPointManager_getNoticeUnReadCount", map);
            C970270bFO.LIZ(redPointManager.r, System.currentTimeMillis() - jCurrentTimeMillis, from);
            return iLIZJ;
        }
        C970270bFO.LIZ(redPointManager.r, System.currentTimeMillis() - jCurrentTimeMillis, from);
        return redPointManager.r;
    }
}
