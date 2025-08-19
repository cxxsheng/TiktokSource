package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.imcontacts.IMContactAdaptDataLayer;
import com.ss.android.ugc.aweme.im.sdk.setting.ImQueryAllUsersLimitSettings;
import com.ss.android.ugc.aweme.im.service.contact.model.FollowContactReadParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FS5, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FS5 {
    public static final C0FS5 LIZ = new C0FS5();

    public static List LIZJ(String source, List followCondition, List list) {
        boolean zLIZIZ;
        List<IMUser> listEmptyList;
        List listEmptyList2 = list;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(followCondition, "followCondition");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            FollowContactReadParam followContactReadParam = new FollowContactReadParam(source, followCondition, listEmptyList2, null, ((Number) ImQueryAllUsersLimitSettings.LIZ.getValue()).intValue(), 0, false, true, 8);
            iMContactAdaptDataLayer.getClass();
            C380880Epn c380880EpnLJIIJJI = IMContactAdaptDataLayer.LJIIJJI(followContactReadParam);
            zLIZIZ = c380880EpnLJIIJJI.LIZIZ();
            try {
                listEmptyList = C0FS6.LIZIZ(c380880EpnLJIIJJI);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.da.UCIMUserDao", "qbsorweianduid1", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UCIMUserDao.queryBySortWeightAndUids error. source: ");
                    sb.append(source);
                    C0FS6.LJ(StringBuilderCache.release(sb), th);
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    return listEmptyList;
                } finally {
                    int i = 0;
                    C1848800y6N.LLIIIJ(zLIZIZ, source, UserRequestParam.Scene.DB, "db", C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis, i, i);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            zLIZIZ = false;
        }
        return listEmptyList;
    }

    public static List LIZ(int i, int i2, String source, List followCondition, boolean z, List list) {
        boolean zLIZIZ;
        List<IMUser> listEmptyList;
        List listEmptyList2 = list;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(followCondition, "followCondition");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IMContactAdaptDataLayer iMContactAdaptDataLayer = IMContactAdaptDataLayer.LIZ;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
            }
            FollowContactReadParam followContactReadParam = new FollowContactReadParam(source, followCondition, null, listEmptyList2, i, i2, z, z, 4);
            iMContactAdaptDataLayer.getClass();
            C380880Epn c380880EpnLJIIJJI = IMContactAdaptDataLayer.LJIIJJI(followContactReadParam);
            zLIZIZ = c380880EpnLJIIJJI.LIZIZ();
            try {
                listEmptyList = C0FS6.LIZIZ(c380880EpnLJIIJJI);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sto1.da.UCIMUserDao", "finwcon18", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UCIMUserDao.findWithCondition error. source: ");
                    sb.append(source);
                    C0FS6.LJ(StringBuilderCache.release(sb), th);
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    return listEmptyList;
                } finally {
                    int i3 = 0;
                    C1848800y6N.LLIIIJ(zLIZIZ, source, UserRequestParam.Scene.DB, "db", C568800MCl.LJFF(), System.currentTimeMillis() - jCurrentTimeMillis, i3, i3);
                }
            }
        } catch (Throwable th2) {
            th = th2;
            zLIZIZ = false;
        }
        return listEmptyList;
    }
}
