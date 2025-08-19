package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vrh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C815220Vrh implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ C1347880l4R a;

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

    public C815220Vrh(C1347880l4R c1347880l4R) {
        this.a = c1347880l4R;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        String aid;
        if (this.a.v.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.a.v.longValue();
            HashMap map = new HashMap();
            map.put("enter_method", this.a.w);
            if (this.a.LJJIJLIJ() == null) {
                aid = "";
            } else {
                aid = this.a.LJJIJLIJ().getAid();
            }
            map.put("group_id", aid);
            String str = this.a.h;
            if (str == null) {
                str = "";
            }
            map.put("enter_from", str);
            map.put("duration", Long.toString(jCurrentTimeMillis));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ticker_entrance_staytime", map, "com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicTitlePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedMusicTitlePresenter$1", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "0");
        }
        this.a.v = 0L;
        this.a.w = "";
    }
}
