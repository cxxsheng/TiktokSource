package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.MomentFeedContext;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.view.MomentFeedListFragmentPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404600mXv {
    public final MomentFeedListFragmentPanel LIZ;
    public final InterfaceC1403840mWh LIZIZ;
    public final MomentFeedContext LIZJ;

    public C1404600mXv(C1405340mZ7 momentActivityHelper, Fragment feedFragment, MomentFeedListFragmentPanel panel, InterfaceC1403840mWh repo) {
        Intrinsics.checkNotNullParameter(momentActivityHelper, "momentActivityHelper");
        Intrinsics.checkNotNullParameter(feedFragment, "feedFragment");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.LIZ = panel;
        this.LIZIZ = repo;
        this.LIZJ = new MomentFeedContext(momentActivityHelper.LIZJ, panel);
    }
}
