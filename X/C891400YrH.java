package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891400YrH extends C890200YpL {
    public Function0<Unit> N;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        try {
            super.clearData();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "cled", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<SearchUser> list) {
        try {
            super.LLLLZI(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "sedaflomor", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.C890200YpL, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        try {
            return super.getBasicItemViewType(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "gbas3itvty", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
            return 0;
        }
    }

    @Override // X.C890200YpL, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            super.onAttachedToRecyclerView(recyclerView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "oatt1trec8v", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        try {
            if (viewHolder instanceof C891450YrM) {
                return;
            }
            super.onBindFooterViewHolder(viewHolder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "obifoovhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return super.onCreateFooterViewHolder(parent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "ocfoovhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
            int i = C891450YrM.a;
            return C891440YrL.LIZ(parent);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            super.onDetachedFromRecyclerView(recyclerView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "odet2frec8v", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC882860YdV, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewAttachedToWindow(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "ovatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewDetachedFromWindow(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "ovdet2fwi", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.C890200YpL, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewRecycled(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "ovrec7", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.C890200YpL, X.AbstractC882860YdV, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<SearchUser> list) {
        try {
            super.setData(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "sed", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    public static void LLLZIL(final C891400YrH c891400YrH, Throwable th) {
        c891400YrH.getClass();
        C0Z5W c0z5wLIZ = C888730Ymy.LIZ(c891400YrH.hashCode(), C888370YmO.class);
        c0z5wLIZ.LJFF();
        final Function1 function1 = null;
        c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0YrJ
            @Override // X.C0Z5Y
            public final void LIZIZ(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<Throwable, Unit> function12 = function1;
                if (function12 == null) {
                    Function0<Unit> function0 = c891400YrH.N;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                function12.invoke(e);
            }
        });
        c0z5wLIZ.LIZLLL(th);
    }

    @Override // X.C890200YpL, X.AbstractC882860YdV, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        try {
            if (viewHolder instanceof C891450YrM) {
                return;
            }
            super.onBindBasicViewHolder(viewHolder, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "obibas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return super.onCreateBasicViewHolder(parent, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea6", "ocbas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
            int i2 = C891450YrM.a;
            return C891440YrL.LIZ(parent);
        }
    }

    public C891400YrH(SearchResultParam searchResultParam, ISearchKeywordContract$IKeywordPresenter iSearchKeywordContract$IKeywordPresenter, C0YRG c0yrg, C0YWK c0ywk, RecyclerView recyclerView, DynamicDocument dynamicDocument) {
        super(searchResultParam, iSearchKeywordContract$IKeywordPresenter, c0yrg, c0ywk, recyclerView, dynamicDocument);
    }
}
