package X;

import Y.AFunctionS446S0100000_13;
import com.bytedance.creativex.mediaimport.repository.api.IDataFixedIterator$next$1;
import io.reactivex.Single;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9S, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9S {
    public static <DATA, REGROUP_PARAM> Single<List<DATA>> LIZ(C0M9T<DATA, REGROUP_PARAM> c0m9t) {
        Single<List<DATA>> map = c0m9t.LIZ().map(new AFunctionS446S0100000_13((IDataFixedIterator$next$1) new Function1<Pair<? extends List<Object>, Object>, List<Object>>() { // from class: com.bytedance.creativex.mediaimport.repository.api.IDataFixedIterator$next$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<Object> invoke(Pair<? extends List<Object>, Object> pair) {
                Pair<? extends List<Object>, Object> pair2 = pair;
                Intrinsics.checkNotNullParameter(pair2, "<destruct>");
                return pair2.getFirst();
            }
        }, 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
