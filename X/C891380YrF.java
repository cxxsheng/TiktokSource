package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.helper.MusicPlayHelper;
import com.ss.android.ugc.aweme.discover.model.SearchMusic;
import com.ss.android.ugc.aweme.keyword.ISearchKeywordContract$IKeywordPresenter;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891380YrF extends C890260YpR {
    public Function0<Unit> M;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        try {
            super.clearData();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "cled", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<SearchMusic> list) {
        try {
            super.LLLLZI(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "sedaflomor", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.C890260YpR, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        try {
            return super.getBasicItemViewType(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "gbas3itvty", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
            return 0;
        }
    }

    @Override // X.C890260YpR, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        try {
            super.onAttachedToRecyclerView(recyclerView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "oatt1trec8v", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "obifoovhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return super.onCreateFooterViewHolder(parent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "ocfoovhol", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "odet2frec8v", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC882860YdV, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewAttachedToWindow(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "ovatt1twi", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewDetachedFromWindow(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "ovdet2fwi", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.C890260YpR, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            super.onViewRecycled(holder);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "ovrec7", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.C890260YpR, X.AbstractC882860YdV, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<? extends SearchMusic> list) {
        try {
            super.setData(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "sed", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    public static void LLLZIL(final C891380YrF c891380YrF, Throwable th) {
        c891380YrF.getClass();
        C0Z5W c0z5wLIZ = C888730Ymy.LIZ(c891380YrF.hashCode(), C888370YmO.class);
        c0z5wLIZ.LJFF();
        final Function1 function1 = null;
        c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0YrK
            @Override // X.C0Z5Y
            public final void LIZIZ(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function1<Throwable, Unit> function12 = function1;
                if (function12 == null) {
                    Function0<Unit> function0 = c891380YrF.M;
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

    @Override // X.C890260YpR, X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return super.LLLLZLLIL(i, parent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "ocitvhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
            int i2 = C891450YrM.a;
            return C891440YrL.LIZ(parent);
        }
    }

    @Override // X.C890260YpR, X.AbstractC882860YdV, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            if (holder instanceof C891450YrM) {
                return;
            }
            super.onBindBasicViewHolder(holder, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "obibas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            return super.onCreateBasicViewHolder(parent, i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ada.sea4", "ocbas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            LLLZIL(this, th);
            int i2 = C891450YrM.a;
            return C891440YrL.LIZ(parent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C891380YrF(MusicPlayHelper musicPlayHelper, SearchResultParam searchResultParam, ISearchKeywordContract$IKeywordPresenter keywordReader, C0YWK c0ywk, RecyclerView mRecyclerView, Lifecycle lifecycle, DynamicDocument dynamicDocument) {
        super(musicPlayHelper, searchResultParam, keywordReader, c0ywk, mRecyclerView, lifecycle, dynamicDocument);
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        Intrinsics.checkNotNullParameter(keywordReader, "keywordReader");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }
}
