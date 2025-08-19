package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.teen.host.utils.TeenPluginManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307760k1j {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ() {
        String str;
        if (ComplianceServiceProvider.teenModeService().hasLogTeenLaunch()) {
            str = "enter_teen_mode";
        } else {
            str = "app_launch";
        }
        String str2 = TeenPluginManager.LIZ;
        String str3 = TeenPluginManager.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("start_type", str3);
        eventMapBuilderNewBuilder.appendParam("launch_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_plugins_download_loop_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobPluginInstallLoopStart", "()V", "0");
    }

    public static void LIZ(String endStatus, long j, ArrayList failReason) {
        String str;
        Intrinsics.checkNotNullParameter(endStatus, "endStatus");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (ComplianceServiceProvider.teenModeService().hasLogTeenLaunch()) {
            str = "enter_teen_mode";
        } else {
            str = "app_launch";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("start_type", "session_start");
        eventMapBuilderNewBuilder.appendParam("launch_from", str);
        eventMapBuilderNewBuilder.appendParam("end_status", endStatus);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("request_cnt", 1);
        eventMapBuilderNewBuilder.appendParam("fail_reason", failReason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_plugins_download_loop_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobPluginInstallLoopEnd", "(Ljava/lang/String;Ljava/lang/String;JILjava/util/ArrayList;)V", "0");
    }

    public static void LIZIZ(String endStatus, long j, ArrayList failReason) {
        String str;
        Intrinsics.checkNotNullParameter(endStatus, "endStatus");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (ComplianceServiceProvider.teenModeService().hasLogTeenLaunch()) {
            str = "enter_teen_mode";
        } else {
            str = "app_launch";
        }
        String str2 = TeenPluginManager.LIZ;
        String str3 = TeenPluginManager.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("start_type", str3);
        eventMapBuilderNewBuilder.appendParam("launch_from", str);
        eventMapBuilderNewBuilder.appendParam("end_status", endStatus);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("request_cnt", 1);
        eventMapBuilderNewBuilder.appendParam("fail_reason", failReason);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_plugins_download_loop_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobPluginInstallLoopEnd", "(Ljava/lang/String;JILjava/util/ArrayList;)V", "0");
    }
}
