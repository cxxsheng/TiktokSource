package com.bytedance.alligator.tools.now.camera.notes;

import X.C1771850w6G;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes.dex */
public final class NotesAudioWaveUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(List waveList) {
        Intrinsics.checkNotNullParameter(waveList, "waveList");
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(LIZ(waveList, 44, (NotesAudioWaveUtils$generatePublishWaveString$resList$1) new Function1<Float, String>() { // from class: com.bytedance.alligator.tools.now.camera.notes.NotesAudioWaveUtils$generatePublishWaveString$resList$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Float f) {
                String str = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(RangesKt___RangesKt.coerceIn((int) (f.floatValue() * 100), 0, 99))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("waveIntToString ");
                sb.append(str);
                C1771850w6G.LIZ("NotesWaveUtils", StringBuilderCache.release(sb));
                return str;
            }
        }), "", null, null, 0, null, null, 62, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generatePublishWaveString ");
        sb.append(strJoinToString$default);
        C1771850w6G.LIZ("NotesWaveUtils", StringBuilderCache.release(sb));
        return strJoinToString$default;
    }

    public static List LIZIZ(int i, List waveList) {
        Intrinsics.checkNotNullParameter(waveList, "waveList");
        List listLIZ = LIZ(waveList, i, (NotesAudioWaveUtils$generatePlayerWave$1) new Function1<Float, Float>() { // from class: com.bytedance.alligator.tools.now.camera.notes.NotesAudioWaveUtils$generatePlayerWave$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Float invoke(Float f) {
                return Float.valueOf(f.floatValue());
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generatePlayerWave ");
        sb.append(waveList);
        sb.append(" -> ");
        sb.append(listLIZ);
        C1771850w6G.LIZ("NotesWaveUtils", StringBuilderCache.release(sb));
        return listLIZ;
    }

    public static List LIZ(List list, int i, Function1 function1) {
        ArrayList arrayList;
        float fFloatValue;
        if (!list.isEmpty() && i > 0) {
            if (list.size() < i) {
                arrayList = new ArrayList();
                int size = i - list.size();
                int size2 = (size / list.size()) + 1;
                int size3 = size % list.size();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    float fFloatValue2 = ((Number) it.next()).floatValue();
                    if (1 <= size2) {
                        int i2 = 1;
                        while (true) {
                            Object objInvoke = function1.invoke(Float.valueOf(fFloatValue2));
                            arrayList.add(objInvoke);
                            if (size3 > 0) {
                                arrayList.add(objInvoke);
                                size3--;
                            }
                            if (i2 != size2) {
                                i2++;
                            }
                        }
                    }
                }
            } else if (list.size() == i) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(function1.invoke(Float.valueOf(((Number) it2.next()).floatValue())));
                }
            } else {
                arrayList = new ArrayList();
                float size4 = list.size() / i;
                Iterator<Integer> it3 = RangesKt___RangesKt.until(0, i).iterator();
                while (it3.hasNext()) {
                    int iNextInt = (int) (((IntIterator) it3).nextInt() * size4);
                    int iCoerceIn = RangesKt___RangesKt.coerceIn(((int) ((r1 - 1) * size4)) + 1, 0, iNextInt);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("waveSubListSampling start ");
                    sb.append(iCoerceIn);
                    sb.append(", end ");
                    sb.append(iNextInt);
                    C1771850w6G.LIZ("NotesWaveUtils", StringBuilderCache.release(sb));
                    if (iCoerceIn == iNextInt) {
                        fFloatValue = ((Number) list.get(iNextInt)).floatValue();
                    } else {
                        fFloatValue = ((Number) list.get(iCoerceIn)).floatValue();
                        Iterator<Integer> it4 = new IntRange(iCoerceIn + 1, iNextInt).iterator();
                        while (it4.hasNext()) {
                            int iNextInt2 = ((IntIterator) it4).nextInt();
                            if (((Number) list.get(iNextInt2)).floatValue() > fFloatValue) {
                                fFloatValue = ((Number) list.get(iNextInt2)).floatValue();
                            }
                        }
                    }
                    arrayList.add(function1.invoke(Float.valueOf(fFloatValue)));
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
