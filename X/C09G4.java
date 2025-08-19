package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09G4, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09G4 implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C815100VrV a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public C09G4(C815100VrV c815100VrV) {
        this.a = c815100VrV;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.a.b > 0) {
            Pair[] pairArr = new Pair[3];
            VideoItemParams videoItemParams = this.a.videoItemParams;
            String eventType = null;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            }
            String str = "";
            if (eventType == null) {
                eventType = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", eventType);
            pairArr[1] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.a.b));
            VideoItemParams videoItemParams2 = this.a.videoItemParams;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (aid = aweme.getAid()) != null) {
                str = aid;
            }
            pairArr[2] = TuplesKt.to("group_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time_feed_warning_strip", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedReportWarnPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedReportWarnPresenter$bindFirst$fragmentLifecycleObserver$1", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "0");
        }
        this.a.b = 0L;
    }
}
