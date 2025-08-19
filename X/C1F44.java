package X;

import X.C1F45;
import Y.AComparatorS78S0000000_25;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.parser.ParseException;

/* renamed from: X.1F44, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F44<Output extends C1F45<Output>> {
    public static C1F45 LIZ(C1F42 c1f42, CharSequence input, C1F45 initialContainer) throws ParseException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(initialContainer, "initialContainer");
        ArrayList arrayList = new ArrayList();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1F43(initialContainer, c1f42, 0));
        while (true) {
            C1F43 c1f43 = (C1F43) CollectionsKt__MutableCollectionsKt.removeLastOrNull(listMutableListOf);
            if (c1f43 == null) {
                if (arrayList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS78S0000000_25(78));
                }
                throw new ParseException(arrayList);
            }
            C1F45 c1f45 = (C1F45) ((C1F45) c1f43.LIZ).copy();
            int iIntValue = c1f43.LIZJ;
            C1F42<Output> c1f422 = c1f43.LIZIZ;
            int size = c1f422.LIZ.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    Object objLIZ = ((InterfaceC2304871F3q) c1f422.LIZ.get(i)).LIZ(input, c1f45, iIntValue);
                    if (objLIZ instanceof Integer) {
                        iIntValue = ((Number) objLIZ).intValue();
                        i++;
                    } else if (objLIZ instanceof C1097040eXr) {
                        arrayList.add(objLIZ);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unexpected parse result: ");
                        sb.append(objLIZ);
                        String strRelease = StringBuilderCache.release(sb);
                        strRelease.toString();
                        throw new IllegalStateException(strRelease);
                    }
                } else if (c1f422.LIZIZ.isEmpty()) {
                    if (iIntValue == ((String) input).length()) {
                        return c1f45;
                    }
                    arrayList.add(new C1097040eXr(iIntValue, new Function0<String>() { // from class: X.1BZ2
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ String invoke() {
                            return "There is more input to consume";
                        }
                    }));
                } else {
                    int size2 = c1f422.LIZIZ.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i2 = size2 - 1;
                            listMutableListOf.add(new C1F43(c1f45, (C1F42) c1f422.LIZIZ.get(size2), iIntValue));
                            if (i2 >= 0) {
                                size2 = i2;
                            }
                        }
                    }
                }
            }
        }
    }
}
