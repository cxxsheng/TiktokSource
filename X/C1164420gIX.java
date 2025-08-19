package X;

import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchKeyboardStartupOptExperiment;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* renamed from: X.0gIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164420gIX extends AbstractC1169740gR7<Unit> {
    public WeakReference<SearchIntermediateFragment<?>> e;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchIntermediateViewCreateTask";
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.UI_THREAD;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        SearchKeyboardStartupOptExperiment.Config config = SearchKeyboardStartupOptExperiment.getConfig();
        if (config != null && config.getEnableKeyboardTaskOptimize()) {
            return When.SEARCH_PAGE_BOOT_KEYBOARD_ON_FOCUS;
        }
        return When.SEARCH_PAGE_BOOT_BULLET_VIEW_ON_CREATE;
    }

    @Override // X.AbstractC1169740gR7
    public final Unit LJFF() {
        SearchIntermediateFragment<?> searchIntermediateFragment;
        SearchIntermediateFragment<?> searchIntermediateFragment2;
        C1163270gGg.LIZ("internalCall: SearchIntermediateViewCreateTask");
        WeakReference<SearchIntermediateFragment<?>> weakReference = this.e;
        if (weakReference != null && (searchIntermediateFragment = weakReference.get()) != null) {
            WeakReference<SearchIntermediateFragment<?>> weakReference2 = this.e;
            if (weakReference2 != null && (searchIntermediateFragment2 = weakReference2.get()) != null && searchIntermediateFragment2.isAdded()) {
                searchIntermediateFragment.SV();
            }
            this.e = null;
        }
        return Unit.INSTANCE;
    }
}
