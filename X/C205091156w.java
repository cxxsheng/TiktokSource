package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.156w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205091156w {
    @JvmStatic
    public static int LIZIZ(NoticeCount noticeCount, Set set) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        if (noticeCount.getShowType() == 2) {
            if (set == null) {
                set = PlatformAbility.LIZIZ.getSocialNotice().LJIJ();
            }
            if (!set.contains(Integer.valueOf(noticeCount.getGroup()))) {
                return Math.max(noticeCount.getCount() - noticeCount.getDotCount(), 0);
            }
        }
        return noticeCount.getCount();
    }

    @JvmStatic
    public static int LIZ(NoticeCount noticeCount, Set set) {
        IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin;
        InterfaceC20461314vA noticeService;
        long jLongValue;
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        if (noticeCount.getShowType() == 2) {
            if (set == null) {
                set = PlatformAbility.LIZIZ.getSocialNotice().LJIJ();
            }
            if (!set.contains(Integer.valueOf(noticeCount.getGroup())) && (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false)) != null && (noticeService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getNoticeService()) != null) {
                Long latestTime = noticeCount.getLatestTime();
                if (latestTime != null) {
                    jLongValue = latestTime.longValue();
                } else {
                    jLongValue = 0;
                }
                if (noticeService.LJFF(jLongValue)) {
                    IMLog2.LJIIJ(IMModuleTag.UNREAD, "NoticeRedPointProcessor_getNewShowType", MapsKt__MapsKt.mapOf(TuplesKt.to("group", Integer.valueOf(noticeCount.getGroup())), TuplesKt.to("count", Integer.valueOf(noticeCount.getCount())), TuplesKt.to("latestTime", noticeCount.getLatestTime())));
                    return 1;
                }
            }
        }
        return noticeCount.getShowType();
    }
}
