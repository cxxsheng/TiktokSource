package com.bytedance.android.live.impl.logfilter;

import X.C08EE;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.TimeUtils;
import com.bytedance.android.live.impl.utils.json.JsonHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.android.live.impl.utils.json.JsonItemType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class DeviceFeatureFilter$updateFirstRoomPerformance$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;

    public DeviceFeatureFilter$updateFirstRoomPerformance$1(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, ParseException {
        int frequency;
        long jLIZJ;
        float fFloatValue;
        float fFloatValue2;
        Object objOpt;
        String string;
        Float floatOrNull;
        String string2;
        Float floatOrNull2;
        Float fValueOf;
        String string3;
        Float floatOrNull3;
        float fFloatValue3;
        float fFloatValue4;
        Object objOpt2;
        String string4;
        Float floatOrNull4;
        String string5;
        Float floatOrNull5;
        float fFloatValue5;
        float fFloatValue6;
        Object objOpt3;
        String string6;
        Float floatOrNull6;
        String string7;
        Float floatOrNull7;
        int iOptInt;
        float fFloatValue7;
        float fFloatValue8;
        Object objOpt4;
        String string8;
        Float floatOrNull8;
        String string9;
        Float floatOrNull9;
        ArrayList arrayList = new ArrayList();
        DeviceFeatureFilter deviceFeatureFilter = DeviceFeatureFilter.b;
        String string10 = deviceFeatureFilter.LJI().getString("first_room_performance_data", arrayList.toString());
        if (string10 != null) {
            boolean z = this.a;
            boolean z2 = C08EE.LIZ;
            C08EE.LIZLLL("curTime", AFLambdaS320S0000000_22.get$arr$(338));
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(DeviceFeatureFilter.u);
            List<JsonItemHelper.FirstRoomPerformanceDataItem> listLJ = JsonHelper.LJ(string10, JsonItemType.FIRST_ROOM_PERFORMANCE_DATA_ITEM);
            if (!(listLJ instanceof List)) {
                listLJ = null;
            }
            JSONObject jSONObject = new JSONObject();
            if (listLJ != null) {
                int frequency2 = 0;
                if (z) {
                    if (DeviceFeatureFilter.I == null) {
                        return;
                    }
                    boolean z3 = false;
                    frequency = 0;
                    for (JsonItemHelper.FirstRoomPerformanceDataItem firstRoomPerformanceDataItem : listLJ) {
                        if (Intrinsics.areEqual(firstRoomPerformanceDataItem.getDate(), strLIZIZ)) {
                            int frequency3 = firstRoomPerformanceDataItem.getFrequency();
                            JSONObject jSONObject2 = DeviceFeatureFilter.I;
                            if (jSONObject2 != null) {
                                iOptInt = jSONObject2.optInt("performance_report_count");
                            } else {
                                iOptInt = 0;
                            }
                            firstRoomPerformanceDataItem.setFrequency(frequency3 + iOptInt);
                            for (String str : DeviceFeatureFilter.f5797J) {
                                JSONObject firstRoomPerformanceData = firstRoomPerformanceDataItem.getFirstRoomPerformanceData();
                                if (firstRoomPerformanceData != null) {
                                    Object objOpt5 = firstRoomPerformanceData.opt(str);
                                    if (objOpt5 != null && (string9 = objOpt5.toString()) != null && (floatOrNull9 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string9)) != null) {
                                        fFloatValue7 = floatOrNull9.floatValue();
                                    } else {
                                        fFloatValue7 = 0.0f;
                                    }
                                    JSONObject jSONObject3 = DeviceFeatureFilter.I;
                                    if (jSONObject3 != null && (objOpt4 = jSONObject3.opt(str)) != null && (string8 = objOpt4.toString()) != null && (floatOrNull8 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string8)) != null) {
                                        fFloatValue8 = floatOrNull8.floatValue();
                                    } else {
                                        fFloatValue8 = 0.0f;
                                    }
                                    firstRoomPerformanceData.putOpt(str, Float.valueOf(fFloatValue7 + fFloatValue8));
                                }
                            }
                            arrayList.add(JsonHelper.LJFF(firstRoomPerformanceDataItem));
                            z3 = true;
                        } else {
                            arrayList.add(JsonHelper.LJFF(firstRoomPerformanceDataItem));
                        }
                        for (String str2 : DeviceFeatureFilter.f5797J) {
                            Object objOpt6 = jSONObject.opt(str2);
                            if (objOpt6 != null && (string7 = objOpt6.toString()) != null && (floatOrNull7 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string7)) != null) {
                                fFloatValue5 = floatOrNull7.floatValue();
                            } else {
                                fFloatValue5 = 0.0f;
                            }
                            JSONObject firstRoomPerformanceData2 = firstRoomPerformanceDataItem.getFirstRoomPerformanceData();
                            if (firstRoomPerformanceData2 != null && (objOpt3 = firstRoomPerformanceData2.opt(str2)) != null && (string6 = objOpt3.toString()) != null && (floatOrNull6 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string6)) != null) {
                                fFloatValue6 = floatOrNull6.floatValue();
                            } else {
                                fFloatValue6 = 0.0f;
                            }
                            jSONObject.putOpt(str2, Float.valueOf(fFloatValue5 + fFloatValue6));
                        }
                        frequency += firstRoomPerformanceDataItem.getFrequency();
                    }
                    if (!z3) {
                        JSONObject jSONObject4 = DeviceFeatureFilter.I;
                        if (jSONObject4 != null) {
                            frequency2 = jSONObject4.optInt("performance_report_count");
                        }
                        JsonItemHelper.FirstRoomPerformanceDataItem firstRoomPerformanceDataItem2 = new JsonItemHelper.FirstRoomPerformanceDataItem(strLIZIZ, jSONObject4, frequency2);
                        arrayList.add(JsonHelper.LJFF(firstRoomPerformanceDataItem2));
                        for (String str3 : DeviceFeatureFilter.f5797J) {
                            Object objOpt7 = jSONObject.opt(str3);
                            if (objOpt7 != null && (string5 = objOpt7.toString()) != null && (floatOrNull5 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string5)) != null) {
                                fFloatValue3 = floatOrNull5.floatValue();
                            } else {
                                fFloatValue3 = 0.0f;
                            }
                            JSONObject firstRoomPerformanceData3 = firstRoomPerformanceDataItem2.getFirstRoomPerformanceData();
                            if (firstRoomPerformanceData3 != null && (objOpt2 = firstRoomPerformanceData3.opt(str3)) != null && (string4 = objOpt2.toString()) != null && (floatOrNull4 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string4)) != null) {
                                fFloatValue4 = floatOrNull4.floatValue();
                            } else {
                                fFloatValue4 = 0.0f;
                            }
                            jSONObject.putOpt(str3, Float.valueOf(fFloatValue3 + fFloatValue4));
                        }
                        frequency += firstRoomPerformanceDataItem2.getFrequency();
                    }
                    DeviceFeatureFilter.I = null;
                } else {
                    for (JsonItemHelper.FirstRoomPerformanceDataItem firstRoomPerformanceDataItem3 : listLJ) {
                        String date = firstRoomPerformanceDataItem3.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ, DeviceFeatureFilter.u);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(firstRoomPerformanceDataItem3));
                            for (String str4 : DeviceFeatureFilter.f5797J) {
                                Object objOpt8 = jSONObject.opt(str4);
                                if (objOpt8 != null && (string2 = objOpt8.toString()) != null && (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string2)) != null) {
                                    fFloatValue = floatOrNull2.floatValue();
                                } else {
                                    fFloatValue = 0.0f;
                                }
                                JSONObject firstRoomPerformanceData4 = firstRoomPerformanceDataItem3.getFirstRoomPerformanceData();
                                if (firstRoomPerformanceData4 != null && (objOpt = firstRoomPerformanceData4.opt(str4)) != null && (string = objOpt.toString()) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string)) != null) {
                                    fFloatValue2 = floatOrNull.floatValue();
                                } else {
                                    fFloatValue2 = 0.0f;
                                }
                                jSONObject.putOpt(str4, Float.valueOf(fFloatValue + fFloatValue2));
                            }
                            frequency2 += firstRoomPerformanceDataItem3.getFrequency();
                        }
                    }
                    frequency = frequency2;
                }
                if (frequency != 0) {
                    for (String str5 : DeviceFeatureFilter.f5797J) {
                        FeatureManager featureManager = FeatureManager.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("first_room_");
                        sb.append(str5);
                        sb.append("_in_recent_7_days_avg");
                        String strRelease = StringBuilderCache.release(sb);
                        Object objOpt9 = jSONObject.opt(str5);
                        if (objOpt9 != null && (string3 = objOpt9.toString()) != null && (floatOrNull3 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(string3)) != null) {
                            fValueOf = Float.valueOf(floatOrNull3.floatValue() / frequency);
                        } else {
                            fValueOf = null;
                        }
                        featureManager.LJIILL(strRelease, fValueOf, FeatureType.DYNAMIC);
                    }
                    IKevaOrSpHelper iKevaOrSpHelperLJI = DeviceFeatureFilter.b.LJI();
                    String string11 = arrayList.toString();
                    Intrinsics.checkNotNullExpressionValue(string11, "toString(...)");
                    iKevaOrSpHelperLJI.put("first_room_performance_data", string11);
                    return;
                }
                return;
            }
            C08EE.LIZIZ(deviceFeatureFilter.a, AFLambdaS320S0000000_22.get$arr$(339));
        }
    }
}
