package X;

import com.bytedance.jedi.model.merge.MergeStrategy$BatchMerge$1;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS425S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15F7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15F7<K, V, K1, V1> extends C15F9<K, V, K1, V1> {
    public Function1<? super V, ? extends List<? extends Pair<? extends K1, ? extends V1>>> LIZIZ;
    public final Function2<? super V1, ? super V1, ? extends V1> LIZJ;

    public C15F7() {
        this(null);
    }

    public C15F7(Object obj) {
        MergeStrategy$BatchMerge$1 batch = (MergeStrategy$BatchMerge$1) new Function1<Object, List<? extends Pair<Object, Object>>>() { // from class: com.bytedance.jedi.model.merge.MergeStrategy$BatchMerge$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends Pair<Object, Object>> invoke(Object obj2) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        };
        AFLambdaS425S0000000_12 merge = AFLambdaS425S0000000_12.get$arr$(3);
        Intrinsics.checkNotNullParameter(batch, "batch");
        Intrinsics.checkNotNullParameter(merge, "merge");
        this.LIZIZ = batch;
        this.LIZJ = merge;
    }
}
