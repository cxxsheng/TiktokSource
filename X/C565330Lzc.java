package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.detailfeed.TeenAlbumDetailFeedParam;
import com.ss.android.ugc.aweme.compliance.protection.teenintropage.episode.TeenEpisodeBottomDialogFragment;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565330Lzc extends RecyclerView.Adapter<C565340Lzd> {
    public final TeenEpisodeBottomDialogFragment a;
    public final IDetailFeedContext<TeenAlbumDetailFeedParam> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        IDetailDataContext iDetailDataContextDataContext;
        DetailDataEvent detailDataEventCurrentData;
        List<Aweme> data;
        IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext = this.b;
        if (iDetailFeedContext != null && (iDetailDataContextDataContext = iDetailFeedContext.dataContext()) != null && (detailDataEventCurrentData = iDetailDataContextDataContext.currentData()) != null && (data = detailDataEventCurrentData.getData()) != null) {
            return data.size();
        }
        return 0;
    }

    public C565330Lzc(TeenEpisodeBottomDialogFragment fragment, IDetailFeedContext<TeenAlbumDetailFeedParam> iDetailFeedContext) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = iDetailFeedContext;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a6d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C565340Lzd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x013e A[PHI: r0
      0x013e: PHI (r0v49 int) = (r0v35 int), (r0v50 int) binds: [B:99:0x01fa, B:75:0x013c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C565330Lzc.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
