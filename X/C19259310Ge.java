package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.favorites.ui.video.ActionsOnFavoritesVideos;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19259310Ge extends RecyclerView.ViewHolder implements C0XH9<Aweme>, InterfaceC1017920cUF {
    public final View a;
    public final Function3<FavoritesFolderInfo, View, Integer, Unit> b;
    public final View c;
    public final TextView d;
    public final TextView e;
    public final ImageView f;
    public final RecyclerView g;
    public final Context h;
    public FavoritesFolderInfo i;
    public C19260510Gq j;
    public final BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> k;
    public final C10G5 l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3889m;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.f3889m;
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C19260510Gq c19260510Gq = this.j;
        if (c19260510Gq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
            c19260510Gq = null;
        }
        c19260510Gq.showLoadMoreLoading();
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        this.k.sendRequest(4);
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        C19260510Gq c19260510Gq = this.j;
        C19260510Gq c19260510Gq2 = null;
        if (c19260510Gq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
            c19260510Gq = null;
        }
        c19260510Gq.resetLoadMoreState();
        C19260510Gq c19260510Gq3 = this.j;
        if (c19260510Gq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
        } else {
            c19260510Gq2 = c19260510Gq3;
        }
        Aweme aweme = new Aweme();
        aweme.setAid("folder_fake_item_aid");
        c19260510Gq2.setData(CollectionsKt__CollectionsJVMKt.listOf(aweme));
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C19260510Gq c19260510Gq = this.j;
        if (c19260510Gq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
            c19260510Gq = null;
        }
        c19260510Gq.showLoadMoreError();
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.f3889m = z;
        if (!z) {
            C19260510Gq c19260510Gq = this.j;
            C19260510Gq c19260510Gq2 = null;
            if (c19260510Gq == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
                c19260510Gq = null;
            }
            c19260510Gq.o = null;
            C19260510Gq c19260510Gq3 = this.j;
            if (c19260510Gq3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
            } else {
                c19260510Gq2 = c19260510Gq3;
            }
            c19260510Gq2.setShowFooter(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C19259310Ge(View itemView, Function3<? super FavoritesFolderInfo, ? super View, ? super Integer, Unit> onFolderClickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onFolderClickListener, "onFolderClickListener");
        this.a = itemView;
        this.b = onFolderClickListener;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ezy);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_0_res_0x7f0ab7b8);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_x_res_0x7f0ab7b5);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.llq);
        this.g = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vqy);
        this.h = itemView.getContext();
        BaseListPresenter<AbstractC1023460cdB<Aweme, List<Aweme>>> baseListPresenter = new BaseListPresenter<>();
        this.k = baseListPresenter;
        C10G5 c10g5 = new C10G5();
        c10g5.h = 8;
        c10g5.a.setValue(ActionsOnFavoritesVideos.ACTION_NORMAL_DISPLAY);
        this.l = c10g5;
        this.f3889m = true;
        baseListPresenter.LJJ(this);
        baseListPresenter.bindModel(c10g5);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
        RecyclerView recyclerView;
        C19260510Gq c19260510Gq = this.j;
        C19260510Gq c19260510Gq2 = null;
        if (c19260510Gq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
            c19260510Gq = null;
        }
        c19260510Gq.resetLoadMoreState();
        if (list == null) {
            list = new ArrayList<>();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        if (!z) {
            Aweme aweme = new Aweme();
            aweme.setAid("folder_fake_item_aid");
            mutableList.add(aweme);
        }
        C19260510Gq c19260510Gq3 = this.j;
        if (c19260510Gq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
        } else {
            c19260510Gq2 = c19260510Gq3;
        }
        c19260510Gq2.LLLLZI(mutableList);
        RecyclerView recyclerView2 = this.g;
        if ((recyclerView2 == null || recyclerView2.getVisibility() != 0) && (recyclerView = this.g) != null) {
            recyclerView.setVisibility(0);
        }
        handleHasMore(z);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        RecyclerView recyclerView;
        C19260510Gq c19260510Gq = this.j;
        C19260510Gq c19260510Gq2 = null;
        if (c19260510Gq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
            c19260510Gq = null;
        }
        c19260510Gq.resetLoadMoreState();
        if (list == null) {
            list = new ArrayList<>();
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        if (!z) {
            Aweme aweme = new Aweme();
            aweme.setAid("folder_fake_item_aid");
            mutableList.add(aweme);
        }
        C19260510Gq c19260510Gq3 = this.j;
        if (c19260510Gq3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListAdapter");
        } else {
            c19260510Gq2 = c19260510Gq3;
        }
        c19260510Gq2.setData(mutableList);
        RecyclerView recyclerView2 = this.g;
        if ((recyclerView2 == null || recyclerView2.getVisibility() != 0) && (recyclerView = this.g) != null) {
            recyclerView.setVisibility(0);
        }
        handleHasMore(z);
    }
}
