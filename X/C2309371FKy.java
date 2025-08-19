package X;

import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStage;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309371FKy extends C409901bq {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZIZ(LuckyActivityStage luckyActivityStage) {
        int i;
        if (luckyActivityStage == null) {
            i = -1;
        } else {
            i = AnonymousClass1521.LIZ[luckyActivityStage.ordinal()];
        }
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    if (i != 4) {
                    }
                } else {
                    return 2;
                }
            }
            return i2;
        }
        return 0;
    }

    @JvmStatic
    public static final void LJ(int i, String activityTabId, String activityId) {
        Intrinsics.checkNotNullParameter(activityTabId, "activityTabId");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("tab_id", activityTabId);
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId);
        LuckyActivityStageManager.INSTANCE.getClass();
        eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
        C409901bq.LIZ("hp_activity_tab_degrade_exc", eventMapBuilderNewBuilder.builder());
    }

    @JvmStatic
    public static final void LJFF(String resourceId, String cid, LuckyActivityStage luckyActivityStage, LuckyActivityStage luckyActivityStage2) {
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cid, "cid");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("resource_id", resourceId);
        eventMapBuilderNewBuilder.appendParam("cid", cid);
        eventMapBuilderNewBuilder.appendParam("notify_status", LIZIZ(luckyActivityStage));
        eventMapBuilderNewBuilder.appendParam("real_status", LIZIZ(luckyActivityStage2));
        LuckyActivityStageManager.INSTANCE.getClass();
        eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
        C409901bq.LIZ("hp_realtime_activity_status_error", eventMapBuilderNewBuilder.builder());
    }

    @JvmStatic
    public static final void LIZLLL(String tabId, String from, C1FLU c1flu, C1FLU c1flu2, C1FLI c1fli, C1FLI c1fli2, ActivityTopicTabInfo activityTopicTabInfo, ActivityTopicTabInfo activityTopicTabInfo2) {
        String activityId;
        String strLIZJ;
        String strLIZ;
        Integer numValueOf;
        String activityId2;
        String strLIZJ2;
        String strLIZ2;
        Object objValueOf;
        String activityId3;
        Integer numValueOf2;
        String activityId4;
        ActivityTopicTabConfig tabConfig;
        ActivityTopicTabConfig tabConfig2;
        ActivityTopicTabConfig activityTopicTabConfig;
        ActivityTopicTabConfig activityTopicTabConfig2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(from, "from");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("from", from);
        eventMapBuilderNewBuilder.appendParam("default_status", Integer.valueOf(c1flu.LIZ));
        eventMapBuilderNewBuilder.appendParam("default_code", Integer.valueOf(c1flu.LIZIZ));
        eventMapBuilderNewBuilder.appendParam("stage_status", Integer.valueOf(c1flu2.LIZ));
        eventMapBuilderNewBuilder.appendParam("stage_code", Integer.valueOf(c1flu2.LIZIZ));
        Integer numValueOf3 = null;
        if (c1fli != null && (activityTopicTabConfig2 = c1fli.LJ) != null) {
            activityId = activityTopicTabConfig2.getActivityId();
        } else {
            activityId = null;
        }
        eventMapBuilderNewBuilder.appendParam("old_activity_id", activityId);
        if (c1fli != null) {
            strLIZJ = c1fli.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("old_resource_id", strLIZJ);
        if (c1fli != null) {
            strLIZ = c1fli.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("old_cid", strLIZ);
        if (c1fli != null) {
            numValueOf = Integer.valueOf(c1fli.LIZLLL());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("old_version", numValueOf);
        if (c1fli2 != null && (activityTopicTabConfig = c1fli2.LJ) != null) {
            activityId2 = activityTopicTabConfig.getActivityId();
        } else {
            activityId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("new_activity_id", activityId2);
        if (c1fli2 != null) {
            strLIZJ2 = c1fli2.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("new_resource_id", strLIZJ2);
        if (c1fli2 != null) {
            strLIZ2 = c1fli2.LIZ();
        } else {
            strLIZ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("new_cid", strLIZ2);
        if (c1fli2 != null) {
            objValueOf = Integer.valueOf(c1fli2.LIZLLL());
        } else {
            objValueOf = "";
        }
        eventMapBuilderNewBuilder.appendParam("new_version", objValueOf);
        if (activityTopicTabInfo != null && (tabConfig2 = activityTopicTabInfo.getTabConfig()) != null) {
            activityId3 = tabConfig2.getActivityId();
        } else {
            activityId3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("old_default_activity_id", activityId3);
        if (activityTopicTabInfo != null) {
            numValueOf2 = Integer.valueOf(activityTopicTabInfo.getVersion());
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("old_default_version", numValueOf2);
        if (activityTopicTabInfo2 != null && (tabConfig = activityTopicTabInfo2.getTabConfig()) != null) {
            activityId4 = tabConfig.getActivityId();
        } else {
            activityId4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("new_default_activity_id", activityId4);
        if (activityTopicTabInfo2 != null) {
            numValueOf3 = Integer.valueOf(activityTopicTabInfo2.getVersion());
        }
        eventMapBuilderNewBuilder.appendParam("new_default_version", numValueOf3);
        LuckyActivityStageManager.INSTANCE.getClass();
        eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
        C409901bq.LIZ("hp_tab_activity_status_change", eventMapBuilderNewBuilder.builder());
    }

    @JvmStatic
    public static final void LIZJ(String tabId, int i, long j, long j2, C1FLO c1flo, C1FLO c1flo2, C1FLP c1flp, C1FLP c1flp2, C1FLI c1fli) {
        String activityId;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String activityId2;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        String activityId3;
        String strLIZJ;
        String strLIZ;
        Integer numValueOf7;
        Integer numValueOf8;
        Integer numValueOf9;
        String activityId4;
        String strLIZJ2;
        String strLIZ2;
        Integer numValueOf10;
        String activityId5;
        String strLIZJ3;
        String strLIZ3;
        ActivityTopicTabConfig activityTopicTabConfig;
        C1FLI c1fli2;
        C1FLI c1fli3;
        C1FLI c1fli4;
        C1FLI c1fli5;
        ActivityTopicTabConfig activityTopicTabConfig2;
        C1FLI c1fli6;
        C1FLI c1fli7;
        C1FLI c1fli8;
        C1FLI c1fli9;
        ActivityTopicTabConfig activityTopicTabConfig3;
        ActivityTopicTabInfo activityTopicTabInfo;
        ActivityTopicTabInfo activityTopicTabInfo2;
        ActivityTopicTabConfig tabConfig;
        ActivityTopicTabConfig tabConfig2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_id", tabId);
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("time", j);
        eventMapBuilderNewBuilder.appendParam("local_time", j2);
        eventMapBuilderNewBuilder.appendParam("render_status", Integer.valueOf(c1flo.LIZ));
        eventMapBuilderNewBuilder.appendParam("render_code", Integer.valueOf(c1flo.LIZIZ));
        ActivityTopicTabInfo activityTopicTabInfo3 = c1flo.LIZJ;
        Integer numValueOf11 = null;
        if (activityTopicTabInfo3 != null && (tabConfig2 = activityTopicTabInfo3.getTabConfig()) != null) {
            activityId = tabConfig2.getActivityId();
        } else {
            activityId = null;
        }
        eventMapBuilderNewBuilder.appendParam("render_activity_id", activityId);
        ActivityTopicTabInfo activityTopicTabInfo4 = c1flo.LIZJ;
        if (activityTopicTabInfo4 != null) {
            numValueOf = Integer.valueOf(activityTopicTabInfo4.getVersion());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("render_version", numValueOf);
        if (c1flo2 != null) {
            numValueOf2 = Integer.valueOf(c1flo2.LIZ);
        } else {
            numValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("default_status", numValueOf2);
        if (c1flo2 != null) {
            numValueOf3 = Integer.valueOf(c1flo2.LIZIZ);
        } else {
            numValueOf3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("default_code", numValueOf3);
        if (c1flo2 != null && (activityTopicTabInfo2 = c1flo2.LIZJ) != null && (tabConfig = activityTopicTabInfo2.getTabConfig()) != null) {
            activityId2 = tabConfig.getActivityId();
        } else {
            activityId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("default_activity_id", activityId2);
        if (c1flo2 != null && (activityTopicTabInfo = c1flo2.LIZJ) != null) {
            numValueOf4 = Integer.valueOf(activityTopicTabInfo.getVersion());
        } else {
            numValueOf4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("default_version", numValueOf4);
        if (c1flp != null) {
            numValueOf5 = Integer.valueOf(c1flp.LIZ);
        } else {
            numValueOf5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("stage_status", numValueOf5);
        if (c1flp != null) {
            numValueOf6 = Integer.valueOf(c1flp.LIZIZ);
        } else {
            numValueOf6 = null;
        }
        eventMapBuilderNewBuilder.appendParam("stage_code", numValueOf6);
        if (c1flp != null && (c1fli9 = c1flp.LIZJ) != null && (activityTopicTabConfig3 = c1fli9.LJ) != null) {
            activityId3 = activityTopicTabConfig3.getActivityId();
        } else {
            activityId3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("stage_activity_id", activityId3);
        if (c1flp != null && (c1fli8 = c1flp.LIZJ) != null) {
            strLIZJ = c1fli8.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("stage_resource_id", strLIZJ);
        if (c1flp != null && (c1fli7 = c1flp.LIZJ) != null) {
            strLIZ = c1fli7.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("stage_cid", strLIZ);
        if (c1flp != null && (c1fli6 = c1flp.LIZJ) != null) {
            numValueOf7 = Integer.valueOf(c1fli6.LIZLLL());
        } else {
            numValueOf7 = null;
        }
        eventMapBuilderNewBuilder.appendParam("stage_version", numValueOf7);
        if (c1flp2 != null) {
            numValueOf8 = Integer.valueOf(c1flp2.LIZ);
        } else {
            numValueOf8 = null;
        }
        eventMapBuilderNewBuilder.appendParam("last_status", numValueOf8);
        if (c1flp2 != null) {
            numValueOf9 = Integer.valueOf(c1flp2.LIZIZ);
        } else {
            numValueOf9 = null;
        }
        eventMapBuilderNewBuilder.appendParam("last_code", numValueOf9);
        if (c1flp2 != null && (c1fli5 = c1flp2.LIZJ) != null && (activityTopicTabConfig2 = c1fli5.LJ) != null) {
            activityId4 = activityTopicTabConfig2.getActivityId();
        } else {
            activityId4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("last_activity_id", activityId4);
        if (c1flp2 != null && (c1fli4 = c1flp2.LIZJ) != null) {
            strLIZJ2 = c1fli4.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("last_resource_id", strLIZJ2);
        if (c1flp2 != null && (c1fli3 = c1flp2.LIZJ) != null) {
            strLIZ2 = c1fli3.LIZ();
        } else {
            strLIZ2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("last_cid", strLIZ2);
        if (c1flp2 != null && (c1fli2 = c1flp2.LIZJ) != null) {
            numValueOf10 = Integer.valueOf(c1fli2.LIZLLL());
        } else {
            numValueOf10 = null;
        }
        eventMapBuilderNewBuilder.appendParam("last_version", numValueOf10);
        if (c1fli != null && (activityTopicTabConfig = c1fli.LJ) != null) {
            activityId5 = activityTopicTabConfig.getActivityId();
        } else {
            activityId5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("activity_id", activityId5);
        if (c1fli != null) {
            strLIZJ3 = c1fli.LIZJ();
        } else {
            strLIZJ3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("resource_id", strLIZJ3);
        if (c1fli != null) {
            strLIZ3 = c1fli.LIZ();
        } else {
            strLIZ3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("cid", strLIZ3);
        if (c1fli != null) {
            numValueOf11 = Integer.valueOf(c1fli.LIZLLL());
        }
        eventMapBuilderNewBuilder.appendParam("version", numValueOf11);
        LuckyActivityStageManager.INSTANCE.getClass();
        eventMapBuilderNewBuilder.appendParam(PrefetchConfigKt.toStringMap(LuckyActivityStageManager.LJ()));
        C409901bq.LIZ("hp_tab_activity_init", eventMapBuilderNewBuilder.builder());
    }
}
