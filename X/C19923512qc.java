package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppBannerInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppExpandModuleInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.DraggableMiniAppRecyclerViewAdapter;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19923512qc {
    public List<MiniAppOrderInfo> LIZ = new ArrayList();
    public final List<MiniAppBannerInfo> LIZIZ = new ArrayList();
    public List<MiniAppExpandModuleInfo> LIZJ = new ArrayList();
    public final ArrayList<Integer> LIZLLL = new ArrayList<>();
    public final ArrayList<String> LJ = new ArrayList<>();
    public final ArrayList<String> LJFF = new ArrayList<>();
    public final ArrayList<C19923712qe> LJI = new ArrayList<>();
    public c LJII;

    public final C19923712qe LIZIZ(int i) {
        if (i >= 0 && i < this.LJI.size()) {
            return this.LJI.get(i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findItem,indexOutOfBounds,position = ");
        sb.append(i);
        sb.append(" , size = ");
        sb.append(this.LJI.size());
        BdpLogger.e("MiniAppLandingPageModel", StringBuilderCache.release(sb));
        return null;
    }

    public final int LIZJ(int i) {
        Iterator<C19923712qe> it = this.LJI.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            C19923712qe next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (next.LIZ == i) {
                return i2;
            }
            i2 = i3;
        }
        return -1;
    }

    public final synchronized void LJFF(LandingPageMiniAppInfo miniAppInfo) {
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        c cVar = this.LJII;
        if (cVar != null && (draggableMiniAppRecyclerViewAdapter = cVar.n) != null && (iIndexOf = draggableMiniAppRecyclerViewAdapter.b.indexOf(miniAppInfo)) != -1) {
            draggableMiniAppRecyclerViewAdapter.b.get(iIndexOf).setCollected(miniAppInfo.isCollected());
        }
    }

    public final synchronized void LIZ(LandingPageMiniAppInfo miniAppInfo) {
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter;
        c cVar;
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter2;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        int iLIZJ = LIZJ(1);
        if (iLIZJ == -1) {
            LJ(CollectionsKt__CollectionsJVMKt.listOf(miniAppInfo));
        } else {
            c cVar2 = this.LJII;
            if (cVar2 != null && (draggableMiniAppRecyclerViewAdapter = cVar2.o) != null) {
                draggableMiniAppRecyclerViewAdapter.b.add(0, miniAppInfo);
                if (draggableMiniAppRecyclerViewAdapter.b.size() > 8) {
                    draggableMiniAppRecyclerViewAdapter.notifyItemInserted(0);
                    draggableMiniAppRecyclerViewAdapter.notifyItemRemoved(8);
                    if (draggableMiniAppRecyclerViewAdapter.b.size() == 9 && (cVar = this.LJII) != null) {
                        cVar.notifyItemChanged(iLIZJ);
                    }
                } else {
                    draggableMiniAppRecyclerViewAdapter.notifyItemInserted(0);
                }
            }
        }
        c cVar3 = this.LJII;
        if (cVar3 != null && (draggableMiniAppRecyclerViewAdapter2 = cVar3.n) != null && (iIndexOf = draggableMiniAppRecyclerViewAdapter2.b.indexOf(miniAppInfo)) != -1) {
            draggableMiniAppRecyclerViewAdapter2.b.get(iIndexOf).setCollected(true);
        }
    }

    public final synchronized void LIZLLL(LandingPageMiniAppInfo miniAppInfo) {
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter;
        int iIndexOf;
        DraggableMiniAppRecyclerViewAdapter draggableMiniAppRecyclerViewAdapter2;
        int iIndexOf2;
        Intrinsics.checkNotNullParameter(miniAppInfo, "miniAppInfo");
        c cVar = this.LJII;
        if (cVar != null && (draggableMiniAppRecyclerViewAdapter2 = cVar.o) != null && (iIndexOf2 = draggableMiniAppRecyclerViewAdapter2.b.indexOf(miniAppInfo)) != -1) {
            draggableMiniAppRecyclerViewAdapter2.b.remove(iIndexOf2);
            draggableMiniAppRecyclerViewAdapter2.notifyItemRemoved(iIndexOf2);
            if (draggableMiniAppRecyclerViewAdapter2.b.isEmpty()) {
                int iLIZJ = LIZJ(1);
                this.LJI.remove(iLIZJ);
                this.LJI.remove(iLIZJ);
                c cVar2 = this.LJII;
                if (cVar2 != null) {
                    cVar2.notifyItemRangeRemoved(iLIZJ, 2);
                }
            } else if (draggableMiniAppRecyclerViewAdapter2.b.size() == 8) {
                int iLIZJ2 = LIZJ(1);
                c cVar3 = this.LJII;
                if (cVar3 != null) {
                    cVar3.notifyItemChanged(iLIZJ2);
                }
            }
        }
        c cVar4 = this.LJII;
        if (cVar4 != null && (draggableMiniAppRecyclerViewAdapter = cVar4.n) != null && (iIndexOf = draggableMiniAppRecyclerViewAdapter.b.indexOf(miniAppInfo)) != -1) {
            draggableMiniAppRecyclerViewAdapter.b.get(iIndexOf).setCollected(false);
        }
    }

    public final void LJ(List<LandingPageMiniAppInfo> data) {
        c cVar;
        Intrinsics.checkNotNullParameter(data, "data");
        int iLIZJ = LIZJ(10);
        if (iLIZJ != -1) {
            if (data.isEmpty()) {
                this.LJI.remove(iLIZJ);
                int i = iLIZJ - 1;
                this.LJI.remove(i);
                c cVar2 = this.LJII;
                if (cVar2 != null) {
                    cVar2.notifyItemRangeRemoved(i, 2);
                    return;
                }
                return;
            }
            C19923712qe c19923712qe = this.LJI.get(iLIZJ);
            Intrinsics.checkNotNullExpressionValue(c19923712qe, "get(...)");
            C19923712qe c19923712qe2 = c19923712qe;
            if (!(c19923712qe2 instanceof C19923612qd)) {
                return;
            }
            C19923612qd c19923612qd = (C19923612qd) c19923712qe2;
            int size = c19923612qd.LIZIZ.size();
            int size2 = data.size();
            boolean z = true;
            if (size > 8 ? size2 > 8 || 8 >= size : 8 >= size2) {
                z = false;
            }
            List<LandingPageMiniAppInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) data);
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            c19923612qd.LIZIZ = mutableList;
            c cVar3 = this.LJII;
            if (cVar3 != null) {
                cVar3.notifyItemChanged(iLIZJ);
            }
            if (!z || (cVar = this.LJII) == null) {
                return;
            }
            cVar.notifyItemChanged(iLIZJ - 1);
            return;
        }
        if (data.isEmpty()) {
            return;
        }
        int iLIZJ2 = LIZJ(9);
        if (iLIZJ2 == -1) {
            iLIZJ2 = LIZJ(4);
        }
        int i2 = iLIZJ2 + 1;
        this.LJI.add(i2, c.r);
        this.LJI.add(iLIZJ2 + 2, new C19923612qd(10, CollectionsKt___CollectionsKt.toMutableList((Collection) data)));
        c cVar4 = this.LJII;
        if (cVar4 == null) {
            return;
        }
        cVar4.notifyItemRangeInserted(i2, 2);
    }

    public final void LJI(List<LandingPageMiniAppInfo> data) {
        c cVar;
        Intrinsics.checkNotNullParameter(data, "data");
        int iLIZJ = LIZJ(9);
        if (iLIZJ != -1) {
            if (data.isEmpty()) {
                this.LJI.remove(iLIZJ);
                int i = iLIZJ - 1;
                this.LJI.remove(i);
                c cVar2 = this.LJII;
                if (cVar2 != null) {
                    cVar2.notifyItemRangeRemoved(i, 2);
                    return;
                }
                return;
            }
            C19923712qe c19923712qe = this.LJI.get(iLIZJ);
            Intrinsics.checkNotNullExpressionValue(c19923712qe, "get(...)");
            C19923712qe c19923712qe2 = c19923712qe;
            if (!(c19923712qe2 instanceof C19923612qd)) {
                return;
            }
            C19923612qd c19923612qd = (C19923612qd) c19923712qe2;
            int size = c19923612qd.LIZIZ.size();
            int size2 = data.size();
            boolean z = true;
            if (size > 8 ? size2 > 8 || 8 >= size : 8 >= size2) {
                z = false;
            }
            List<LandingPageMiniAppInfo> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) data);
            Intrinsics.checkNotNullParameter(mutableList, "<set-?>");
            c19923612qd.LIZIZ = mutableList;
            c cVar3 = this.LJII;
            if (cVar3 != null) {
                cVar3.notifyItemChanged(iLIZJ);
            }
            if (!z || (cVar = this.LJII) == null) {
                return;
            }
            cVar.notifyItemChanged(iLIZJ - 1);
            return;
        }
        if (data.isEmpty()) {
            return;
        }
        int iLIZJ2 = LIZJ(4);
        int i2 = iLIZJ2 + 1;
        this.LJI.add(i2, c.q);
        this.LJI.add(iLIZJ2 + 2, new C19923612qd(9, CollectionsKt___CollectionsKt.toMutableList((Collection) data)));
        c cVar4 = this.LJII;
        if (cVar4 == null) {
            return;
        }
        cVar4.notifyItemRangeInserted(i2, 2);
    }
}
