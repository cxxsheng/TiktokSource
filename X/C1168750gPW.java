package X;

import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.helper.SearchIntermediatePreloadHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import kotlin.Lazy;
import kotlin.Unit;

/* renamed from: X.0gPW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168750gPW extends AbstractC1169740gR7<Unit> {
    public SearchEnterParam e;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchIntermediateLynxEngineTask";
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.UI_THREAD;
    }

    @Override // X.AbstractC1169740gR7
    public final Unit LJFF() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#LynxEngineTask");
        }
        try {
            Lazy lazy = SearchIntermediatePreloadHelper.LIZ;
            SearchIntermediatePreloadHelper.LIZ(this.e, "search_task");
            return Unit.INSTANCE;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#LynxEngineTask");
            }
        }
    }
}
