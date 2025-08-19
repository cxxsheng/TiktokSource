package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21031085q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, String path, String errTips) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(errTips, "errTips");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        eventMapBuilder.appendParam("err_no", i);
        eventMapBuilder.appendParam("err_tips", errTips);
        eventMapBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_gold_api_request", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.task.tribute.event.PayTributeEventHelper", "com.ss.android.ugc.aweme.task.tribute.event.PayTributeEventHelper", "mobGoldApiRequest$task_release", "(Ljava/lang/String;ILjava/lang/String;J)V", "0");
    }
}
