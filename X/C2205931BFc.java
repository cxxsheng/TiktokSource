package X;

import com.ss.android.ugc.aweme.c2feed.component.FeedPreviewObserveComponent;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;

/* renamed from: X.1BFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205931BFc implements InterfaceC1659860tBd, InterfaceC1670850tTM {
    public final /* synthetic */ FeedPreviewObserveComponent LIZ;

    @Override // X.InterfaceC1659860tBd
    public final boolean canMoveToNext() {
        Boolean boolValueOf;
        C2PreviewViewModel c2PreviewViewModelLJLJI = this.LIZ.LJLJI();
        if (c2PreviewViewModelLJLJI != null) {
            boolValueOf = Boolean.valueOf(c2PreviewViewModelLJLJI.bl1());
        } else {
            boolValueOf = null;
        }
        return !C098S.LIZIZ(boolValueOf);
    }

    public C2205931BFc(FeedPreviewObserveComponent feedPreviewObserveComponent) {
        this.LIZ = feedPreviewObserveComponent;
    }
}
