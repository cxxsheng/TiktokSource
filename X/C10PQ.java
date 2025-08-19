package X;

import Y.ASListenerS26S0100000_38;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment;
import com.ss.android.ugc.aweme.profile.model.NovelCollectStruct;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10PQ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10PQ extends NovelCollectListFragment {
    public final Set<String> E = new LinkedHashSet();

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment
    public final int SV() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment
    public final String TV() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment
    public final String UV() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment
    public final void XV(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment
    public final void YV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment, X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/ComicCollectionListFragment";
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment, X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ComicCollectionListFragment";
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment
    public final C2224708gs RV() {
        return new C2224508gq();
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment
    public final String WV() {
        String string = getString(R.string.__res_0x7f111581);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void ZV() {
        LinearLayoutManager linearLayoutManager;
        NovelCollectStruct novelCollectStruct;
        String bookId;
        RecyclerView recyclerView = this.l;
        if (recyclerView != null && recyclerView.isShown()) {
            try {
                RecyclerView.LayoutManager layoutManager = this.l.getLayoutManager();
                Unit unit = null;
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                        while (true) {
                            List<T> list = VV().mItems;
                            Intrinsics.checkNotNull(list);
                            Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, iFindFirstVisibleItemPosition);
                            if (orNull instanceof NovelCollectStruct) {
                                novelCollectStruct = (NovelCollectStruct) orNull;
                            } else {
                                novelCollectStruct = null;
                            }
                            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
                            if (viewFindViewByPosition != null && viewFindViewByPosition.getGlobalVisibleRect(new Rect()) && novelCollectStruct != null && (bookId = novelCollectStruct.getBookId()) != null && bookId.length() != 0 && !CollectionsKt___CollectionsKt.contains(this.E, novelCollectStruct.getBookId())) {
                                this.E.add(bookId);
                                C2224708gs c2224708gsVV = VV();
                                if ((c2224708gsVV instanceof C2224508gq) && ((C2224508gq) c2224708gsVV) != null) {
                                    C2224508gq.LLLLZLLLI(novelCollectStruct, "show_book", iFindFirstVisibleItemPosition + 1);
                                }
                            }
                            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                                break;
                            } else {
                                iFindFirstVisibleItemPosition++;
                            }
                        }
                    }
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fav1.ui.com271", "hitesboo5", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment, X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.l.addOnScrollListener(new ASListenerS26S0100000_38(this, 3));
    }
}
