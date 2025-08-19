package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1100, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1100 {
    public static C968810bD2 LIZ;

    public static void LIZ(AnonymousClass1101 param) {
        int i;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZ);
        eventMapBuilderNewBuilder.appendParam("type", param.LIZIZ);
        int i2 = 1;
        if (param.LIZJ == param.LJ) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("accuracy_check", i);
        eventMapBuilderNewBuilder.appendParam("consumption_count", param.LIZJ);
        eventMapBuilderNewBuilder.appendParam("has_vcd", param.LIZLLL ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("number_count", param.LJ);
        eventMapBuilderNewBuilder.appendParam("mix_count", param.LJFF);
        if (param.LIZJ != param.LJFF) {
            i2 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("mix_count_check", i2);
        eventMapBuilderNewBuilder.appendParam("logid", param.LJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("concern_count_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.utils.FollowAccuracyMobHelper", "com.ss.android.ugc.aweme.following.utils.FollowAccuracyMobHelper", "mobCountCheck", "(Lcom/ss/android/ugc/aweme/following/utils/CountCheckParam;)V", "0");
    }
}
