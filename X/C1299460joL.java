package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;

/* renamed from: X.0joL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299460joL extends ViewModel {
    public long b;
    public String a = "click";
    public final HashMap<String, Boolean> c = new HashMap<>();
    public int d = 0;

    public final boolean Yk1() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }

    public final void al1() {
        if (!Yk1()) {
            return;
        }
        bl1("response_to_play");
        this.b = 0L;
    }

    public static C1299460joL Zk1(FragmentActivity fragmentActivity) {
        return (C1299460joL) ViewModelProviders.of(fragmentActivity).get(C1299460joL.class);
    }

    public final void bl1(String str) {
        if (this.c.containsKey(str)) {
            return;
        }
        this.c.put(str, Boolean.TRUE);
        if (this.b == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.b;
        this.b = jCurrentTimeMillis;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", this.a);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("duration_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_load_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.util.FollowPageFirstFrameViewModel", "com.ss.android.ugc.aweme.util.FollowPageFirstFrameViewModel", "sendEvent", "(Ljava/lang/String;)V", "0");
    }
}
