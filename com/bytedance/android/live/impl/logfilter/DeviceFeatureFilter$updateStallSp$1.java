package com.bytedance.android.live.impl.logfilter;

import X.C08EE;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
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
public final class DeviceFeatureFilter$updateStallSp$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public DeviceFeatureFilter$updateStallSp$1(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws ParseException {
        float stallVideoUiRateSum;
        int frequency;
        float stallUiRateSum;
        long jLIZJ;
        ArrayList arrayList = new ArrayList();
        DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
        String string = deviceFeatureFilter.LJI().getString("stall_rate_items", arrayList.toString());
        if (string != null) {
            boolean z = this.a;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
            List<JsonItemHelper.StallRecordItem> listLJ = JsonHelper.LJ(string, JsonItemType.STALL_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                int frequency2 = 0;
                float stallUiRateSum2 = 0.0f;
                if (z) {
                    boolean z2 = false;
                    frequency = 0;
                    stallVideoUiRateSum = 0.0f;
                    stallUiRateSum = 0.0f;
                    for (JsonItemHelper.StallRecordItem stallRecordItem : listLJ) {
                        if (Intrinsics.areEqual(stallRecordItem.getDate(), strLIZIZ)) {
                            synchronized (DeviceFeatureFilter.C) {
                                stallRecordItem.setFrequency(stallRecordItem.getFrequency() + DeviceFeatureFilter.i);
                                stallRecordItem.setStallVideoUiRateSum(stallRecordItem.getStallVideoUiRateSum() + DeviceFeatureFilter.g);
                                DeviceFeatureFilter.g = 0.0f;
                                stallRecordItem.setStallUiRateSum(stallRecordItem.getStallUiRateSum() + DeviceFeatureFilter.h);
                                DeviceFeatureFilter.h = 0.0f;
                                DeviceFeatureFilter.i = 0;
                            }
                            arrayList.add(JsonHelper.LJFF(stallRecordItem));
                            z2 = true;
                        } else {
                            arrayList.add(JsonHelper.LJFF(stallRecordItem));
                        }
                        stallVideoUiRateSum += stallRecordItem.getStallVideoUiRateSum();
                        stallUiRateSum += stallRecordItem.getStallUiRateSum();
                        frequency += stallRecordItem.getFrequency();
                    }
                    if (!z2) {
                        synchronized (DeviceFeatureFilter.C) {
                            arrayList.add(JsonHelper.LJFF(new JsonItemHelper.StallRecordItem(strLIZIZ, DeviceFeatureFilter.g, DeviceFeatureFilter.h, DeviceFeatureFilter.i)));
                            stallVideoUiRateSum += DeviceFeatureFilter.g;
                            DeviceFeatureFilter.g = 0.0f;
                            stallUiRateSum += DeviceFeatureFilter.h;
                            DeviceFeatureFilter.h = 0.0f;
                            frequency += DeviceFeatureFilter.i;
                            DeviceFeatureFilter.i = 0;
                        }
                    }
                } else {
                    stallVideoUiRateSum = 0.0f;
                    for (JsonItemHelper.StallRecordItem stallRecordItem2 : listLJ) {
                        String date = stallRecordItem2.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(stallRecordItem2));
                            stallVideoUiRateSum += stallRecordItem2.getStallVideoUiRateSum();
                            stallUiRateSum2 += stallRecordItem2.getStallUiRateSum();
                            frequency2 += stallRecordItem2.getFrequency();
                        }
                    }
                    frequency = frequency2;
                    stallUiRateSum = stallUiRateSum2;
                }
                if (frequency != 0) {
                    float f = frequency;
                    DeviceFeatureFilter.c = stallVideoUiRateSum / f;
                    DeviceFeatureFilter.d = stallUiRateSum / f;
                    IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                    String string2 = arrayList.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    iKevaOrSpHelperLJI.put("stall_rate_items", string2);
                    return;
                }
                return;
            }
            boolean z3 = C08EE.LIZ;
            C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(342));
        }
    }
}
