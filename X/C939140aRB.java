package X;

import Y.ACallableS409S0100000_22;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.live.LiveOuterService;

/* renamed from: X.0aRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939140aRB extends FeedKtAsyncPresenter {
    public String q;
    public View r;
    public final String s = BottomBarName.SHOW.getNameValue();

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Task.call(new ACallableS409S0100000_22(this, 11), MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        View view = this.r;
        if (view != null) {
            LiveOuterService.LLLLLLIL().LLLLJI(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b9  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel r9) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C939140aRB.LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
