package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notification.ab.SideBarNoticeContentSizeSettings;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.156y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205093156y {
    public static final List<C205079156k> LIZ;
    public static Long LIZIZ;
    public static Long LIZJ;

    static {
        C205079156k c205079156k = new C205079156k();
        c205079156k.LIZJ(AnonymousClass0356.LIZIZ);
        c205079156k.LIZIZ(((Number) SideBarNoticeContentSizeSettings.LIZ.getValue()).intValue());
        LIZ = CollectionsKt__CollectionsJVMKt.listOf(c205079156k);
    }

    public static Long LIZ() {
        if (LIZJ == null) {
            Keva keva = C205094156z.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1857550yKU.LIZIZ());
            sb.append("_key_notice_last_clear_outer_sidebar_dot_time");
            if (keva.getLong(StringBuilderCache.release(sb), 0L) != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1857550yKU.LIZIZ());
                sb2.append("_key_notice_last_clear_outer_sidebar_dot_time");
                LIZJ = Long.valueOf(keva.getLong(StringBuilderCache.release(sb2), 0L));
            }
        }
        return LIZJ;
    }

    public static Pair LIZIZ() {
        long jLongValue;
        long jLongValue2;
        int iLIZIZ;
        long jLongValue3;
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        List<NoticeCount> list = (List) ((LinkedHashMap) AnonymousClass1584.LIZIZ).get(ProfileManager.VERSION);
        if (list == null) {
            IMLog.i("sidebar notice entrance has no count info, not show dot and num");
            return new Pair(0, 0);
        }
        long jLongValue4 = 0;
        int iLIZIZ2 = 0;
        int i = 0;
        long j = 0;
        for (NoticeCount noticeCount : list) {
            if (noticeCount.getShowScope() == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sidebar notice entrance ");
                sb.append(noticeCount.getGroup());
                sb.append(" dot cannot show");
                IMLog.i(StringBuilderCache.release(sb));
            } else {
                if (LIZJ(noticeCount) == 2) {
                    iLIZIZ2 += C205091156w.LIZIZ(noticeCount, null);
                } else {
                    Long lLIZ = LIZ();
                    if (lLIZ != null) {
                        jLongValue = lLIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    Long latestTime = noticeCount.getLatestTime();
                    if (latestTime != null) {
                        jLongValue2 = latestTime.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    if (jLongValue < jLongValue2) {
                        iLIZIZ = C205091156w.LIZIZ(noticeCount, null);
                    } else {
                        iLIZIZ = 0;
                    }
                    i += iLIZIZ;
                }
                Long latestTime2 = noticeCount.getLatestTime();
                if (latestTime2 != null) {
                    jLongValue3 = latestTime2.longValue();
                } else {
                    jLongValue3 = 0;
                }
                if (jLongValue3 > j) {
                    j = jLongValue3;
                }
            }
        }
        if (iLIZIZ2 > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sidebar notice entrance show num ");
            sb2.append(iLIZIZ2);
            IMLog.i(StringBuilderCache.release(sb2));
            return new Pair(2, Integer.valueOf(iLIZIZ2));
        }
        if (i == 0) {
            LIZJ = Long.valueOf(j);
            Keva keva = C205094156z.LIZ;
            Long l = LIZJ;
            Intrinsics.checkNotNull(l);
            long jLongValue5 = l.longValue();
            Keva keva2 = C205094156z.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C1857550yKU.LIZIZ());
            sb3.append("_key_notice_last_clear_outer_sidebar_dot_time");
            keva2.storeLong(StringBuilderCache.release(sb3), jLongValue5);
            IMLog.i("sidebar notice entrance dot has cleared, no dot");
            return new Pair(0, 0);
        }
        Long lLIZ2 = LIZ();
        if (lLIZ2 != null) {
            jLongValue4 = lLIZ2.longValue();
        }
        if (j > jLongValue4) {
            IMLog.i("sidebar notice entrance show dot");
            return new Pair(1, Integer.valueOf(i));
        }
        IMLog.i("sidebar notice entrance no dot and number");
        return new Pair(0, 0);
    }

    @JvmStatic
    public static final int LIZJ(NoticeCount noticeCount) {
        IIMInternalService iIMInternalService;
        InterfaceC20461314vA noticeService;
        long jLongValue;
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        if (noticeCount.getShowType() == 2 && (iIMInternalService = IMInternalProxy.get()) != null && (noticeService = iIMInternalService.getNoticeService()) != null) {
            Long latestTime = noticeCount.getLatestTime();
            if (latestTime != null) {
                jLongValue = latestTime.longValue();
            } else {
                jLongValue = 0;
            }
            if (noticeService.LJFF(jLongValue)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("demoteSession: group = ");
                sb.append(noticeCount.getGroup());
                sb.append(", count=");
                sb.append(noticeCount.getCount());
                sb.append(", latestTime = ");
                sb.append(noticeCount.getLatestTime());
                IMLog.i("NoticeRedPointProcessor", StringBuilderCache.release(sb));
                return 1;
            }
        }
        return noticeCount.getShowType();
    }
}
