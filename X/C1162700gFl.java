package X;

import com.ss.android.ugc.aweme.bullet.SearchBulletRegister;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchStartupPerfOptExperiment;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* renamed from: X.0gFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162700gFl extends AbstractC1169740gR7<Unit> {
    public WeakReference<SearchResultActivity> e;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchResultLogicInitTask";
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
        SearchResultActivity searchResultActivity;
        WeakReference<SearchResultActivity> weakReference = this.e;
        if (weakReference != null && (searchResultActivity = weakReference.get()) != null) {
            if (SearchStartupPerfOptExperiment.isEnableV3) {
                searchResultActivity.F4();
            }
            SearchBulletRegister.LIZJ();
            this.e = null;
        }
        return Unit.INSTANCE;
    }
}
