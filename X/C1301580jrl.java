package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.model.MixList;
import com.ss.android.ugc.aweme.mix.playback.MixPlaybackViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jrl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301580jrl extends AbstractC1023460cdB<Aweme, MixList> {
    public final MixPlaybackViewModel a;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return null;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public C1301580jrl(MixPlaybackViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
    }
}
