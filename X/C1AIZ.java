package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.TimeAccumulator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AIZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AIZ implements ByteXGenericLifecycleObserver {
    public final TimeAccumulator a = new TimeAccumulator();
    public String b = "";
    public String c = "";
    public String d = "";

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onForeground();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onBackground();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onLeavePage();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onLeavePage() {
        LIZ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onBackground() {
        TimeAccumulator timeAccumulator = this.a;
        synchronized (timeAccumulator) {
            if (timeAccumulator.LIZJ == TimeAccumulator.State.Start) {
                timeAccumulator.LIZIZ = System.currentTimeMillis();
                timeAccumulator.LIZJ = TimeAccumulator.State.Pause;
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onForeground() {
        TimeAccumulator timeAccumulator = this.a;
        synchronized (timeAccumulator) {
            if (timeAccumulator.LIZJ == TimeAccumulator.State.Pause) {
                timeAccumulator.LIZ += System.currentTimeMillis() - timeAccumulator.LIZIZ;
                timeAccumulator.LIZJ = TimeAccumulator.State.Start;
            }
        }
    }

    public final void LIZ() {
        long jCurrentTimeMillis;
        if (this.a.LIZJ.compareTo(TimeAccumulator.State.Init) > 0) {
            String enterFrom = this.c;
            TimeAccumulator timeAccumulator = this.a;
            synchronized (timeAccumulator) {
                jCurrentTimeMillis = System.currentTimeMillis() - timeAccumulator.LIZ;
            }
            String searchId = this.b;
            String requestId = this.d;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(searchId, "searchId");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("stay_time", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("search_id", searchId);
            eventMapBuilderNewBuilder.appendParam("request_id", requestId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_addsong_stay_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistAddSongSearchStayPage", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "0");
            this.a.LIZ();
        }
    }
}
