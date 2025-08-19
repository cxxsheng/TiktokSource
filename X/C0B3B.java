package X;

import android.text.TextUtils;
import androidx.drawerlayout.widget.DrawerLayout;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B3B, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3B {
    public static List<DrawerLayout.DrawerListener> LIZ;
    public static final List<String> LIZIZ = new ArrayList(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "push", "drawer_follow", "moment", "homepage_moment", "drawer_moment", "homepage_follow_ecom", "homepage_ecom_follow"}));
    public static final List<String> LIZJ = new ArrayList(Arrays.asList("homepage_fresh", "drawer_city", "city", "drawer_fresh"));
    public static final List<String> LIZLLL = new ArrayList(Arrays.asList("goods", "drawer_goods"));

    @JvmStatic
    public static final boolean LJFF() {
        C0B36 liveOntologyRecord;
        C0B36 liveOntologyRecord2;
        String enterMethod;
        C0B36 liveOntologyRecord3;
        RoomContext roomContextLIZLLL;
        C04YG c04yg = RoomContext.R9;
        String enterFromMerge = null;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && roomContextLIZLLL2.LLFZ() && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && roomContextLIZLLL.Tn1()) {
            return false;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (liveOntologyRecord3 = liveService.getLiveOntologyRecord()) != null) {
            enterFromMerge = liveOntologyRecord3.getEnterFromMerge();
        }
        String str = "";
        if (enterFromMerge == null) {
            enterFromMerge = "";
        }
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && (liveOntologyRecord2 = liveService2.getLiveOntologyRecord()) != null && (enterMethod = liveOntologyRecord2.getEnterMethod()) != null) {
            str = enterMethod;
        }
        List<? extends String> value = C0B3C.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zLIZIZ = C274900AjF.LIZIZ(enterFromMerge, str, value);
        if (((IHostFeed) ServiceManager.LJIIJ(IHostFeed.class)).shouldDrawerMultiTab()) {
            ILiveService liveService3 = TTLiveService.getLiveService();
            if ((liveService3 != null && (liveOntologyRecord = liveService3.getLiveOntologyRecord()) != null && liveOntologyRecord.LJIIL()) || zLIZIZ || ((Intrinsics.areEqual("live_merge", enterFromMerge) && Intrinsics.areEqual("live_cover", str)) || TextUtils.equals("discover_page", enterFromMerge))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ(C04KO c04ko) {
        if (c04ko != null) {
            if (LIZ == null) {
                LIZ = new ArrayList();
            }
            List<DrawerLayout.DrawerListener> list = LIZ;
            if (list != null) {
                ((ArrayList) list).add(c04ko);
            }
        }
    }

    public static boolean LIZLLL(String str) {
        if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(LIZJ, str)) {
            return true;
        }
        return false;
    }

    public static boolean LJ(String str) {
        if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(LIZIZ, str)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(Room room, DataCenter dataCenter) {
        Integer value;
        if (dataCenter == null || room == null || room.isMediaRoom() || !LJFF() || ((value = C0B3F.LIZ.getValue()) != null && value.intValue() == 0)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LIZJ(String str, String str2) {
        if (LJ(str)) {
            return "更多关注";
        }
        if (LIZLLL(str)) {
            return "更多同城";
        }
        if (!TextUtils.isEmpty(str) && CollectionsKt___CollectionsKt.contains(LIZLLL, str)) {
            return "卖货直播";
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f11b186);
    }
}
