package X;

import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationAddKeywordsPanelScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class RunnableC1303104wc implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AICreationAddKeywordsPanelScene a;

    public RunnableC1303104wc(AICreationAddKeywordsPanelScene aICreationAddKeywordsPanelScene) {
        this.a = aICreationAddKeywordsPanelScene;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPagerBottomSheetBehavior<?> viewPagerBottomSheetBehavior = this.a.d;
        if (viewPagerBottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelBehavior");
            viewPagerBottomSheetBehavior = null;
        }
        viewPagerBottomSheetBehavior.setState(5);
    }
}
