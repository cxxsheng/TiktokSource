package X;

import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.TimeUtils;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ztn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918440Ztn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public RunnableC918440Ztn(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long watchHotroomDurationSum;
        long watchNotHotroomCount;
        long watchNotHotroomDurationSum;
        long watchHotroomCount;
        ArrayList arrayList = new ArrayList();
        String string = UserFeatureInRoomFilter.b.LJII().getString("watch_hot_room_pv", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(UserFeatureInRoomFilter.R);
            List<JsonItemHelper.WatchHotroomPvItem> listLJ = JsonHelper.LJ(string, JsonItemType.WATCH_HOTROOM_PV_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                if (z) {
                    watchHotroomDurationSum = 0;
                    watchNotHotroomCount = 0;
                    watchNotHotroomDurationSum = 0;
                    watchHotroomCount = 0;
                    boolean z2 = false;
                    for (JsonItemHelper.WatchHotroomPvItem watchHotroomPvItem : listLJ) {
                        if (Intrinsics.areEqual(watchHotroomPvItem.getDate(), strLIZIZ)) {
                            watchHotroomPvItem.setWatchHotroomCount(watchHotroomPvItem.getWatchHotroomCount() + UserFeatureInRoomFilter.H0);
                            watchHotroomPvItem.setWatchHotroomDurationSum(watchHotroomPvItem.getWatchHotroomDurationSum() + UserFeatureInRoomFilter.P0);
                            watchHotroomPvItem.setWatchNotHotroomCount(watchHotroomPvItem.getWatchNotHotroomCount() + UserFeatureInRoomFilter.L0);
                            watchHotroomPvItem.setWatchNotHotroomDurationSum(watchHotroomPvItem.getWatchNotHotroomDurationSum() + UserFeatureInRoomFilter.V0);
                            arrayList.add(JsonHelper.LJFF(watchHotroomPvItem));
                            z2 = true;
                        } else {
                            arrayList.add(JsonHelper.LJFF(watchHotroomPvItem));
                        }
                        watchHotroomCount += watchHotroomPvItem.getWatchHotroomCount();
                        watchNotHotroomCount = watchHotroomPvItem.getWatchNotHotroomCount();
                        watchHotroomDurationSum = watchHotroomPvItem.getWatchHotroomDurationSum();
                        watchNotHotroomDurationSum = watchHotroomPvItem.getWatchNotHotroomDurationSum();
                    }
                    if (!z2) {
                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.WatchHotroomPvItem(strLIZIZ, UserFeatureInRoomFilter.H0, UserFeatureInRoomFilter.P0, UserFeatureInRoomFilter.L0, UserFeatureInRoomFilter.V0)));
                        watchHotroomCount += UserFeatureInRoomFilter.H0;
                        watchNotHotroomCount = UserFeatureInRoomFilter.P0;
                        watchHotroomDurationSum = UserFeatureInRoomFilter.L0;
                        watchNotHotroomDurationSum = UserFeatureInRoomFilter.V0;
                    }
                } else {
                    watchHotroomDurationSum = 0;
                    watchNotHotroomCount = 0;
                    watchNotHotroomDurationSum = 0;
                    watchHotroomCount = 0;
                    for (JsonItemHelper.WatchHotroomPvItem watchHotroomPvItem2 : listLJ) {
                        watchHotroomCount += watchHotroomPvItem2.getWatchHotroomCount();
                        watchNotHotroomCount = watchHotroomPvItem2.getWatchNotHotroomCount();
                        watchHotroomDurationSum = watchHotroomPvItem2.getWatchHotroomDurationSum();
                        watchNotHotroomDurationSum = watchHotroomPvItem2.getWatchNotHotroomDurationSum();
                        arrayList.add(JsonHelper.LJFF(watchHotroomPvItem2));
                    }
                }
                Long lValueOf = Long.valueOf(watchHotroomCount);
                if (lValueOf.longValue() != 0) {
                    lValueOf.longValue();
                    FeatureManager.LIZ.LJIILL("hotroom_watch_duration_avg_history", Long.valueOf(watchHotroomDurationSum / watchHotroomCount), FeatureType.DYNAMIC);
                }
                Long lValueOf2 = Long.valueOf(watchNotHotroomCount);
                if (lValueOf2.longValue() != 0) {
                    lValueOf2.longValue();
                    FeatureManager.LIZ.LJIILL("nothotroom_watch_duration_avg_history", Long.valueOf(watchNotHotroomDurationSum / watchNotHotroomCount), FeatureType.DYNAMIC);
                }
                IKevaOrSpHelper iKevaOrSpHelperLJII = UserFeatureInRoomFilter.b.LJII();
                String string2 = arrayList.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iKevaOrSpHelperLJII.put("watch_hot_room_pv", string2);
            }
        }
        UserFeatureInRoomFilter.H0 = 0L;
        UserFeatureInRoomFilter.L0 = 0L;
        UserFeatureInRoomFilter.P0 = 0L;
        UserFeatureInRoomFilter.V0 = 0L;
    }
}
