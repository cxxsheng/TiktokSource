package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875160YEt {
    public final RecyclerView LIZ;
    public final C408500FtF LIZIZ;
    public final C0YFP LIZJ;
    public ItemMobParam LIZLLL;
    public SearchUser LJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0YFP, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public C875160YEt(RecyclerView recyclerView, C408500FtF c408500FtF, final Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = recyclerView;
        this.LIZIZ = c408500FtF;
        ?? r3 = new BaseAdapter<SearchCommodityAwemeExtra>() { // from class: X.0YFP
            @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final int getBasicItemCount() {
                int basicItemCount = super.getBasicItemCount();
                if (basicItemCount > 4) {
                    return 4;
                }
                return basicItemCount;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C0YFQ.n;
                Function2<Integer, SearchCommodityAwemeExtra, Unit> onClick2 = onClick;
                C408500FtF c408500FtF2 = this.x.LIZIZ;
                Intrinsics.checkNotNullParameter(onClick2, "onClick");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d31cf, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C0YFQ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, onClick2, c408500FtF2);
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x01c3  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x01f8  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0209  */
            /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) {
                /*
                    Method dump skipped, instructions count: 538
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0YFP.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
        this.LIZJ = r3;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(r3);
    }
}
