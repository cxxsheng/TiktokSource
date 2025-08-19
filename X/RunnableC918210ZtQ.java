package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ZtQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918210ZtQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public RunnableC918210ZtQ(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        UserFeatureInRoomFilter userFeatureInRoomFilter = UserFeatureInRoomFilter.b;
        int i2 = userFeatureInRoomFilter.LJII().getInt("watchRoomCount", 0);
        int i3 = userFeatureInRoomFilter.LJII().getInt("watchFollowRoomCount", 0);
        if (i2 != 0) {
            FeatureManager.LIZ.LJIILL("watch_follow_room_count_weight", Float.valueOf(i3 / i2), FeatureType.DYNAMIC);
        }
        if (this.a && (i = UserFeatureInRoomFilter.U) > 0) {
            int i4 = i3 + UserFeatureInRoomFilter.T;
            userFeatureInRoomFilter.LJII().put("watchRoomCount", Integer.valueOf(i2 + i));
            userFeatureInRoomFilter.LJII().put("watchFollowRoomCount", Integer.valueOf(i4));
            UserFeatureInRoomFilter.U = 0;
            UserFeatureInRoomFilter.T = 0;
        }
    }
}
