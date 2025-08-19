package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.CharsKt;

/* renamed from: X.03WH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WH {
    public static final String LIZIZ() {
        Random.Default r7 = Random.Default;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            int iNextInt = r7.nextInt(0, 16);
            CharsKt.checkRadix(16);
            String string = Integer.toString(iNextInt, 16);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
        }
        sb.append('-');
        int i2 = 0;
        do {
            int iNextInt2 = r7.nextInt(0, 16);
            CharsKt.checkRadix(16);
            String string2 = Integer.toString(iNextInt2, 16);
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            sb.append(string2);
            i2++;
        } while (i2 < 4);
        sb.append("-4");
        int i3 = 0;
        do {
            int iNextInt3 = r7.nextInt(0, 16);
            CharsKt.checkRadix(16);
            String string3 = Integer.toString(iNextInt3, 16);
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            sb.append(string3);
            i3++;
        } while (i3 < 3);
        sb.append('-');
        int iNextInt4 = r7.nextInt(8, 16);
        CharsKt.checkRadix(16);
        String string4 = Integer.toString(iNextInt4, 16);
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        sb.append(string4);
        int i4 = 0;
        do {
            int iNextInt5 = r7.nextInt(0, 16);
            CharsKt.checkRadix(16);
            String string5 = Integer.toString(iNextInt5, 16);
            Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
            sb.append(string5);
            i4++;
        } while (i4 < 3);
        sb.append('-');
        int i5 = 0;
        do {
            int iNextInt6 = r7.nextInt(0, 16);
            CharsKt.checkRadix(16);
            String string6 = Integer.toString(iNextInt6, 16);
            Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
            sb.append(string6);
            i5++;
        } while (i5 < 12);
        String string7 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
        return string7;
    }

    public static final Map<String, String> LIZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(value);
            linkedHashMap2.put(key, value);
        }
        return linkedHashMap2;
    }
}
