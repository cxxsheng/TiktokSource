package com.bytedance.android.live.impl.logfilter;

import X.C08EE;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.TimeUtils;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DeviceFeatureFilter$updateStopLiveReasonCount$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;

    public DeviceFeatureFilter$updateStopLiveReasonCount$1(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException, ParseException {
        long jLIZJ;
        int iIntValue;
        int iIntValue2;
        List<Integer> reasonCountList;
        int iIntValue3;
        List<Integer> reasonCountList2;
        ArrayList arrayList = new ArrayList();
        DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
        String string = deviceFeatureFilter.LJI().getString("key_restart_live_alert_show_reason_3456_count", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            String str = this.b;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
            List<JsonItemHelper.StopLiveReasonDataItem> listLJ = JsonHelper.LJ(string, JsonItemType.RESTART_LIVE_ALERT_SHOW_REASON_3_COUNT_ITEM);
            if (!(listLJ instanceof List)) {
                listLJ = null;
            }
            char c = 1;
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(0, 0, 0, 0, 0, 0, 0);
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION, "2", "3", "4", "5", "6"});
            int size = listListOf.size();
            if (listLJ != null) {
                if (!z) {
                    if (str != null) {
                        boolean z2 = false;
                        for (JsonItemHelper.StopLiveReasonDataItem stopLiveReasonDataItem : listLJ) {
                            if (Intrinsics.areEqual(stopLiveReasonDataItem.getDate(), strLIZIZ)) {
                                if (listListOf.contains(str) && (reasonCountList2 = stopLiveReasonDataItem.getReasonCountList()) != null) {
                                    int i = Integer.parseInt(str);
                                    reasonCountList2.set(i, Integer.valueOf(reasonCountList2.get(i).intValue() + 1)).intValue();
                                }
                                arrayList.add(JsonHelper.LJFF(stopLiveReasonDataItem));
                                z2 = true;
                            } else {
                                arrayList.add(JsonHelper.LJFF(stopLiveReasonDataItem));
                            }
                            int i2 = 0;
                            while (i2 < size) {
                                int iIntValue4 = ((Number) listMutableListOf.get(i2)).intValue();
                                List<Integer> reasonCountList3 = stopLiveReasonDataItem.getReasonCountList();
                                if (reasonCountList3 != null) {
                                    iIntValue3 = reasonCountList3.get(i2).intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                listMutableListOf.set(i2, Integer.valueOf(iIntValue4 + iIntValue3));
                                i2++;
                                c = 1;
                            }
                        }
                        if (!z2) {
                            Integer[] numArr = new Integer[7];
                            numArr[0] = 0;
                            numArr[c] = 0;
                            numArr[2] = 0;
                            numArr[3] = 0;
                            numArr[4] = 0;
                            numArr[5] = 0;
                            numArr[6] = 0;
                            JsonItemHelper.StopLiveReasonDataItem stopLiveReasonDataItem2 = new JsonItemHelper.StopLiveReasonDataItem(strLIZIZ, CollectionsKt__CollectionsKt.mutableListOf(numArr));
                            if (listListOf.contains(str) && (reasonCountList = stopLiveReasonDataItem2.getReasonCountList()) != null) {
                                int i3 = Integer.parseInt(str);
                                reasonCountList.set(i3, Integer.valueOf(reasonCountList.get(i3).intValue() + 1)).intValue();
                            }
                            arrayList.add(JsonHelper.LJFF(stopLiveReasonDataItem2));
                            for (int i4 = 0; i4 < size; i4++) {
                                int iIntValue5 = ((Number) listMutableListOf.get(i4)).intValue();
                                List<Integer> reasonCountList4 = stopLiveReasonDataItem2.getReasonCountList();
                                if (reasonCountList4 != null) {
                                    iIntValue2 = reasonCountList4.get(i4).intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                listMutableListOf.set(i4, Integer.valueOf(iIntValue5 + iIntValue2));
                            }
                        }
                    }
                } else {
                    for (JsonItemHelper.StopLiveReasonDataItem stopLiveReasonDataItem3 : listLJ) {
                        String date = stopLiveReasonDataItem3.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(stopLiveReasonDataItem3));
                            for (int i5 = 0; i5 < size; i5++) {
                                int iIntValue6 = ((Number) listMutableListOf.get(i5)).intValue();
                                List<Integer> reasonCountList5 = stopLiveReasonDataItem3.getReasonCountList();
                                if (reasonCountList5 != null) {
                                    iIntValue = reasonCountList5.get(i5).intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                listMutableListOf.set(i5, Integer.valueOf(iIntValue6 + iIntValue));
                            }
                        }
                    }
                }
                IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                String string2 = arrayList.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iKevaOrSpHelperLJI.put("key_restart_live_alert_show_reason_3456_count", string2);
                for (int i6 = 0; i6 < size; i6++) {
                    FeatureManager featureManager = FeatureManager.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("stop_live_reason_");
                    sb.append(i6);
                    sb.append("_count");
                    featureManager.LJIILL(StringBuilderCache.release(sb), listMutableListOf.get(i6), FeatureType.DYNAMIC);
                }
                return;
            }
            boolean z3 = C08EE.LIZ;
            C08EE.LIZLLL(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(343));
        }
    }
}
