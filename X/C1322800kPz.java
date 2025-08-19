package X;

import com.bytedance.ies.xbridge.model.results.XBaseResultModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322800kPz extends XBaseResultModel {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZ;
    public final Number LIZIZ;

    @Override // com.bytedance.ies.xbridge.model.results.XBaseResultModel
    public final List<String> provideResultList() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"currentState", "delayEffectState"});
    }

    public C1322800kPz(Number delayEffectState, boolean z) {
        Intrinsics.checkNotNullParameter(delayEffectState, "delayEffectState");
        this.LIZ = z;
        this.LIZIZ = delayEffectState;
    }
}
