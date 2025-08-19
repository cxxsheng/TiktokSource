package X;

import Y.ASListenerS28S0100000_40;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.bytedance.ies.ugc.aweme.hangout.settings.HangoutFeedPreloadConfig;
import com.bytedance.ies.ugc.aweme.hangout.settings.HangoutFeedPreloadData;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Mq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20295314Mq extends AbstractC20295414Mr {
    public final int h;
    public RecyclerView i;
    public final List<Aweme> j;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLJZIJLIL();
    }

    public List<Aweme> LLL() {
        C1AFW<Aweme, ?, ?> c1afw = this.g;
        if (c1afw != null) {
            return c1afw.get();
        }
        return null;
    }

    public final void LLJZIJLIL() {
        Iterator<Aweme> it = this.j.iterator();
        while (it.hasNext()) {
            C13S7.LJ(it.next());
        }
        ((ArrayList) this.j).clear();
    }

    public final void LLLFF() {
        int staggerRefreshPreloadCnt = ((HangoutFeedPreloadData) HangoutFeedPreloadConfig.LIZIZ.getValue()).getStaggerRefreshPreloadCnt();
        if (staggerRefreshPreloadCnt > 0) {
            LLLFZ(0, staggerRefreshPreloadCnt - 1);
        } else {
            LLLFFI();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJLIL() {
        RecyclerView recyclerView = (RecyclerView) getQuery().find(this.h).view();
        this.i = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new ASListenerS28S0100000_40(this, 3));
    }

    public final void LLLFFI() {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int iIntValue;
        int iIntValue2;
        RecyclerView recyclerView = this.i;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
            int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindFirstVisibleItemPositions, "findFirstVisibleItemPositions(...)");
            Integer numMinOrNull = ArraysKt___ArraysKt.minOrNull(iArrFindFirstVisibleItemPositions);
            if (numMinOrNull != null) {
                iIntValue = numMinOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
            Intrinsics.checkNotNullExpressionValue(iArrFindLastVisibleItemPositions, "findLastVisibleItemPositions(...)");
            Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
            if (numMaxOrNull != null) {
                iIntValue2 = numMaxOrNull.intValue();
            } else {
                iIntValue2 = 0;
            }
            LLLFZ(Math.max(0, iIntValue), Math.max(0, iIntValue2) + ((HangoutFeedPreloadData) HangoutFeedPreloadConfig.LIZIZ.getValue()).getStaggerPreloadInvisibleCnt());
        }
    }

    @Override // X.AbstractC20295414Mr
    public void LLJZ(C1AFW<Aweme, ?, ?> fluentManager) {
        Intrinsics.checkNotNullParameter(fluentManager, "fluentManager");
        Observable<C1ADX> observableObserveOn = fluentManager.LIZJ().observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLJIIIIZZ = CommonUtilsKt.LJIIIIZZ(observableObserveOn, new ALambdaS924S0100000_40(this, 18));
        Intrinsics.checkNotNullParameter(disposableLJIIIIZZ, "<this>");
        C1075160dyZ c1075160dyZ = this.a;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposableLJIIIIZZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20295314Mq(PageContext pageContext, int i) {
        super(pageContext);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        this.h = i;
        this.j = new ArrayList();
    }

    public final void LLLFZ(int i, int i2) {
        String nickname;
        List<Aweme> listLLL = LLL();
        if (listLLL == null) {
            return;
        }
        int size = listLLL.size();
        int iMax = Math.max(0, i);
        int iMax2 = Math.max(0, Math.min(i2, size - 1));
        if (iMax < size && iMax <= iMax2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare-preload —— start=");
            sb.append(iMax);
            sb.append(", end=");
            sb.append(iMax2);
            C105Y.LIZ(this, StringBuilderCache.release(sb));
            for (Aweme aweme : listLLL.subList(iMax, iMax2 + 1)) {
                String aid = aweme.getAid();
                if (!((ArrayList) this.j).contains(aweme)) {
                    Iterator it = ((ArrayList) this.j).iterator();
                    while (true) {
                        nickname = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((Aweme) next).getAid(), aid)) {
                            if (next != null) {
                            }
                        }
                    }
                    ((ArrayList) this.j).add(aweme);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('(');
                    sb2.append(aid);
                    sb2.append(", ");
                    User author = aweme.getAuthor();
                    if (author != null) {
                        nickname = author.getNickname();
                    }
                    sb2.append(nickname);
                    sb2.append(')');
                    String strRelease = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("video-preload —— key=");
                    sb3.append(strRelease);
                    sb3.append(", preloadSize=");
                    Lazy lazy = HangoutFeedPreloadConfig.LIZIZ;
                    sb3.append(((HangoutFeedPreloadData) lazy.getValue()).getStaggerVideoPreloadSize());
                    C105Y.LIZ(this, StringBuilderCache.release(sb3));
                    C13S7.LJIIJ(((HangoutFeedPreloadData) lazy.getValue()).getStaggerVideoPreloadSize(), aweme);
                    if (aweme.isMultiImage()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("slides-preload —— key=");
                        sb4.append(strRelease);
                        C105Y.LIZ(this, StringBuilderCache.release(sb4));
                        PhotosService.LIZIZ.LJJIIJZLJL(getQContext().context(), aweme);
                    }
                }
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("what happened? —— start=");
        sb5.append(iMax);
        sb5.append(", end=");
        sb5.append(iMax2);
        sb5.append(", size=");
        sb5.append(size);
        C105Y.LIZ(this, StringBuilderCache.release(sb5));
    }
}
