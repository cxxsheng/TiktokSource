package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C546120LNf extends C0LMC {
    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // X.C0LMC
    public void g() {
        AbstractC1353760lDv abstractC1353760lDv;
        Fragment fragment = getFragment();
        if ((fragment instanceof AbstractC1353760lDv) && (abstractC1353760lDv = (AbstractC1353760lDv) fragment) != null && abstractC1353760lDv.T) {
            LLLZI(false);
        }
    }

    @Override // X.C0LMC
    public final void LLLLLLL(Aweme aweme) {
        super.LLLLLLL(aweme);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C546120LNf(FeedParam feedParam) {
        super(feedParam);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
    }
}
