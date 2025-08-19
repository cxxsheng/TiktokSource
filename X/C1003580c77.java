package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.bytesync.monitor.rarrivemonitor.UserArriveInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003580c77 {
    public static final Keva LIZJ = Keva.getRepo("offline_user_arrive_repo");
    public final String LIZ;
    public volatile boolean LIZIZ;

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_of_");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final UserArriveInfo LIZJ() {
        String string = LIZJ.getString(LIZIZ(), "");
        if (string == null) {
            return null;
        }
        try {
            return (UserArriveInfo) GsonUtil.fromJson(string, UserArriveInfo.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.byt3.mon.rar.off30", "gcapoii", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("OfflineUserArrivePr", O.C("parse cache json fail: ", e.getMessage()));
            return null;
        }
    }

    public C1003580c77(String mKey) {
        Intrinsics.checkNotNullParameter(mKey, "mKey");
        this.LIZ = mKey;
    }

    public final void LIZ(long j, long j2, String str) {
        long j3;
        if (System.currentTimeMillis() > j2) {
            j3 = 0;
        } else {
            j3 = j;
        }
        LIZJ.storeString(LIZIZ(), GsonUtil.toJson(new UserArriveInfo(str, Long.valueOf(j), j, Long.valueOf(j3), Long.valueOf(j2), 1)));
        this.LIZIZ = false;
    }
}
