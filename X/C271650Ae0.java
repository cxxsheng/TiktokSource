package X;

import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ae0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271650Ae0 {
    public static void LIZJ() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_draw_load_to_bottom", new C274780Aj3(), new RemoveStagingFlagLog(), Room.class);
    }

    public static void LIZ(C271670Ae2 c271670Ae2, String showType, boolean z) {
        int count;
        int currentItem;
        long jLIZJ;
        C277150Ams c277150Ams = c271670Ae2.LJII;
        if (c277150Ams != null) {
            count = c277150Ams.getCount();
        } else {
            count = 0;
        }
        LiveVerticalViewPager liveVerticalViewPager = c271670Ae2.LJ;
        if (liveVerticalViewPager != null) {
            currentItem = liveVerticalViewPager.getCurrentItem();
        } else {
            currentItem = -1;
        }
        C277840Anz c277840Anz = C277830Any.LIZ;
        Intrinsics.checkNotNullParameter(showType, "showType");
        C277830Any.LIZJ = showType;
        InterfaceC272740Afl interfaceC272740Afl = c271670Ae2.LIZJ;
        if ((interfaceC272740Afl instanceof ILiveRoomPersonalizedBackup) && ((ILiveRoomPersonalizedBackup) interfaceC272740Afl).getPersonalizedContext() != null) {
            jLIZJ = ((ILiveRoomPersonalizedBackup) c271670Ae2.LIZJ).getPersonalizedContext().LIZJ();
        } else {
            jLIZJ = -1;
        }
        C277830Any.LJIIJJI(count, jLIZJ, showType, currentItem, z, c271670Ae2.LJIIJJI);
        int i = C1155604Xf.LIZ;
    }

    public static void LIZIZ(C1161304Zk c1161304Zk, C271670Ae2 c271670Ae2, boolean z, boolean z2) {
        String str = "end";
        if (C272560AfT.LIZJ(c1161304Zk.LJ, c1161304Zk.LJFF, z)) {
            AbstractC272200Aet abstractC272200Aet = c271670Ae2.LIZJ;
            if (abstractC272200Aet == null || abstractC272200Aet.LJJIFFI() == null || c271670Ae2.LIZJ.LJJIFFI().hasMore) {
                str = "more";
            }
            LIZ(c271670Ae2, str, z2);
            return;
        }
        LIZ(c271670Ae2, "end", z2);
    }
}
