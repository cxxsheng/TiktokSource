package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.param.ProfileToFeedDetailParam;
import com.ss.android.ugc.aweme.profile.centerV2.ProfileMobTrackExtension;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C894603Uv {
    @JvmStatic
    public static final void LIZ(Fragment fragment, ProfileDetailParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        feedParams.setEventTrackSourceList(CollectionsKt__CollectionsKt.arrayListOf("PROFILE_SOURCE_KEY"));
        if (fragment == null) {
            return;
        }
        boolean z = fragment instanceof BasePandaFragment;
        ProfileToFeedDetailParam profileToFeedDetailParam = feedParams.getProfileToFeedDetailParam();
        if (profileToFeedDetailParam != null) {
            profileToFeedDetailParam.setPageTabName("");
        }
        Map<String, String> map = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("page_tab_name", ""));
        Intrinsics.checkNotNullParameter(map, "map");
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = ProfileMobTrackExtension.LIZIZ;
        concurrentHashMap.put("video_play", map);
        concurrentHashMap.put("play_time", map);
        concurrentHashMap.put("video_play_finish", map);
        fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Uh
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = ProfileMobTrackExtension.LIZIZ;
                concurrentHashMap2.remove("video_play");
                concurrentHashMap2.remove("play_time");
                concurrentHashMap2.remove("video_play_finish");
            }
        });
    }
}
