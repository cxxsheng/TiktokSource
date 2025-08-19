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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ztm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918430Ztm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public RunnableC918430Ztm(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws ParseException {
        int i;
        long jLIZJ;
        long jLIZJ2;
        ArrayList arrayList = new ArrayList();
        String string = UserFeatureInRoomFilter.b.LJII().getString("key_gift_show_day_count", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(UserFeatureInRoomFilter.R);
            List<JsonItemHelper.GiftShowDateItem> listLJ = JsonHelper.LJ(string, JsonItemType.GIFT_SHOW_DATE_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                int i2 = 0;
                if (z) {
                    int i3 = 0;
                    for (JsonItemHelper.GiftShowDateItem giftShowDateItem : listLJ) {
                        String date = giftShowDateItem.getDate();
                        if (date != null) {
                            jLIZJ2 = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ2 = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ2, UserFeatureInRoomFilter.R);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(giftShowDateItem));
                            i3++;
                            if (TimeUtils.LIZ(jLIZJ2, UserFeatureInRoomFilter.R) < 7) {
                                i2++;
                            }
                        }
                    }
                    i = i2;
                    i2 = i3;
                } else {
                    i = 0;
                    boolean z2 = false;
                    for (JsonItemHelper.GiftShowDateItem giftShowDateItem2 : listLJ) {
                        if (Intrinsics.areEqual(giftShowDateItem2.getDate(), strLIZIZ)) {
                            z2 = true;
                        }
                        String date2 = giftShowDateItem2.getDate();
                        if (date2 != null) {
                            jLIZJ = TimeUtils.LIZJ(date2);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat3 = TimeUtils.LIZ;
                        if (TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R) < 7) {
                            i++;
                        }
                        if (TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R) < 30) {
                            i++;
                        }
                    }
                    if (!z2) {
                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.WatchLiveDateItem(strLIZIZ)));
                        i++;
                        i2 = 1;
                    }
                }
                FeatureManager featureManager = FeatureManager.LIZ;
                Integer numValueOf = Integer.valueOf(i2);
                FeatureType featureType = FeatureType.DYNAMIC;
                featureManager.LJIILL("gift_show_day_count_in_month", numValueOf, featureType);
                featureManager.LJIILL("gift_show_day_count_in_week", Integer.valueOf(i), featureType);
            }
            IKevaOrSpHelper iKevaOrSpHelperLJII = UserFeatureInRoomFilter.b.LJII();
            String string2 = arrayList.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            iKevaOrSpHelperLJII.put("key_gift_show_day_count", string2);
        }
    }
}
