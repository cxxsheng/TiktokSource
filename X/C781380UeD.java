package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781380UeD {
    @JvmStatic
    public static final void LIZ(int i, int i2, String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("top_tab_avatar_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.mob.HomepageAvatarCheckHelper", "com.ss.android.ugc.aweme.homepage.tab.mob.HomepageAvatarCheckHelper", "mobAvatarLoading", "(Ljava/lang/String;II)V", ProfileManager.VERSION);
    }
}
