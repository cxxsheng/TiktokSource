package X;

import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* renamed from: X.0gFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162690gFk extends AbstractC1169740gR7<Unit> {
    public WeakReference<SearchResultFragment> e;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchResultUiInitTask";
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        return When.IDLE;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.UI_THREAD;
    }

    @Override // X.AbstractC1169740gR7
    public final Unit LJFF() {
        SearchResultFragment searchResultFragment;
        WeakReference<SearchResultFragment> weakReference = this.e;
        if (weakReference != null && (searchResultFragment = weakReference.get()) != null) {
            if (SearchStartupPerfOptExperiment.LIZLLL) {
                searchResultFragment.tX();
            }
            if (SearchStartupPerfOptExperiment.isEnableV3) {
                searchResultFragment.LX();
                searchResultFragment.uX();
                searchResultFragment.XX();
            }
            this.e = null;
        }
        return Unit.INSTANCE;
    }
}
