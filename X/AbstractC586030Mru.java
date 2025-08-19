package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC586030Mru implements ECHybridNetworkTask.Callback {
    public final String LIZ;
    public final /* synthetic */ ECMallFeed LIZIZ;

    public abstract void LIZ(String str, Throwable th);

    public abstract void LJFF(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2);

    public AbstractC586030Mru(ECMallFeed eCMallFeed, String fetchType) {
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        this.LIZIZ = eCMallFeed;
        this.LIZ = fetchType;
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZIZ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str, String str2, boolean z) {
        C582800Mmh.LIZJ(str, str2, eCHybridNetworkVO);
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestVO, "requestVO");
        if (!this.LIZIZ.LIZIZ.isAttached()) {
            return;
        }
        LJFF(requestVO, apiKey, result);
        if (Intrinsics.areEqual(apiKey, "favorite_feed")) {
            if (this.LIZIZ.LJIILIIL() || this.LIZIZ.LJIIJJI() != null || this.LIZIZ.LJIILL()) {
                ECMallFeed eCMallFeed = this.LIZIZ;
                QmiHandler.removeCallbacks2(eCMallFeed.LJIIZILJ, eCMallFeed.LLIILII);
            }
            C587290Mtw c587290Mtw = this.LIZIZ.LJJJJZI;
            if (c587290Mtw != null) {
                c587290Mtw.LIZ(!r0.LJJJIL);
            }
            this.LIZIZ.LJJJZ();
        } else {
            InterfaceC586000Mrr interfaceC586000Mrr = this.LIZIZ.LJIILJJIL;
            if (interfaceC586000Mrr != null) {
                interfaceC586000Mrr.LIZJ(this.LIZ, apiKey, result, true);
            }
        }
        this.LIZIZ.LJJIJIIJIL(apiKey, result, null);
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("guess you like success api key: ");
        sb.append(apiKey);
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
    public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z) {
        Map<String, Object> mapLIZIZ;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        if (this.LIZIZ.LJIILIIL() || this.LIZIZ.LJIIJJI() != null || this.LIZIZ.LJIILL()) {
            ECMallFeed eCMallFeed = this.LIZIZ;
            QmiHandler.removeCallbacks2(eCMallFeed.LJIIZILJ, eCMallFeed.LLIILII);
        }
        if (!this.LIZIZ.LIZIZ.isAttached()) {
            return;
        }
        Map<String, String> mapLIZ = null;
        if (Intrinsics.areEqual(apiKey, "favorite_feed")) {
            this.LIZIZ.LJJJZ();
            C587290Mtw c587290Mtw = this.LIZIZ.LJJJJZI;
            if (c587290Mtw != null) {
                c587290Mtw.LIZ(false);
            }
            InterfaceC586000Mrr interfaceC586000Mrr = this.LIZIZ.LJIILJJIL;
            if (interfaceC586000Mrr != null) {
                interfaceC586000Mrr.LIZLLL(this.LIZ, false, null, null);
            }
        } else {
            InterfaceC586000Mrr interfaceC586000Mrr2 = this.LIZIZ.LJIILJJIL;
            if (interfaceC586000Mrr2 != null) {
                interfaceC586000Mrr2.LIZJ(this.LIZ, apiKey, null, false);
            }
        }
        LIZ(apiKey, t2);
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreFetch error api key: ");
        sb.append(apiKey);
        sb.append(", error: ");
        sb.append(t2.getMessage());
        ECMallLogUtil.LIZIZ(c588560Mvz, StringBuilderCache.release(sb));
        if (eCHybridNetworkVO != null) {
            mapLIZIZ = eCHybridNetworkVO.LIZIZ();
            mapLIZ = eCHybridNetworkVO.LIZ();
        } else {
            mapLIZIZ = null;
        }
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        RunnableC586040Mrv runnableC586040Mrv = new RunnableC586040Mrv("fetch guess you like failed", mapLIZIZ, apiKey, mapLIZ);
        eCHybrid.getClass();
        ECHybrid.LJFF(runnableC586040Mrv);
    }
}
