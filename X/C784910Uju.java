package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Uju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784910Uju {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("music_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_collection_more_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.MusicCollectPageMobUtils", "com.ss.android.ugc.aweme.favorites.utils.MusicCollectPageMobUtils", "mobMusicCollectionMoreClick", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
