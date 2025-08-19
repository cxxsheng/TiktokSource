package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.legoImp.task.allProcessTask.SniperReportTask;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final /* synthetic */ class C1017630cTm implements InterfaceC1017640cTn {
    public final /* synthetic */ SniperReportTask LIZ;

    public final void LIZ(File file, File file2) {
        SniperReportTask sniperReportTask = this.LIZ;
        sniperReportTask.getClass();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String gitSHA = appContextManager.getGitSHA();
        int i = 1;
        if (TextUtils.isEmpty(gitSHA)) {
            try {
                String releaseBuild = appContextManager.getReleaseBuild();
                if (releaseBuild.length() > 0) {
                    String strSubstring = releaseBuild.substring(0, Math.min(7, releaseBuild.length()));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    gitSHA = strSubstring;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.all4.sni", "rdtappl", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            gitSHA = gitSHA.substring(0, Math.min(7, gitSHA.length()));
            Intrinsics.checkNotNullExpressionValue(gitSHA, "substring(...)");
        }
        if (!TextUtils.isEmpty(gitSHA)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("commit_sha", gitSHA);
            eventMapBuilderNewBuilder.appendParam("early_bitmap_str", SniperReportTask.LIZ(file));
            eventMapBuilderNewBuilder.appendParam("late_bitmap_str", SniperReportTask.LIZ(file2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("perf_sniper_resources_usage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.legoImp.task.allProcessTask.SniperReportTask", "com.ss.android.ugc.aweme.legoImp.task.allProcessTask.SniperReportTask", "reportDataToAppLog", "(Ljava/io/File;Ljava/io/File;)V", "0");
            sniperReportTask.LIZJ().storeLong("sniper_upload_time", System.currentTimeMillis());
            int i2 = sniperReportTask.LIZJ().getInt("upload_interval_day", 0);
            if (i2 != 0 && (i = i2 << 1) > 16) {
                i = 16;
            }
            sniperReportTask.LIZJ().storeInt("upload_interval_day", i);
        }
    }
}
