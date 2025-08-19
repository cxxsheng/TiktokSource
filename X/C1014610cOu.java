package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cOu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014610cOu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String actionType, boolean z) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_empty", Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("action_type", actionType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_story_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.storytab.utils.StoryTabMobHelper", "com.ss.android.ugc.aweme.storytab.utils.StoryTabMobHelper", "mobShootBtn", "(ZLjava/lang/String;)V", "0");
    }
}
