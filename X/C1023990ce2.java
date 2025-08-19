package X;

import android.content.res.Configuration;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.friends_story.presenter.StoryFlowFetchPresenter;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ce2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023990ce2 extends ViewModel implements InterfaceC986203mb {
    public RecyclerView a;
    public StoryFlowFetchPresenter b;
    public final MutableLiveData<Boolean> c = new MutableLiveData<>(Boolean.TRUE);
    public final MutableLiveData<FamiliarFeed> d = new MutableLiveData<>(null);
    public final MutableLiveData<Integer> e = new MutableLiveData<>(0);
    public final MutableLiveData<FamiliarFeed> f = new MutableLiveData<>(null);
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final QArchLiveData<Configuration> h = new QArchLiveData<>();

    @Override // X.InterfaceC986203mb
    public final MutableLiveData Q30() {
        return this.d;
    }

    @Override // X.InterfaceC986203mb
    public final MutableLiveData gO() {
        return this.g;
    }

    @Override // X.InterfaceC986203mb
    public final MutableLiveData rc0() {
        return this.f;
    }

    @Override // X.InterfaceC986203mb
    public final QArchLiveData<Configuration> x20() {
        return this.h;
    }

    @Override // X.InterfaceC986203mb
    public final LiveData<Integer> zb() {
        return this.e;
    }

    @Override // X.InterfaceC986203mb
    public final void k40() {
        this.f.setValue(null);
    }

    @Override // X.InterfaceC986203mb
    public final boolean cF() {
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            return ((BaseFamiliarModel) storyFlowFetchPresenter.mModel).LJJLIIIJJI();
        }
        return true;
    }

    @Override // X.InterfaceC986203mb
    public final boolean u11() {
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            return ((BaseFamiliarModel) storyFlowFetchPresenter.mModel).LJJLIIIJLLLLLLLZ();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC986203mb
    public final int getItemCount() {
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            List items = ((AbstractC1023460cdB) storyFlowFetchPresenter.getModel()).getItems();
            if (items != null || (items = CollectionsKt__CollectionsKt.emptyList()) != null) {
                return items.size();
            }
            return -1;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC986203mb
    public final List<FamiliarFeed> getItems() {
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            List<FamiliarFeed> items = ((AbstractC1023460cdB) storyFlowFetchPresenter.getModel()).getItems();
            if (items == null) {
                List<FamiliarFeed> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (listEmptyList != null) {
                    return listEmptyList;
                }
            } else {
                return items;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC986203mb
    public final void Nr0(FamiliarFeed familiarFeed) {
        this.d.setValue(familiarFeed);
    }

    @Override // X.InterfaceC986203mb
    public final void FI(int i) {
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(0);
        }
    }

    @Override // X.InterfaceC986203mb
    public final boolean Js(FamiliarFeed item) {
        Intrinsics.checkNotNullParameter(item, "item");
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            return storyFlowFetchPresenter.LJJJJLL(item);
        }
        return false;
    }

    @Override // X.InterfaceC986203mb
    public final boolean iD(String str) {
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            return storyFlowFetchPresenter.Nf0(str, FTFeedCRUDScene.STORY_FLOW);
        }
        return false;
    }

    @Override // X.InterfaceC986203mb
    public final void q81(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        this.h.setValue(newConfig);
    }

    @Override // X.InterfaceC986203mb
    public final boolean deleteItemByUid(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            if (str == null) {
                str = "";
            }
            storyFlowFetchPresenter.deleteItemByUid(str);
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC986203mb
    public final void eV(View view) {
        int screenHeight;
        if (view == null) {
            return;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            screenHeight = recyclerView.getHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(null);
        }
        int height = ((view.getHeight() / 2) + iArr[1]) - (screenHeight / 2);
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.scrollBy(0, height);
        }
    }

    @Override // X.InterfaceC986203mb
    public final boolean R80(int i, FamiliarFeed item) {
        Intrinsics.checkNotNullParameter(item, "item");
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.b;
        if (storyFlowFetchPresenter != null) {
            return storyFlowFetchPresenter.LJJJLZIJ(item, i);
        }
        return false;
    }

    @Override // X.InterfaceC986203mb
    public final void rh0(int i, int[] inputLocation) {
        Intrinsics.checkNotNullParameter(inputLocation, "inputLocation");
        int i2 = (i - inputLocation[1]) + 6;
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.smoothScrollBy(0, i2, new LinearInterpolator(), 300);
        }
    }

    @Override // X.InterfaceC986203mb
    public final void OI0(View view, int[] inputLocation) {
        int height;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(inputLocation, "inputLocation");
        int[] iArr = new int[2];
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        int i = iArr[1] - inputLocation[1];
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        int i2 = i + height + 6;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToClickCommentItem: ");
        sb.append(i2);
        sb.append("= ");
        sb.append(iArr[1]);
        sb.append(" - ");
        sb.append(inputLocation[1]);
        sb.append(" + ");
        if (view != null) {
            numValueOf = Integer.valueOf(view.getHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" + ");
        sb.append(6);
        StringBuilderCache.release(sb);
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.smoothScrollBy(0, i2, new LinearInterpolator(), 300);
        }
    }
}
