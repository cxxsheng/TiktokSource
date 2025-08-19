package X;

import android.os.SystemClock;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.manager.PagedCacheManager;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341541GeT {
    public final PagedCacheManager LIZ;
    public final Map<Integer, C2341551GeU> LIZIZ;
    public final Map<Integer, C2341551GeU> LIZJ;

    public final void LIZLLL() {
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((C2341551GeU) ((Map.Entry) it.next()).getValue()).LJ = false;
        }
    }

    public final C2341551GeU LIZIZ(Integer num) {
        return (C2341551GeU) ((LinkedHashMap) this.LIZIZ).get(num);
    }

    public final boolean LIZJ(int i) {
        Object obj = ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(i));
        PagedCacheManager pagedCacheManager = this.LIZ;
        if ((pagedCacheManager != null && pagedCacheManager.LJII(i)) || obj != null) {
            return true;
        }
        return false;
    }

    public C2341541GeT(String uniqueKey) {
        Object obj;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        if (liveLocalLifeViewModelLIZ != null) {
            obj = liveLocalLifeViewModelLIZ.s;
        } else {
            obj = null;
        }
        this.LIZ = obj instanceof PagedCacheManager ? (PagedCacheManager) obj : null;
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
    }

    public final C2341551GeU LIZ(int i) {
        C2341551GeU c2341551GeU = (C2341551GeU) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(i));
        if (c2341551GeU == null) {
            PagedCacheManager pagedCacheManager = this.LIZ;
            if (pagedCacheManager == null || !pagedCacheManager.LJII(i)) {
                return null;
            }
            return (C2341551GeU) ((LinkedHashMap) pagedCacheManager.LJIILLIIL).get(Integer.valueOf(i));
        }
        return c2341551GeU;
    }

    public final void LJ(int i, C2341761Gep c2341761Gep, int i2, int i3, int i4) {
        if (c2341761Gep == null || c2341761Gep.h != 1) {
            return;
        }
        this.LIZIZ.put(Integer.valueOf(i), new C2341551GeU(c2341761Gep, i2, i3, i4));
        if ((i == 1 || i == 5) && i2 == 0) {
            LJFF(i, c2341761Gep, i2, i3, i4);
        }
    }

    public final void LJFF(int i, C2341761Gep pagingResponse, int i2, int i3, int i4) {
        LiveGoodsShelvesResponse liveGoodsShelvesResponse;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(pagingResponse, "pagingResponse");
        C2341551GeU c2341551GeU = new C2341551GeU(pagingResponse, i2, i3, i4);
        this.LIZJ.put(Integer.valueOf(i), c2341551GeU);
        PagedCacheManager pagedCacheManager = this.LIZ;
        if (pagedCacheManager != null && (liveGoodsShelvesResponse = c2341551GeU.LIZ.e) != null && (numValueOf = Integer.valueOf(liveGoodsShelvesResponse.getSelectedTabId())) != null) {
            pagedCacheManager.LJIILLIIL.put(numValueOf, new C2341551GeU(c2341551GeU.LIZ, c2341551GeU.LIZIZ, c2341551GeU.LIZJ, -1));
            pagedCacheManager.LJIIZILJ.put(numValueOf, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }
}
