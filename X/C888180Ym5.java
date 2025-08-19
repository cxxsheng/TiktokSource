package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder;
import com.ss.android.ugc.aweme.discover.absettings.SearchLeakOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ym5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888180Ym5 implements InterfaceC1351250l9s {
    public final AbstractC888220Ym9<?> a;
    public InterfaceC2264641Ddj b;

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadLatest() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean cannotLoadMore() {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean deleteItemByUid(String str) {
        return false;
    }

    @Override // X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        this.a.getClass();
        return 9;
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean inOriginState() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean init(Fragment p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return this.a.init(p0);
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isDataEmpty() {
        return this.a.isDataEmpty();
    }

    @Override // X.InterfaceC1351250l9s
    public final /* synthetic */ boolean isHasMore() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoadMoreWhileDelete() {
        return true;
    }

    @Override // X.InterfaceC1351250l9s
    public final boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // X.InterfaceC1351250l9s
    public final void request(int i, FeedParam p1, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.request(i, p1, i2, z);
    }

    @Override // X.InterfaceC1351250l9s
    public final Object getViewModel() {
        return this.a;
    }

    @Override // X.InterfaceC1351250l9s
    public final void unInit() {
        if (((Boolean) SearchLeakOptimize.LIZ.getValue()).booleanValue()) {
            this.a.onUnbind();
        }
    }

    public C888180Ym5(AbstractC888220Ym9<?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.a = model;
    }

    @Override // X.InterfaceC1351250l9s
    public final void bindView(InterfaceC2264641Ddj detailFragmentPanel) {
        Intrinsics.checkNotNullParameter(detailFragmentPanel, "detailFragmentPanel");
        this.b = detailFragmentPanel;
        AbstractC888220Ym9<?> abstractC888220Ym9 = this.a;
        abstractC888220Ym9.getClass();
        abstractC888220Ym9.d = detailFragmentPanel;
    }

    public final boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isNewDislikeInteractiveMode()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(Aweme aweme) {
        if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn() || LIZ(aweme)) {
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.b;
            if (interfaceC2264641Ddj instanceof IDetailPageOperatorViewHolder) {
                Intrinsics.checkNotNull(interfaceC2264641Ddj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder");
                ((IDetailPageOperatorViewHolder) interfaceC2264641Ddj).getView().deleteItem(aweme);
            } else {
                if (interfaceC2264641Ddj == null) {
                    return;
                }
                interfaceC2264641Ddj.deleteItem(aweme);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:128:0x01e5, code lost:
    
        if (r1.LLLLLZ() == true) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x018a  */
    @Override // X.InterfaceC1351250l9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean deleteItem(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C888180Ym5.deleteItem(java.lang.String):boolean");
    }
}
