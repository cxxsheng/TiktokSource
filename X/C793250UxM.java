package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793250UxM {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    @JvmStatic
    public static final void LIZ(boolean z, boolean z2) {
        long j;
        String str;
        if (!((C793260UxN) TaskPageMemoryOptExperiment.LIZIZ.getValue()).LIZLLL()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZ = jCurrentTimeMillis;
        long j2 = LIZIZ;
        if (j2 > 0) {
            j = jCurrentTimeMillis - j2;
        } else {
            j = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_start", str);
        if (!z2) {
            str2 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_recovery", str2);
        if (j > 0) {
            eventMapBuilderNewBuilder.appendParam("leave_enter_time", j);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("task_page_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptMobHelper", "mobTaskPageCreate", "(ZZ)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(String type, String level, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(level, "level");
        if (!((C793260UxN) TaskPageMemoryOptExperiment.LIZIZ.getValue()).LIZLLL()) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("result", str);
        eventMapBuilderNewBuilder.appendParam("level", level);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("task_page_release", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptMobHelper", "com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt.TaskPageMemoryOptMobHelper", "mobTaskPageRelease", "(Ljava/lang/String;Ljava/lang/String;Z)V", ProfileManager.VERSION);
    }
}
