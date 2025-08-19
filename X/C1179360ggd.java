package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;

/* renamed from: X.0ggd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179360ggd {
    public final /* synthetic */ ECSearchResultFragment LIZ;

    public final RecyclerView LIZ() {
        ECSearchResultListPresenter eCSearchResultListPresenter;
        if (!this.LIZ.isAdded() || (eCSearchResultListPresenter = this.LIZ.z) == null) {
            return null;
        }
        return eCSearchResultListPresenter.b;
    }

    public C1179360ggd(ECSearchResultFragment eCSearchResultFragment) {
        this.LIZ = eCSearchResultFragment;
    }
}
