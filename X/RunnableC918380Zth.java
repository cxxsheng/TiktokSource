package X;

import com.bytedance.android.live.commonui.LIVE_AI_ASR_CONFIG;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.TimeUtils;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918380Zth implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public RunnableC918380Zth(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws ParseException {
        int startLiveCount;
        long jLIZJ;
        ArrayList arrayList = new ArrayList();
        String string = UserFeatureInRoomFilter.b.LJII().getString("key_start_live_count", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(UserFeatureInRoomFilter.R);
            List<JsonItemHelper.StartLiveDataItem> listLJ = JsonHelper.LJ(string, JsonItemType.START_LIVE_COUNT_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                int startLiveCount2 = 0;
                if (!z) {
                    startLiveCount = 0;
                    for (JsonItemHelper.StartLiveDataItem startLiveDataItem : listLJ) {
                        if (Intrinsics.areEqual(startLiveDataItem.getDate(), strLIZIZ)) {
                            startLiveDataItem.setStartLiveCount(startLiveDataItem.getStartLiveCount() + 1);
                            arrayList.add(JsonHelper.LJFF(startLiveDataItem));
                            startLiveCount += startLiveDataItem.getStartLiveCount();
                            startLiveCount2 = 1;
                        } else {
                            startLiveCount += startLiveDataItem.getStartLiveCount();
                            arrayList.add(JsonHelper.LJFF(startLiveDataItem));
                        }
                    }
                    if (startLiveCount2 == 0) {
                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StartLiveDataItem(strLIZIZ, 1)));
                        startLiveCount++;
                    }
                } else {
                    for (JsonItemHelper.StartLiveDataItem startLiveDataItem2 : listLJ) {
                        String date = startLiveDataItem2.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        if (TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R) < LIVE_AI_ASR_CONFIG.INSTANCE.getValue().getStartLiveCountRecordDays()) {
                            arrayList.add(JsonHelper.LJFF(startLiveDataItem2));
                            startLiveCount2 += startLiveDataItem2.getStartLiveCount();
                        }
                    }
                    startLiveCount = startLiveCount2;
                }
                FeatureManager.LIZ.LJIILL("recent_start_live_count", Integer.valueOf(startLiveCount), FeatureType.DYNAMIC);
                IKevaOrSpHelper iKevaOrSpHelperLJII = UserFeatureInRoomFilter.b.LJII();
                String string2 = arrayList.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iKevaOrSpHelperLJII.put("key_start_live_count", string2);
            }
        }
    }
}
