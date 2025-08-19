package X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.bytedance.android.live.core.utils.IKevaOrSpHelper;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.logfilter.UserFeatureInRoomFilter;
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ztk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC918410Ztk implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Map<String, String> b;

    public RunnableC918410Ztk(boolean z, Map<String, String> map) {
        this.a = z;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() throws ParseException {
        long jLIZJ;
        float f;
        float f2;
        String str;
        ArrayList arrayList = new ArrayList();
        String string = UserFeatureInRoomFilter.b.LJII().getString("definition_sensitivity_count", arrayList.toString());
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        if (string != null) {
            boolean z = this.a;
            Map<String, String> map = this.b;
            SimpleDateFormat simpleDateFormat = TimeUtils.LIZ;
            String strLIZIZ = TimeUtils.LIZIZ(UserFeatureInRoomFilter.R);
            List<JsonItemHelper.DefinitionItem> listLJ = JsonHelper.LJ(string, JsonItemType.DEFINITION_ITEM);
            if ((listLJ instanceof List) && listLJ != null) {
                int i = 1;
                int i2 = 0;
                if (!z) {
                    if (map == null || (str = map.get("definition")) == null) {
                        str = "其他";
                    }
                    int iIndexOf = UserFeatureInRoomFilter.Z.indexOf(str);
                    int iIntValue = ((Number) FeatureManager.LIZ.getFeature("live_watch_duration", 0)).intValue();
                    boolean z2 = false;
                    for (JsonItemHelper.DefinitionItem definitionItem : listLJ) {
                        if (Intrinsics.areEqual(definitionItem.getDate(), strLIZIZ)) {
                            List<Integer> definitionPvList = definitionItem.getDefinitionPvList();
                            if (definitionPvList != null) {
                                definitionPvList.set(iIndexOf, Integer.valueOf(definitionPvList.get(iIndexOf).intValue() + 1));
                                for (int i3 = 0; i3 < definitionPvList.size(); i3++) {
                                    if (i3 == iIndexOf) {
                                        sparseIntArray.put(iIndexOf, definitionPvList.get(iIndexOf).intValue());
                                        sparseIntArray2.put(iIndexOf, sparseIntArray2.get(iIndexOf, i2) + definitionPvList.get(iIndexOf).intValue());
                                    } else {
                                        sparseIntArray.put(i3, definitionPvList.get(i3).intValue());
                                        sparseIntArray2.put(i3, sparseIntArray2.get(i3, i2) + definitionPvList.get(i3).intValue());
                                    }
                                }
                            }
                            List<Long> definitionDurationList = definitionItem.getDefinitionDurationList();
                            if (definitionDurationList != null) {
                                definitionDurationList.set(iIndexOf, Long.valueOf(definitionDurationList.get(iIndexOf).longValue() + iIntValue));
                                for (int i4 = 0; i4 < definitionDurationList.size(); i4++) {
                                    if (i4 == iIndexOf) {
                                        sparseArray.put(iIndexOf, definitionDurationList.get(iIndexOf));
                                        sparseArray2.put(iIndexOf, Long.valueOf(((Number) sparseArray2.get(iIndexOf, 0L)).longValue() + definitionDurationList.get(iIndexOf).longValue()));
                                    } else {
                                        sparseArray.put(i4, definitionDurationList.get(i4));
                                        sparseArray2.put(i4, Long.valueOf(((Number) sparseArray2.get(i4, 0L)).longValue() + definitionDurationList.get(i4).longValue()));
                                    }
                                }
                            }
                            arrayList.add(JsonHelper.LJFF(definitionItem));
                            z2 = true;
                        } else {
                            List<Integer> definitionPvList2 = definitionItem.getDefinitionPvList();
                            if (definitionPvList2 != null) {
                                for (int i5 = 0; i5 < definitionPvList2.size(); i5++) {
                                    sparseIntArray2.put(i5, sparseIntArray2.get(i5, 0) + definitionPvList2.get(i5).intValue());
                                }
                            }
                            List<Long> definitionDurationList2 = definitionItem.getDefinitionDurationList();
                            if (definitionDurationList2 != null) {
                                for (int i6 = 0; i6 < definitionDurationList2.size(); i6++) {
                                    sparseArray2.put(i6, Long.valueOf(((Number) sparseArray2.get(i6, 0L)).longValue() + definitionDurationList2.get(i6).longValue()));
                                }
                            }
                            arrayList.add(JsonHelper.LJFF(definitionItem));
                        }
                        i2 = 0;
                        i = 1;
                    }
                    if (!z2) {
                        Integer[] numArr = new Integer[5];
                        numArr[0] = 0;
                        numArr[i] = 0;
                        numArr[2] = 0;
                        numArr[3] = 0;
                        numArr[4] = 0;
                        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(numArr);
                        Long[] lArr = new Long[5];
                        lArr[0] = 0L;
                        lArr[i] = 0L;
                        lArr[2] = 0L;
                        lArr[3] = 0L;
                        lArr[4] = 0L;
                        List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(lArr);
                        listMutableListOf.set(iIndexOf, Integer.valueOf(i));
                        long j = iIntValue;
                        listMutableListOf2.set(iIndexOf, Long.valueOf(j));
                        arrayList.add(JsonHelper.LJFF(new JsonItemHelper.DefinitionItem(strLIZIZ, listMutableListOf, listMutableListOf2)));
                        sparseIntArray.put(iIndexOf, i);
                        sparseIntArray2.put(iIndexOf, sparseIntArray2.get(iIndexOf, 0) + 1);
                        sparseArray.put(iIndexOf, Long.valueOf(j));
                        sparseArray2.put(iIndexOf, Long.valueOf(((Number) sparseArray2.get(iIndexOf, 0L)).longValue() + j));
                    }
                } else {
                    for (JsonItemHelper.DefinitionItem definitionItem2 : listLJ) {
                        String date = definitionItem2.getDate();
                        if (date != null) {
                            jLIZJ = TimeUtils.LIZJ(date);
                        } else {
                            jLIZJ = 0;
                        }
                        SimpleDateFormat simpleDateFormat2 = TimeUtils.LIZ;
                        long jLIZ = TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R);
                        FeatureManager.LIZ.getClass();
                        if (jLIZ < FeatureManager.LJIIIIZZ) {
                            arrayList.add(JsonHelper.LJFF(definitionItem2));
                            List<Integer> definitionPvList3 = definitionItem2.getDefinitionPvList();
                            if (definitionPvList3 != null) {
                                for (int i7 = 0; i7 < definitionPvList3.size(); i7++) {
                                    sparseIntArray2.put(i7, sparseIntArray2.get(i7, 0) + definitionPvList3.get(i7).intValue());
                                }
                            }
                            List<Long> definitionDurationList3 = definitionItem2.getDefinitionDurationList();
                            if (definitionDurationList3 != null) {
                                for (int i8 = 0; i8 < definitionDurationList3.size(); i8++) {
                                    sparseArray2.put(i8, Long.valueOf(((Number) sparseArray2.get(i8, 0L)).longValue() + definitionDurationList3.get(i8).longValue()));
                                }
                            }
                        }
                        SimpleDateFormat simpleDateFormat3 = TimeUtils.LIZ;
                        if (TimeUtils.LIZ(jLIZJ, UserFeatureInRoomFilter.R) <= 1) {
                            List<Integer> definitionPvList4 = definitionItem2.getDefinitionPvList();
                            if (definitionPvList4 != null) {
                                for (int i9 = 0; i9 < definitionPvList4.size(); i9++) {
                                    sparseIntArray.put(i9, definitionPvList4.get(i9).intValue());
                                }
                            }
                            List<Long> definitionDurationList4 = definitionItem2.getDefinitionDurationList();
                            if (definitionDurationList4 != null) {
                                for (int i10 = 0; i10 < definitionDurationList4.size(); i10++) {
                                    sparseArray.put(i10, definitionDurationList4.get(i10));
                                }
                            }
                        }
                    }
                }
                FeatureManager featureManager = FeatureManager.LIZ;
                int iIntValue2 = ((Number) featureManager.getFeature("preview_show_pv_today", 0)).intValue();
                int iIntValue3 = ((Number) featureManager.getFeature("preview_click_pv_today", 0)).intValue();
                int iIntValue4 = ((Number) featureManager.getFeature("preview_show_pv_week_avg", 0)).intValue();
                int iIntValue5 = ((Number) featureManager.getFeature("preview_show_pv_week_avg", 0)).intValue();
                if (iIntValue2 == 0) {
                    f = iIntValue3 / iIntValue2;
                } else {
                    f = 0.0f;
                }
                if (iIntValue4 == 0) {
                    f2 = iIntValue5 / iIntValue4;
                } else {
                    f2 = 0.0f;
                }
                long jLongValue = 0;
                long jLongValue2 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                do {
                    Object obj = sparseArray.get(i12, 0L);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    jLongValue2 += ((Number) obj).longValue();
                    i13 += sparseIntArray.get(i12, 0);
                    Object obj2 = sparseArray2.get(i12, 0L);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    jLongValue += ((Number) obj2).longValue();
                    i11 += sparseIntArray2.get(i12, 0);
                    FeatureManager featureManager2 = FeatureManager.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("watch_");
                    HashMap<Integer, String> map2 = UserFeatureInRoomFilter.f5806Y;
                    sb.append(map2.get(Integer.valueOf(i12)));
                    sb.append("_pv_today");
                    String strRelease = StringBuilderCache.release(sb);
                    Integer numValueOf = Integer.valueOf(sparseIntArray.get(i12, 0));
                    FeatureType featureType = FeatureType.DYNAMIC;
                    featureManager2.LJIILL(strRelease, numValueOf, featureType);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("watch_");
                    sb2.append(map2.get(Integer.valueOf(i12)));
                    sb2.append("_pv_week");
                    featureManager2.LJIILL(StringBuilderCache.release(sb2), Integer.valueOf(sparseIntArray2.get(i12, 0)), featureType);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("watch_");
                    sb3.append(map2.get(Integer.valueOf(i12)));
                    sb3.append("_duration_today");
                    featureManager2.LJIILL(StringBuilderCache.release(sb3), sparseArray.get(i12, 0L), featureType);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("watch_");
                    sb4.append(map2.get(Integer.valueOf(i12)));
                    sb4.append("_duration_week");
                    featureManager2.LJIILL(StringBuilderCache.release(sb4), sparseArray2.get(i12, 0L), featureType);
                    i12++;
                } while (i12 < 5);
                FeatureManager featureManager3 = FeatureManager.LIZ;
                Integer numValueOf2 = Integer.valueOf(i13);
                FeatureType featureType2 = FeatureType.DYNAMIC_MONITOR;
                featureManager3.LJIILL("watch_pv_today", numValueOf2, featureType2);
                featureManager3.LJIILL("watch_pv_week", Integer.valueOf(i11), featureType2);
                featureManager3.LJIILL("watch_duration_today", Long.valueOf(jLongValue2), featureType2);
                featureManager3.LJIILL("watch_duration_week", Long.valueOf(jLongValue), featureType2);
                List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                List listMutableListOf4 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                float f3 = Float.MIN_VALUE;
                float f4 = Float.MIN_VALUE;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                do {
                    if (i13 != 0 && jLongValue2 != 0 && sparseIntArray.get(i14, 0) != 0) {
                        float fFloatValue = (f * 5) + ((((Number) sparseArray.get(i14, 0L)).floatValue() / jLongValue2) / (sparseIntArray.get(i14, 0) / i13));
                        if (fFloatValue > 0.0f) {
                            double d = fFloatValue;
                            listMutableListOf3.set(i14, Float.valueOf((float) Math.log(d)));
                            FeatureManager featureManager4 = FeatureManager.LIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(UserFeatureInRoomFilter.f5806Y.get(Integer.valueOf(i14)));
                            sb5.append("_sensitivity_score_today");
                            featureManager4.LJIILL(StringBuilderCache.release(sb5), Float.valueOf((float) Math.log(d)), FeatureType.DYNAMIC_MONITOR);
                        }
                        if (fFloatValue > f4) {
                            f4 = fFloatValue;
                            i16 = i14;
                        }
                    }
                    if (i11 != 0 && jLongValue != 0 && sparseIntArray2.get(i14, 0) != 0) {
                        float fFloatValue2 = (5 * f2) + ((((Number) sparseArray2.get(i14, 0L)).floatValue() / jLongValue) / (sparseIntArray2.get(i14, 0) / i11));
                        if (fFloatValue2 > 0.0f) {
                            double d2 = fFloatValue2;
                            listMutableListOf4.set(i14, Float.valueOf((float) Math.log(d2)));
                            FeatureManager featureManager5 = FeatureManager.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(UserFeatureInRoomFilter.f5806Y.get(Integer.valueOf(i14)));
                            sb6.append("_sensitivity_score_week");
                            featureManager5.LJIILL(StringBuilderCache.release(sb6), Float.valueOf((float) Math.log(d2)), FeatureType.DYNAMIC_MONITOR);
                        }
                        if (fFloatValue2 > f3) {
                            f3 = fFloatValue2;
                            i15 = i14;
                        }
                    }
                    i14++;
                } while (i14 < 5);
                FeatureManager featureManager6 = FeatureManager.LIZ;
                Float fValueOf = Float.valueOf(f3);
                FeatureType featureType3 = FeatureType.DYNAMIC_MONITOR;
                featureManager6.LJIILL("max_definition_sensitivity_score_week", fValueOf, featureType3);
                featureManager6.LJIILL("max_definition_sensitivity_score_today", Float.valueOf(f4), featureType3);
                HashMap<Integer, String> map3 = UserFeatureInRoomFilter.f5805X;
                featureManager6.LJIILL("max_sensitivity_definition_week", map3.get(Integer.valueOf(i15)), featureType3);
                featureManager6.LJIILL("max_sensitivity_definition_today", map3.get(Integer.valueOf(i16)), featureType3);
                IKevaOrSpHelper iKevaOrSpHelperLJII = UserFeatureInRoomFilter.b.LJII();
                String string2 = arrayList.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                iKevaOrSpHelperLJII.put("definition_sensitivity_count", string2);
            }
        }
    }
}
