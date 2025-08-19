package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gi9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427100Gi9 {
    public static final File LIZIZ(AwemeDraft awemeDraft) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LJFF);
        sb.append("draft");
        sb.append(File.separator);
        sb.append(awemeDraft.LJJIII());
        return new File(StringBuilderCache.release(sb));
    }

    public static final Boolean LIZJ(File file) {
        boolean z;
        try {
            long jLastModified = file.lastModified();
            if (jLastModified > 0 && System.currentTimeMillis() - jLastModified < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.cle.dra51", "islasmod10tilestha1", "java/lang/Exception", ProfileManager.VERSION);
            DraftMonitorLog.LIZIZ(O.C("[isLastModifiedTimeLessThan5min] error msg: ", e.getMessage()));
            return null;
        }
    }

    public static final boolean LIZLLL(AwemeDraft awemeDraft) {
        long millis;
        long longValue = SettingsManager.getInstance().getLongValue("enabld_adjust_clean_draft_cache_freq", 0L);
        if (longValue > 0) {
            millis = TimeUnit.HOURS.toMillis(longValue);
        } else {
            millis = TimeUnit.DAYS.toMillis(3L);
        }
        if (awemeDraft.LJJJJI() != null) {
            if ((awemeDraft.LJLJLLL() == 41 || ((awemeDraft.LJLJLLL() == 51 && !DraftServiceOld.LIZ.LJIIZILJ(awemeDraft.LJJIII())) || awemeDraft.LJLJLLL() == 52 || awemeDraft.LJLJLLL() == 56 || awemeDraft.LJLJLLL() == 55)) && awemeDraft.LIZLLL() > 0 && System.currentTimeMillis() - awemeDraft.LIZLLL() > millis) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZ(File file, List<String> creationIdList, List<String> whiteList) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(creationIdList, "creationIdList");
        Intrinsics.checkNotNullParameter(whiteList, "whiteList");
        if (file.exists() && file.isDirectory() && file.getName().length() == 36 && !creationIdList.contains(file.getName()) && !whiteList.contains(file.getName()) && !Intrinsics.areEqual(file.getName(), KevaSpAopHook.getSharedPreferences(C2268221DjV.LIZIZ(), "publish", 0).getString("creation_id", ""))) {
            return true;
        }
        return false;
    }
}
