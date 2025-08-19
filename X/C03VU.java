package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03VU, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03VU implements ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final Map<String, String> b;
    public long c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.c = System.currentTimeMillis();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        Fragment fragment = this.a;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Map<String, String> mapLJII;
        if (this.c != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 100) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(jCurrentTimeMillis));
                eventMapBuilderNewBuilder.appendParam(this.b);
                String str = this.b.get("enter_from");
                if (str != null && (mapLJII = C1697090u9g.LJII(str, "stay_time", null, null, null, Boolean.FALSE)) != null) {
                    for (Map.Entry<String, String> entry : mapLJII.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.newui.AnalysisStayTimeComponent", "com.ss.android.ugc.aweme.lvideo.theater.newui.AnalysisStayTimeComponent", "stopCalTime", "()V", "0");
            }
            this.c = -1L;
        }
    }

    public C03VU(Fragment fragment, Map<String, String> extra) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.a = fragment;
        this.b = extra;
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.c = -1L;
    }
}
