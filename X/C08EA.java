package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08EA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08EA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_status_view_task", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarStatusMob", "com.ss.android.ugc.aweme.familiar.performance.lego.FamiliarStatusMob", "mobStatusViewInflate", "(Ljava/lang/String;)V", "0");
    }
}
