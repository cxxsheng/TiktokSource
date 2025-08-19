package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LynxTopbarData;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.PagedCacheManager;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GeV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341561GeV {
    public final PagedCacheManager LIZ;
    public final Map<Integer, C2341571GeW> LIZIZ;
    public C2341571GeW LIZJ;

    public final C2341571GeW LIZ() {
        C2341571GeW c2341571GeW = this.LIZJ;
        if (c2341571GeW == null) {
            PagedCacheManager pagedCacheManager = this.LIZ;
            if (pagedCacheManager == null || !pagedCacheManager.LJI()) {
                return null;
            }
            return pagedCacheManager.LJIILLIIL;
        }
        return c2341571GeW;
    }

    public final void LIZIZ() {
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((C2341571GeW) ((Map.Entry) it.next()).getValue()).LJ = false;
        }
    }

    public C2341561GeV(String uniqueKey) {
        Object obj;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            obj = liveLocalLifeViewModelLIZ.s;
        } else {
            obj = null;
        }
        this.LIZ = obj instanceof PagedCacheManager ? (PagedCacheManager) obj : null;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LIZLLL(C2341741Gen pagingResponse, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(pagingResponse, "pagingResponse");
        C2341571GeW c2341571GeW = new C2341571GeW(pagingResponse, i, i2, i3);
        PagedCacheManager pagedCacheManager = this.LIZ;
        if (pagedCacheManager != null) {
            pagedCacheManager.LJIILLIIL = new C2341571GeW(c2341571GeW.LIZ, c2341571GeW.LIZIZ, c2341571GeW.LIZJ, -1);
            pagedCacheManager.LJIIIIZZ = SystemClock.elapsedRealtime();
        }
        this.LIZJ = c2341571GeW;
    }

    public final void LIZJ(int i, C2341741Gen c2341741Gen, int i2, int i3, int i4) {
        LynxTopbarData lynxTopbarData;
        if (c2341741Gen == null || c2341741Gen.h != 1) {
            return;
        }
        this.LIZIZ.put(Integer.valueOf(i), new C2341571GeW(c2341741Gen, i2, i3, i4));
        Lazy lazy = ShelfDefaultTabManager.LIZ;
        LiveGoodsShelvesResponse liveGoodsShelvesResponse = c2341741Gen.e;
        if (liveGoodsShelvesResponse != null) {
            lynxTopbarData = liveGoodsShelvesResponse.getLynxTopbarData();
        } else {
            lynxTopbarData = null;
        }
        if (i == ShelfDefaultTabManager.LIZ(lynxTopbarData) && i2 == 0) {
            LIZLLL(c2341741Gen, i2, i3, i4);
        }
    }
}
