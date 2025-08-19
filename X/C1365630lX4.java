package X;

import Y.AObjectS166S0100000_29;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lX4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365630lX4 extends MomentSyncPresenter {
    public boolean n;

    public C1365630lX4() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        this.n = false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C968603jl c968603jl = this.a.LIZJ;
        if (c968603jl != null) {
            c968603jl.c.observe(fragment, new AObjectS166S0100000_29(this, 77));
        }
    }
}
