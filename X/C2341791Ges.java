package X;

import android.os.SystemClock;
import androidx.paging.PositionalDataSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ges, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341791Ges implements InterfaceC2341641Ged {
    public final /* synthetic */ C2341711Gek LIZ;
    public final /* synthetic */ PositionalDataSource.LoadInitialCallback<C2342481Gfz> LIZIZ;

    @Override // X.InterfaceC2341641Ged
    public final void onLoadFailed() {
    }

    @Override // X.InterfaceC2341641Ged
    public final void LIZ(C2341741Gen pagingResponse) {
        int selectedTabId;
        Intrinsics.checkNotNullParameter(pagingResponse, "pagingResponse");
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZ.LJFF;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = pagingResponse.e;
        if (liveGoodsShelvesResponse != null) {
            selectedTabId = liveGoodsShelvesResponse.getSelectedTabId();
        } else {
            selectedTabId = -1;
        }
        if (!liveGoodsShelvesViewModel.gl1(selectedTabId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadInitial ByPreloadData but tab changed ");
            sb.append(this.LIZ.LJFF.K.LIZ);
            ALog.e("LiveLocalLifeShelfDataSource", StringBuilderCache.release(sb));
            C2341711Gek c2341711Gek = this.LIZ;
            c2341711Gek.LJ.LIZLLL(pagingResponse, 0, c2341711Gek.LJII, -1);
            return;
        }
        this.LIZ.LJFF.d.postValue(Boolean.FALSE);
        C2341711Gek c2341711Gek2 = this.LIZ;
        c2341711Gek2.LJI = 0;
        c2341711Gek2.LJIIIIZZ = -1;
        c2341711Gek2.LJFF.ml1(SystemClock.elapsedRealtime());
        C2341711Gek c2341711Gek3 = this.LIZ;
        c2341711Gek3.LJIIL(this.LIZIZ, pagingResponse.l, c2341711Gek3.LJI);
    }

    public C2341791Ges(C2341711Gek c2341711Gek, C1AJG c1ajg) {
        this.LIZ = c2341711Gek;
        this.LIZIZ = c1ajg;
    }
}
