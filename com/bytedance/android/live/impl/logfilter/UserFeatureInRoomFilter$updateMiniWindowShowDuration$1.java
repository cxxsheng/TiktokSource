package com.bytedance.android.live.impl.logfilter;

import X.C08EE;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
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
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class UserFeatureInRoomFilter$updateMiniWindowShowDuration$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ long b;

    public UserFeatureInRoomFilter$updateMiniWindowShowDuration$1(boolean z, long j) {
        this.a = z;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() throws ParseException {
        int frequency;
        long jLIZJ;
        ArrayList arrayList = new ArrayList();
        UserFeatureInRoomFilter userFeatureInRoomFilter = UserFeatureInRoomFilter.b;
        String string = userFeatureInRoomFilter.LJII().getString("key_mini_window_show_duration", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            long j = this.b;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(UserFeatureInRoomFilter.R);
            List<JsonItemHelper.MiniWindowShowDurationItem> listLJ = JsonHelper.LJ(string, JsonItemType.MINI_WINDOW_SHOW_DURATION_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                int frequency2 = 0;
                long showDurationSum = 0;
                if (!z) {
                    frequency = 0;
                    for (JsonItemHelper.MiniWindowShowDurationItem miniWindowShowDurationItem : listLJ) {
                        if (Intrinsics.areEqual(miniWindowShowDurationItem.getDate(), strLIZIZ)) {
                            miniWindowShowDurationItem.setFrequency(miniWindowShowDurationItem.getFrequency() + 1);
                            miniWindowShowDurationItem.setShowDurationSum(miniWindowShowDurationItem.getShowDurationSum() + j);
                            arrayList.add(JsonHelper.LJFF(miniWindowShowDurationItem));
                            frequency2 = 1;
                        } else {
                            arrayList.add(JsonHelper.LJFF(miniWindowShowDurationItem));
                        }
                        showDurationSum += miniWindowShowDurationItem.getShowDurationSum();
                        frequency += miniWindowShowDurationItem.getFrequency();
                    }
                    if (frequency2 == 0) {
                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.MiniWindowShowDurationItem(strLIZIZ, j, 1)));
                        showDurationSum += j;
                        frequency++;
                    }
                } else {
                    showDurationSum = 0;
                    for (JsonItemHelper.MiniWindowShowDurationItem miniWindowShowDurationItem2 : listLJ) {
                        String date = miniWindowShowDurationItem2.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(miniWindowShowDurationItem2));
                            showDurationSum += miniWindowShowDurationItem2.getShowDurationSum();
                            frequency2 += miniWindowShowDurationItem2.getFrequency();
                        }
                    }
                    frequency = frequency2;
                }
                if (frequency != 0) {
                    IKevaOrSpHelper iKevaOrSpHelperLJII = UserFeatureInRoomFilter.b.LJII();
                    String string2 = arrayList.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    iKevaOrSpHelperLJII.put("key_mini_window_show_duration", string2);
                    FeatureManager featureManager = FeatureManager.LIZ;
                    Long lValueOf = Long.valueOf(showDurationSum / frequency);
                    FeatureType featureType = FeatureType.DYNAMIC;
                    featureManager.LJIILL("mini_window_show_duration_avg_in_week", lValueOf, featureType);
                    featureManager.LJIILL("mini_window_return_count", Integer.valueOf(frequency), featureType);
                    return;
                }
                return;
            }
            boolean z2 = C08EE.LIZ;
            C08EE.LIZIZ(userFeatureInRoomFilter.a, AFLambdaS320S0000000_22.get$arr$(360));
        }
    }
}
