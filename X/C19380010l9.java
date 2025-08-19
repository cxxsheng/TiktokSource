package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.10l9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19380010l9 {
    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("story_add_friend_panel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mate.storytab.AddMateDescriptionDialogHelper", "com.ss.android.ugc.aweme.mate.storytab.AddMateDescriptionDialogHelper", "mob", "(Ljava/lang/String;)V", "0");
    }
}
