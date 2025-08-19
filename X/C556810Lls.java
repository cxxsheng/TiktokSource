package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556810Lls extends CompilationFlow {
    @Override // com.ss.android.ugc.aweme.mix.api.CompilationFlow
    /* renamed from: Sl1 */
    public final FlowAwemeSet ql1() {
        return new C02TW(0);
    }

    @Override // com.ss.android.ugc.aweme.mix.api.CompilationFlow, com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel
    public final C554370Lhw ql1() {
        return new C02TW(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C556810Lls(String mixId, Aweme aweme) {
        super(mixId, null, 0L, CollectionsKt__CollectionsKt.mutableListOf(aweme), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 52);
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        Object value = ol1().getValue();
        Intrinsics.checkNotNull(value);
        C554370Lhw c554370Lhw = (C554370Lhw) value;
        Intrinsics.checkNotNull(c554370Lhw, "null cannot be cast to non-null type com.ss.android.ugc.aweme.mix.recommend_mix2btn.RecommendMixFlowAwemeSet");
        ((C02TW) c554370Lhw).LJ = aweme;
    }
}
