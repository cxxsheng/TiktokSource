package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFrom;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeUnreadTypeBlackList;
import com.ss.android.ugc.aweme.socialnotice.monitor.NoticeUnreadConsistencyMonitor;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.116d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194880116d {
    public static Integer LIZ;
    public static String LIZIZ;
    public static final ConcurrentHashMap<Integer, C194881116e> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, NoticeUnreadConsistencyMonitor> LIZLLL = new ConcurrentHashMap<>();

    @JvmStatic
    public static final NoticeUnreadConsistencyMonitor LIZ(int i, int i2) {
        NoticeUnreadConsistencyMonitor noticeUnreadConsistencyMonitorPutIfAbsent;
        ConcurrentHashMap<Integer, NoticeUnreadConsistencyMonitor> concurrentHashMap = LIZLLL;
        Integer numValueOf = Integer.valueOf((i * 100) + i2);
        NoticeUnreadConsistencyMonitor noticeUnreadConsistencyMonitor = concurrentHashMap.get(numValueOf);
        if (noticeUnreadConsistencyMonitor == null && (noticeUnreadConsistencyMonitorPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (noticeUnreadConsistencyMonitor = new NoticeUnreadConsistencyMonitor(i, i2)))) != null) {
            noticeUnreadConsistencyMonitor = noticeUnreadConsistencyMonitorPutIfAbsent;
        }
        NoticeUnreadConsistencyMonitor noticeUnreadConsistencyMonitor2 = noticeUnreadConsistencyMonitor;
        Intrinsics.checkNotNull(noticeUnreadConsistencyMonitor2);
        return noticeUnreadConsistencyMonitor2;
    }

    public static void LIZIZ(BaseNotice baseNotice, boolean z, int i) {
        Intrinsics.checkNotNullParameter(baseNotice, "baseNotice");
        int[] iArr = NoticeUnreadTypeBlackList.LIZ;
        int type = baseNotice.getType();
        int[] iArr2 = (int[]) NoticeUnreadTypeBlackList.LIZIZ.getValue();
        boolean z2 = false;
        if (iArr2 != null && ArraysKt___ArraysKt.contains(iArr2, type)) {
            return;
        }
        if (baseNotice.noticeFrom == NoticeFrom.FROM_NET.getFrom() || baseNotice.noticeFrom == NoticeFrom.FROM_PRELOAD.getFrom()) {
            if (baseNotice.hasRead || baseNotice.getLastReadTime() > 0) {
                z2 = true;
            }
            if (z2 != z) {
                SocialLog.LIZ.LIZLLL("Notice_Consis", "onBind: group " + i + " notice " + baseNotice.getNid() + ", noticeHasRead: " + z2 + ", cellHasRead: " + z + ", serverHasRead: " + baseNotice.hasRead + ", clientReadTime: " + baseNotice.getLastReadTime());
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("client_unread_status", SocialExtentionsKt.LIZIZ(Boolean.valueOf(!z)));
            eventMapBuilderNewBuilder.appendParam("server_unread_status", SocialExtentionsKt.LIZIZ(Boolean.valueOf(!z2)));
            eventMapBuilderNewBuilder.appendParam("notice_id", baseNotice.getNid());
            eventMapBuilderNewBuilder.appendParam("group_id", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notice_unread_status_consistency", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeConsistencyMonitorManager", "com.ss.android.ugc.aweme.socialnotice.monitor.NoticeConsistencyMonitorManager", "onBind", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;ZI)V", "0");
        }
    }
}
