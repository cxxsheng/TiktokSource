package X;

import Y.AObjectS166S0100000_29;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0lX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365650lX6 extends MomentSyncPresenter {
    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final boolean V() {
        return true;
    }

    public C1365650lX6() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C968603jl c968603jl = this.a.LIZJ;
        if (c968603jl != null) {
            c968603jl.b.observe(fragment, new AObjectS166S0100000_29(this, 78));
        }
    }

    @Subscribe
    public final void onNotSeeHimMomentFeedEvent(C958530awS event) {
        VideoItemParams videoItemParams;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.LIZ) && (videoItemParams = this.h) != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
            iFeedDataContextFeedDataContext.LJIILIIL(event.LIZ, "none");
        }
    }
}
