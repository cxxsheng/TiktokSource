package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542250L8i {
    public static final boolean LIZ(ShareImageToStoryModel shareImageToStoryModel) {
        Intrinsics.checkNotNullParameter(shareImageToStoryModel, "<this>");
        return Intrinsics.areEqual(shareImageToStoryModel.getExtraInfo().get("share_from_open"), "open_platform");
    }

    public static final boolean LIZIZ(ShareVideoToStoryModel shareVideoToStoryModel) {
        Intrinsics.checkNotNullParameter(shareVideoToStoryModel, "<this>");
        return Intrinsics.areEqual(shareVideoToStoryModel.getExtraInfo().get("share_from_open"), "open_platform");
    }

    public static final void LIZJ(boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from_third_app", Boolean.valueOf(z));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_to_story_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.forward.mob.ShareStoryMobsKt", "com.ss.android.ugc.aweme.tools.external.forward.mob.ShareStoryMobsKt", "mobShareFailed", "(Z)V", ProfileManager.VERSION);
    }
}
