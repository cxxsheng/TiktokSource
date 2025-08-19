package X;

import android.os.Bundle;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRP extends C546120LNf implements C0M0O {
    public PublishSubject<C0UTE> C2;

    @Override // X.C546120LNf, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0M0O
    public final PublishSubject<C0UTE> LJJIL() {
        PublishSubject<C0UTE> publishSubject = this.C2;
        if (publishSubject == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jumpReqBehavior");
            return null;
        }
        return publishSubject;
    }

    @Override // X.C0M0O
    public final DmtStatusView getStatusView() {
        DmtStatusView statusViewSafely = getStatusViewSafely(true);
        Intrinsics.checkNotNullExpressionValue(statusViewSafely, "getStatusViewSafely(...)");
        return statusViewSafely;
    }

    @Override // X.C0M0O
    public final void LJJLIIIJJI(boolean z) {
        this.mAdapter.u = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LRP(FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
    }

    @Override // X.C0M0O
    public final int LJJJJZI(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return LLLLIILLL(list);
    }

    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PublishSubject<C0UTE> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.C2 = publishSubjectCreate;
    }
}
