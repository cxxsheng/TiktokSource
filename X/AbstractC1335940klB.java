package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1335940klB extends BaseCollectAndRecordFeedPanel {
    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public void A() {
        CheckableImageView checkableImageView = this.C3;
        if (checkableImageView != null) {
            L();
            checkableImageView.LJI();
        }
        this.m4 = 1;
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public void K() {
        CheckableImageView checkableImageView = this.C3;
        if (checkableImageView != null) {
            M();
            checkableImageView.LJI();
        }
        this.m4 = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1335940klB(FeedParam feedParam, Bundle bundle) {
        super(feedParam, bundle);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
    }
}
