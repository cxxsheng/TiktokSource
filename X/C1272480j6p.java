package X;

import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager$threadAdjustLog$1;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272480j6p extends AbstractC1268410j0G {
    public final int LIZ;
    public final List<C1275930jCO> LIZIZ;

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        ThreadPriorityManager$threadAdjustLog$1 threadPriorityManager$threadAdjustLog$1 = ThreadPriorityManager.LIZ;
        ThreadPriorityManager.LIZIZ(this.LIZ, this.LIZIZ);
        return 0;
    }

    public C1272480j6p(String threadConfig, int i) {
        Intrinsics.checkNotNullParameter(threadConfig, "threadConfig");
        this.LIZ = i;
        List<C1275930jCO> listLIZ = C1275950jCQ.LIZ(threadConfig);
        this.LIZIZ = listLIZ == null ? CollectionsKt__CollectionsKt.emptyList() : listLIZ;
    }
}
