package X;

import com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yi5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1872180yi5 implements InterfaceC1868450yc4 {
    public static final C1872180yi5 LIZ = new C1872180yi5();

    @Override // X.InterfaceC1868450yc4
    public final List<Pair<String, Double>> call(List<? extends Pair<String, ? extends Object>> valueArray) {
        Double dValueOf;
        Intrinsics.checkNotNullParameter(valueArray, "valueArray");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(valueArray, 10));
        for (Pair<String, ? extends Object> pair : valueArray) {
            String first = pair.getFirst();
            TempoUnit tempoUnitLIZIZ = C1872210yi8.LIZIZ(pair.getSecond(), AFLambdaS395S0000000_37.get$arr$(27));
            if (tempoUnitLIZIZ != null) {
                dValueOf = Double.valueOf(tempoUnitLIZIZ.LIZ);
            } else {
                dValueOf = null;
            }
            arrayList.add(TuplesKt.to(first, dValueOf));
        }
        return arrayList;
    }
}
