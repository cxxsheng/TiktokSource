package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1334640kj5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, String str, String str2, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_half_screen", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("mv_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailMob", "com.ss.android.ugc.aweme.follow_shoot.BaseToolsDetailMob", "mobDetailPageAction", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
