package X;

import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0fAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121300fAz {
    public static final C1121300fAz LIZ = new C1121300fAz();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(FollowStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Event event = new Event("onFollowStatusChange", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("userID", status.getUserId()), TuplesKt.to("secUserID", status.getSecUserId()), TuplesKt.to("followStatus", Integer.valueOf(status.getFollowStatus()))));
        EventCenter.enqueueEvent(event);
    }
}
