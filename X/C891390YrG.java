package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YrG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891390YrG extends C882720YdH {
    public final C1017840cU7 V;

    @Override // X.C882720YdH, X.C0YJ2
    public final void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        try {
            super.clearData();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "cled", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, X.C0Y8V, X.C0YJ2
    public final void onDestroy() {
        try {
            super.onDestroy();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sea2", "odes", "java/lang/Exception", ProfileManager.VERSION);
            LLLZLL(this, e);
        }
    }

    @Override // X.C882720YdH, X.C0Y8V, X.C0YJ2
    public final void onPause() {
        try {
            super.onPause();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "opau", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, X.C0Y8V, X.C0YJ2
    public final void onResume() {
        try {
            super.onResume();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        try {
            return super.getBasicItemViewType(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "gbas3itvty", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
            return 0;
        }
    }

    @Override // X.C882720YdH, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            super.onAttachedToRecyclerView(recyclerView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "oatt1trec8v", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        try {
            if (viewHolder instanceof C891450YrM) {
                return;
            }
            super.onBindFooterViewHolder(viewHolder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "obifoovhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return super.onCreateFooterViewHolder(parent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "ocfoovhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
            int i = C891450YrM.a;
            return C891440YrL.LIZ(parent);
        }
    }

    @Override // X.C882720YdH, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            super.onDetachedFromRecyclerView(recyclerView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "odet2frec8v", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewAttachedToWindow(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "ovatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewDetachedFromWindow(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "ovdet2fwi", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewRecycled(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "ovrec7", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    public static boolean LLLZLZ(List list) {
        Aweme aweme;
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) it.next();
                if (baseFlowFeed.getFeedType() == 1 && (baseFlowFeed.getAweme() == null || (aweme = baseFlowFeed.getAweme()) == null || aweme.getAid() == null)) {
                    it.remove();
                }
            }
            if (list.size() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZ(List<SearchAwemeFeed> list) {
        try {
            if (!LLLZLZ(list)) {
                super.LLLLZ(list);
                return;
            }
            throw new IllegalStateException("视频垂搜过滤异常之后的list为空");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "sedaflolat", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<SearchAwemeFeed> list) {
        try {
            if (!LLLZLZ(list)) {
                super.LLLLZI(list);
                return;
            }
            throw new IllegalStateException("视频垂搜过滤异常之后的list为空");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "sedaflomor", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.C882720YdH, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<SearchAwemeFeed> list) {
        try {
            if (!LLLZLZ(list)) {
                super.setData(list);
                return;
            }
            throw new IllegalStateException("视频垂搜过滤异常之后的list为空");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "sed", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    public static void LLLZLL(final C891390YrG c891390YrG, Throwable th) {
        c891390YrG.getClass();
        C0Z5W c0z5wLIZ = C888730Ymy.LIZ(c891390YrG.hashCode(), C888370YmO.class);
        c0z5wLIZ.LJFF();
        final Function1 function1 = null;
        c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0YrI
            @Override // X.C0Z5Y
            public final void LIZIZ(Throwable e) {
                C1017840cU7 c1017840cU7;
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<Throwable, Unit> function12 = function1;
                if (function12 == null) {
                    if ((e instanceof Exception) && (c1017840cU7 = c891390YrG.V) != null) {
                        c1017840cU7.showLoadError((Exception) e);
                        return;
                    }
                    return;
                }
                function12.invoke(e);
            }
        });
        c0z5wLIZ.LIZLLL(th);
    }

    @Override // X.C882720YdH, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        try {
            if (viewHolder instanceof C891450YrM) {
                return;
            }
            super.onBindBasicViewHolder(viewHolder, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "obibas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return super.onCreateBasicViewHolder(parent, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea2", "ocbas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZLL(this, th);
            int i2 = C891450YrM.a;
            return C891440YrL.LIZ(parent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C891390YrG(C1017840cU7 c1017840cU7, String str, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl<AbstractC874350YBq> interfaceC869940Xxl, int i, int i2, InterfaceC872300Y3t interfaceC872300Y3t, SearchResultParam searchResultParam, C0YWK loadMoreFunction) {
        super(c1017840cU7, str, interfaceC1477705jg, interfaceC869940Xxl, i2, interfaceC872300Y3t, searchResultParam);
        Intrinsics.checkNotNullParameter(loadMoreFunction, "loadMoreFunction");
        this.V = c1017840cU7;
    }
}
