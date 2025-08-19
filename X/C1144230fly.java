package X;

import X.C1139270fdy;
import X.C1139290fe0;
import X.C1144230fly;
import X.C997103oM;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aweme_luckydog_api.settings.UgTaskPageData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.utils.PolarisUtilsKt;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1144230fly {
    public static Boolean LIZ;
    public static Boolean LIZIZ;

    public static Boolean LIZ() {
        boolean zLJIIIIZZ;
        Boolean bool = LIZ;
        if (bool == null) {
            UgTaskPageData ugTaskPageDataLIZ = C1147950fry.LIZ();
            if (ugTaskPageDataLIZ != null) {
                zLJIIIIZZ = ugTaskPageDataLIZ.LJIIIIZZ();
            } else {
                zLJIIIIZZ = false;
            }
            Boolean boolValueOf = Boolean.valueOf(zLJIIIIZZ);
            LIZ = boolValueOf;
            return boolValueOf;
        }
        return bool;
    }

    public static Boolean LIZIZ() {
        Boolean bool = LIZIZ;
        if (bool == null) {
            boolean zLJII = C1139270fdy.LJII();
            boolean z = false;
            String strLIZLLL = C1139270fdy.LIZLLL(false, false, false);
            if (zLJII && C1139270fdy.LJI(strLIZLLL)) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            LIZIZ = boolValueOf;
            return boolValueOf;
        }
        return bool;
    }

    public static void LIZJ(String str, String str2, boolean z) {
        String str3;
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str5 = ProfileManager.VERSION;
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", str3);
        eventMapBuilderNewBuilder.appendParam("container_type", "bullet");
        eventMapBuilderNewBuilder.appendParam("url", str2);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("launch_duration", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
        Boolean boolLIZ = LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("depend_flower", str4);
        if (!Intrinsics.areEqual(LIZIZ(), bool)) {
            str5 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_ug_container", str5);
        eventMapBuilderNewBuilder.appendParam("loading_plugin_experiment", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("try_open_lynx_page_end", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter", "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter", "reportLynxPageTryOpen", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJ(final String containerType, final String enterFrom, final boolean z, final boolean z2) {
        final boolean z3 = true;
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        final long jCurrentTimeMillis = System.currentTimeMillis() - (-1);
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter$reportTaskPageOpen$handleMethod$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                boolean z4 = z;
                String str6 = ProfileManager.VERSION;
                String str7 = "0";
                if (!z4) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("cold_start", str);
                C1139290fe0 c1139290fe0LIZJ = C1139270fdy.LIZJ();
                if (c1139290fe0LIZJ != null && c1139290fe0LIZJ.LIZ() == 1) {
                    str2 = "preload";
                } else {
                    str2 = LiveAudienceAvatarConfig.DEFAULT;
                }
                eventMapBuilderNewBuilder.appendParam("event_module", str2);
                Lazy lazy = PolarisUtilsKt.LIZ;
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                if (iPluginServiceCreateIPluginServicebyMonsterPlugin == null || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("m.l.lynx.svs.impl")) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("bullet_lite_plugin_installed", str3);
                eventMapBuilderNewBuilder.appendParam("container_type", containerType);
                if (!z3) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_main_tab", str4);
                eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
                eventMapBuilderNewBuilder.appendParam("launch_duration", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
                Boolean boolLIZ = C1144230fly.LIZ();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(boolLIZ, bool)) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("depend_flower", str5);
                if (!Intrinsics.areEqual(C1144230fly.LIZIZ(), bool)) {
                    str6 = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_ug_container", str6);
                eventMapBuilderNewBuilder.appendParam("loading_plugin_experiment", 0);
                eventMapBuilderNewBuilder.appendParam("is_preload", Boolean.valueOf(TaskPageOptimize.d));
                boolean z5 = z2;
                boolean z6 = z;
                if (z5) {
                    if (!z6) {
                        str7 = "3";
                    }
                    eventMapBuilderNewBuilder.appendParam("preload_status", str7);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("task_page_open", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter", "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter$reportTaskPageOpen$handleMethod$1", "invoke", "()V", "0");
                return Unit.INSTANCE;
            }
        };
        Task.callInBackground(new Callable() { // from class: X.01nM
            @Override // java.util.concurrent.Callable
            public final Object call() {
                function0.invoke();
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(long j, String status, String str, String str2, boolean z) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(status, "status");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", status);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        String str5 = ProfileManager.VERSION;
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("cold_start", str3);
        eventMapBuilderNewBuilder.appendParam("container_type", "bullet");
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("launch_duration", System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ);
        Boolean boolLIZ = LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool)) {
            str4 = "0";
        } else {
            str4 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("depend_flower", str4);
        if (!Intrinsics.areEqual(LIZIZ(), bool)) {
            str5 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_ug_container", str5);
        eventMapBuilderNewBuilder.appendParam("loading_plugin_experiment", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lynx_task_page_load_uri", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter", "com.ss.android.ugc.aweme.goldbooster.taskpage.TaskPageReporter", "reportLynxTaskPageLoadUri", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
