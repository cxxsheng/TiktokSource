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

/* renamed from: X.0VrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815110VrW implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C815090VrU a;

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

    public C815110VrW(C815090VrU c815090VrU) {
        this.a = c815090VrU;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Aweme aweme;
        String aid;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.a.e > 0) {
            Pair[] pairArr = new Pair[3];
            C791750Uuw c791750Uuw = this.a.c.a;
            String str = null;
            if (c791750Uuw != null) {
                str = c791750Uuw.LIZLLL;
            }
            String str2 = "";
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", str);
            pairArr[1] = TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - this.a.e));
            VideoItemParams videoItemParamsLIZ = C791350UuI.LIZ(this.a.c);
            if (videoItemParamsLIZ != null && (aweme = videoItemParamsLIZ.getAweme()) != null && (aid = aweme.getAid()) != null) {
                str2 = aid;
            }
            pairArr[2] = TuplesKt.to("group_id", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time_feed_warning_strip", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.flux.FeedReportWarnComponent", "com.ss.android.ugc.aweme.feed.flux.FeedReportWarnComponent$onCreateF$3", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "0");
        }
        this.a.e = 0L;
    }
}
