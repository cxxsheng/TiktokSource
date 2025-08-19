package X;

import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder;
import com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder;
import com.ss.android.ugc.aweme.profile.model.LiveReplayCover;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.postguide.PostGuideViewHolder;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideCoverHolder;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.PublishGuideStripesHolder;
import com.ss.android.ugc.aweme.service.MainPageExperimentServiceImpl;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261671DXm extends AbstractC1328450kZ6 {
    public final FragmentActivity B;
    public final boolean C;
    public final InterfaceC1477705jg D;
    public final InterfaceC869940Xxl<RecyclerView.ViewHolder> E;
    public final String F;
    public final String G;
    public final Fragment H;
    public long H0;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4722J;
    public C2263731DcG K;
    public final Lazy L;
    public boolean M;
    public Aweme N;

    /* renamed from: O, reason: collision with root package name */
    public C10UV f4723O;
    public C1334180kiL P;
    public final ArrayList<LiveReplayCover> Q;
    public int R;
    public C10ME S;
    public final C1DY2 T;
    public int U;
    public boolean V;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public String f4724X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1DYJ f4725Y;
    public final int Z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final List<Aweme> getData() {
        return this.mItems;
    }

    public final int LLZ() {
        return super.getBasicItemCount();
    }

    public final int LLLZZ() {
        return ((Number) this.L.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        PandaLog.LIZLLL("PostTabFragment2TAG", "AwemeAdapter clearData()");
        this.V = true;
        super.clearData();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return LLLZLL() + super.getBasicItemCount();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int basicItemCount = getBasicItemCount();
        if (basicItemCount == 0) {
            return 0;
        }
        if (this.mShowFooter) {
            return basicItemCount + 1;
        }
        return basicItemCount;
    }

    public final int LLLZLL() {
        boolean z = this.V;
        if (!z) {
            if (!this.C && OtherProfileScrollOptExperiment.isOptOpened) {
                return this.U;
            }
        } else if (z) {
            this.V = false;
        }
        LLZILL();
        int size = this.Q.size();
        this.U = size;
        return size;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    public final boolean LLZILL() {
        MainPageExperimentServiceImpl.LJI();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return false;
    }

    public final void LLZIL() {
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view)) {
                InterfaceC1512505pI interfaceC1512505pI = this.o;
                if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                    Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                    ((InterfaceC1334200kiN) interfaceC1512505pI).loadMore(0);
                }
            }
        }
    }

    @Override // X.AbstractC1334170kiK
    public final void showLoadMoreLoading() {
        super.showLoadMoreLoading();
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view) && this.H0 < 0) {
                this.H0 = System.currentTimeMillis();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profileListType: TYPE_PUBLISH_AWEME, itemCount: ");
        sb.append(getItemCount());
        sb.append(", baseCount: ");
        sb.append(getBasicItemCount());
        sb.append(", mShowDraftBox: ");
        sb.append(false);
        sb.append(", mShowFooter: ");
        sb.append(this.mShowFooter);
        sb.append(", isMyProfile: ");
        sb.append(this.C);
        sb.append(", needShowPublishGuideStripes: ");
        sb.append(false);
        sb.append(", needShowPublishGuideCover: ");
        sb.append(false);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<? extends Aweme> list) {
        super.LLLLZI(list);
        LLZLLIL(list);
    }

    @Override // X.AbstractC1328450kZ6
    public final boolean LLLZI(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<? extends Aweme> list) {
        super.setData(list);
        this.V = true;
        this.U = -1;
        LLZLLIL(list);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void setShowFooter(boolean z) {
        boolean z2;
        if (z) {
            z2 = true;
        } else {
            z2 = false;
        }
        super.setShowFooter(z2);
    }

    public final Aweme LLLZLZ(int i) {
        int iLLLZLL = i - LLLZLL();
        List<T> list = this.mItems;
        if (list == 0 || iLLLZLL < 0 || iLLLZLL >= list.size()) {
            return null;
        }
        return (Aweme) this.mItems.get(iLLLZLL);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (hasStableIds()) {
            if (getItemViewType(i) == 0) {
                i = ((Aweme) this.mItems.get(i - this.U)).hashCode();
            }
            return i;
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.T.LIZIZ.get(i, -1);
        if (-1 == i2) {
            int itemViewType = super.getItemViewType(i);
            this.T.LIZIZ.put(i, itemViewType);
            return itemViewType;
        }
        return i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        C1DY2 c1dy2 = this.T;
        c1dy2.LIZ();
        c1dy2.LIZ.unregisterAdapterDataObserver(c1dy2.LIZJ);
    }

    public final void LLZLL(C1DXT dataComponent) {
        Intrinsics.checkNotNullParameter(dataComponent, "dataComponent");
        dataComponent.LJIIIIZZ = LLLZZ();
        dataComponent.LJIIIZ = this.C;
        PostLayoutType postLayoutType = PostLayoutType.triplex;
        Intrinsics.checkNotNullParameter(postLayoutType, "<set-?>");
        dataComponent.LJIIJ = postLayoutType;
        dataComponent.LJIIL = false;
        dataComponent.LJIILIIL = this.f4722J;
        dataComponent.LJIILJJIL = this.I;
        dataComponent.LJIILL = null;
        dataComponent.LJIILLIIL = null;
        dataComponent.LJIIZILJ = this.N;
        dataComponent.LJIJI = null;
        dataComponent.LJIJJ = null;
        dataComponent.LJIJJLI = null;
        dataComponent.LJIL = this;
        dataComponent.LJJ = this.H;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        LLZILL();
        if (this.Q.size() > 0) {
            LLZILL();
            if (i >= 0 && i < 0 + this.Q.size()) {
                return 6;
            }
        }
        Aweme awemeLLLZLZ = LLLZLZ(i);
        if (awemeLLLZLZ != null && awemeLLLZLZ.getAwemeType() == 2) {
            return 2;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C2261911DYk(this, gridLayoutManager));
        }
        C1DY2 c1dy2 = this.T;
        c1dy2.LIZ();
        c1dy2.LIZ.registerAdapterDataObserver(c1dy2.LIZJ);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        this.P = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        View view = viewHolderOnCreateFooterViewHolder.itemView;
        if (view instanceof DmtStatusView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            ((DmtStatusView) view).setStartAnimationAfterAttach(true);
        }
        if (this.W) {
            String str = this.f4724X;
            Intrinsics.checkNotNull(str);
            LLLZL(str);
            this.W = false;
        }
        return this.P;
    }

    public final void LLLZL(String str) {
        View view;
        if (this.P != null && !TextUtils.isEmpty(str)) {
            C1334180kiL c1334180kiL = this.P;
            if (c1334180kiL != null) {
                view = c1334180kiL.itemView;
            } else {
                view = null;
            }
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            DmtStatusView dmtStatusView = (DmtStatusView) view;
            FragmentActivity fragmentActivity = this.B;
            Intrinsics.checkNotNull(fragmentActivity);
            DmtTextLoadingLayout dmtTextLoadingLayout = new DmtTextLoadingLayout(fragmentActivity, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextLoadingLayout, new ViewGroup.LayoutParams(-1, -1));
            dmtTextLoadingLayout.setBottomText(str);
            dmtTextLoadingLayout.setBoxViewBackground(null);
            DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
            builderNewBuilder.LJIIIZ(dmtTextLoadingLayout);
            dmtStatusView.setBuilder(builderNewBuilder);
            ViewGroup.LayoutParams layoutParams = dmtStatusView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.height = (int) UIUtils.dip2Px(this.B, 85.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, marginLayoutParams);
        }
    }

    public final void LLZLI(String str) {
        LLLLLIL(str);
        C1334180kiL c1334180kiL = this.P;
        if (c1334180kiL != null) {
            View view = c1334180kiL.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            View statusView = ((DmtStatusView) view).getStatusView(1);
            Intrinsics.checkNotNull(statusView, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) statusView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
            layoutParams.gravity = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            FragmentActivity fragmentActivity = this.B;
            Intrinsics.checkNotNull(fragmentActivity);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivity.getResources(), R.color.TextSecondary));
            textView.setText(str);
            LLLLLLLLLL();
        }
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        InterfaceC869940Xxl<RecyclerView.ViewHolder> interfaceC869940Xxl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.f4722J && LLLZI(holder) && (interfaceC869940Xxl = this.E) != null) {
            Intrinsics.checkNotNull(interfaceC869940Xxl);
            interfaceC869940Xxl.LJFF(holder);
        }
        if (holder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) holder;
            liveViewHolder.h.a.observe(liveViewHolder.a, liveViewHolder);
        }
        if (holder instanceof CollectionTabFolderCoverViewHolder) {
            EventBusWrapper.register(holder);
        }
        if (holder instanceof C10ME) {
            ((C10ME) holder).onViewAttachedToWindow();
        }
        if (holder instanceof MediaMixListViewHolder) {
            ((MediaMixListViewHolder) holder).onViewAttachedToWindow();
        }
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Disposable disposable;
        C1334180kiL c1334180kiL;
        View view;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) holder;
            liveViewHolder.h.a.removeObserver(liveViewHolder);
            return;
        }
        if (holder instanceof C1334180kiL) {
            C1DXG c1dxg = C1DXG.LIZ;
            int iLLLZZ = LLLZZ();
            c1dxg.getClass();
            if (iLLLZZ != 2 || (c1334180kiL = this.P) == null) {
                return;
            }
            View view2 = c1334180kiL.itemView;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            C1334180kiL c1334180kiL2 = this.P;
            if (c1334180kiL2 != null) {
                view = c1334180kiL2.itemView;
            } else {
                view = null;
            }
            marginLayoutParams.height = LLLLIL(view);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
            return;
        }
        if (holder instanceof CollectionTabFolderCoverViewHolder) {
            CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) holder;
            Disposable disposable2 = collectionTabFolderCoverViewHolder.a;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            EventBusWrapper.unregister(collectionTabFolderCoverViewHolder);
            return;
        }
        if (holder instanceof DraftBoxViewHolder) {
            holder.getClass();
        } else {
            if (!(holder instanceof PublishGuideStripesHolder) || (disposable = ((PublishGuideStripesHolder) holder).k) == null) {
                return;
            }
            disposable.dispose();
        }
    }

    public final void LLZLLIL(List<? extends Aweme> list) {
        if (this.C && list != null) {
            int size = list.size();
            int awemeCount = AccountProxyService.userService().getCurUser().getAwemeCount();
            if (size > awemeCount) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, 1);
                StringBuilder sb = new StringBuilder();
                sb.append(size);
                sb.append('-');
                sb.append(awemeCount);
                eventMapBuilderNewBuilder.appendParam("num_des", sb.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
            if (size == 0 && awemeCount == 1) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam(PushMessageHelper.ERROR_TYPE, 2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(size);
                sb2.append('-');
                sb2.append(awemeCount);
                eventMapBuilderNewBuilder2.appendParam("num_des", sb2.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
            if (!this.M && size != awemeCount) {
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam(PushMessageHelper.ERROR_TYPE, 3);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(size);
                sb3.append('-');
                sb3.append(awemeCount);
                eventMapBuilderNewBuilder3.appendParam("num_des", sb3.toString());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("publish_num_check", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeAdapter", "uploadCounts", "(Ljava/util/List;)V", "0");
            }
        }
    }

    public final void LLLZIL(int i, RecyclerView.ViewHolder viewHolder) {
        C2263731DcG c2263731DcG = this.K;
        if (c2263731DcG != null) {
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder");
            MediaMixListViewHolder mediaMixListViewHolder = (MediaMixListViewHolder) viewHolder;
            mediaMixListViewHolder.getClass();
            mediaMixListViewHolder.n = false;
            String str = this.I;
            int iLLLZZ = LLLZZ();
            String str2 = this.F;
            String str3 = this.G;
            FragmentActivity fragmentActivity = this.B;
            Intrinsics.checkNotNull(fragmentActivity);
            c2263731DcG.LIZ(mediaMixListViewHolder, i, null, null, null, null, str, iLLLZZ, str2, str3, null, fragmentActivity);
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        String simpleName;
        C10ME c10me;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            int itemViewType = getItemViewType(i);
            C1DYJ c1dyj = this.f4725Y;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBindBasicViewHolder");
            sb.append(itemViewType);
            long jHashCode = StringBuilderCache.release(sb).hashCode();
            int iLLLZZ = LLLZZ();
            boolean z = this.C;
            FragmentActivity fragmentActivity = this.B;
            if (fragmentActivity != null) {
                simpleName = fragmentActivity.getClass().getSimpleName();
            } else {
                simpleName = "";
            }
            c1dyj.LIZJ(jHashCode, new C1DYP(itemViewType, iLLLZZ, "bind_holder", 3, simpleName, "", z));
            Aweme awemeLLLZLZ = LLLZLZ(i);
            if (itemViewType != 10) {
                if (itemViewType != 13) {
                    if (itemViewType != 18) {
                        if (itemViewType != 19) {
                            if (itemViewType != 21) {
                                if (itemViewType != 22) {
                                    switch (itemViewType) {
                                        case 0:
                                            itemViewType = 0;
                                            ProfileAwemeHolder profileAwemeHolder = (ProfileAwemeHolder) holder;
                                            int i2 = this.R;
                                            profileAwemeHolder.getClass();
                                            C1DXT c1dxt = (C1DXT) profileAwemeHolder.h2(C1DXT.class);
                                            if (c1dxt != null) {
                                                LLZLL(c1dxt);
                                            }
                                            profileAwemeHolder.bind(awemeLLLZLZ);
                                            C19293210Tf.LIZ(this.H, this.C).LJIILJJIL(LLLZZ(), i, i2);
                                            if (LLLZZ() == 16 && !C1DYD.LIZIZ.LIZ() && awemeLLLZLZ != null) {
                                                C1DYD.LIZIZ.LIZIZ(awemeLLLZLZ);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            itemViewType = 1;
                                            Intrinsics.checkNotNull(null);
                                            ((DraftBoxViewHolder) holder).j2(null, i, this.B);
                                            break;
                                        case 2:
                                            ((C1DXN) holder).w = false;
                                            itemViewType = 2;
                                            ((C1DXN) holder).p2(awemeLLLZLZ, i, this.f4722J, this.I, this.C, LLLZZ());
                                            ((C1DXN) holder).s2(this.N);
                                            if (LLLZZ() == 16 && !C1DYD.LIZIZ.LIZ() && awemeLLLZLZ != null) {
                                                C1DYD.LIZIZ.LIZIZ(awemeLLLZLZ);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            Intrinsics.checkNotNull(null);
                                            ((LiveViewHolder) holder).h2(null);
                                            throw null;
                                        case 4:
                                            LLLZIL(i, holder);
                                            break;
                                        case 5:
                                            Intrinsics.checkNotNull(null);
                                            ((PostGuideViewHolder) holder).h2(null);
                                            throw null;
                                        case 6:
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("onBindBasicViewHolder TYPE_LIVE_REPLAY_COVER, position is ");
                                            sb2.append(i);
                                            sb2.append(", countBeforeLiveReplayCover is ");
                                            LLZILL();
                                            sb2.append(0);
                                            C1DZ7.LIZ(StringBuilderCache.release(sb2));
                                            ArrayList<LiveReplayCover> arrayList = this.Q;
                                            LLZILL();
                                            C08ZH.LIZ(holder, arrayList.get(i));
                                            break;
                                        default:
                                            if (this.B != null) {
                                                break;
                                            }
                                            break;
                                    }
                                } else {
                                    itemViewType = 22;
                                    if (holder instanceof PublishGuideCoverHolder) {
                                        ((PublishGuideCoverHolder) holder).getClass();
                                    }
                                }
                            } else {
                                itemViewType = 21;
                                if (holder instanceof PublishGuideStripesHolder) {
                                    ((PublishGuideStripesHolder) holder).getClass();
                                }
                            }
                        } else {
                            itemViewType = 19;
                            C10ME c10me2 = (C10ME) holder;
                            this.S = c10me2;
                            if (c10me2 != null) {
                                c10me2.a.setStatus(this.Z);
                            }
                            InterfaceC1512505pI interfaceC1512505pI = this.o;
                            if ((interfaceC1512505pI instanceof InterfaceC1334200kiN) && (c10me = this.S) != null) {
                                Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                                c10me.b = (InterfaceC1334200kiN) interfaceC1512505pI;
                            }
                        }
                    }
                } else {
                    itemViewType = 13;
                    if (holder instanceof C2261751DXu) {
                        ((C2261751DXu) holder).h2(super.getBasicItemCount());
                    }
                }
            }
            C1DYJ c1dyj2 = this.f4725Y;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onBindBasicViewHolder");
            sb3.append(itemViewType);
            c1dyj2.LIZ(StringBuilderCache.release(sb3).hashCode());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab5.co.fir1", "obibas3vhol", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("onBindBasicViewHolder() error: ");
            sb4.append(e.getMessage());
            PandaLog.LIZIZ("FireFoxAwemeAdapter", StringBuilderCache.release(sb4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v12, types: [com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder] */
    /* JADX WARN: Type inference failed for: r4v15, types: [X.08ND] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        String simpleName;
        RecyclerView.ViewHolder c0w47;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1DYJ c1dyj = this.f4725Y;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateBasicViewHolder");
        sb.append(i);
        long jHashCode = StringBuilderCache.release(sb).hashCode();
        int iLLLZZ = LLLZZ();
        boolean z = this.C;
        FragmentActivity fragmentActivity = this.B;
        if (fragmentActivity != null) {
            simpleName = fragmentActivity.getClass().getSimpleName();
        } else {
            simpleName = "";
        }
        c1dyj.LIZJ(jHashCode, new C1DYP(i, iLLLZZ, "create_holder", 3, simpleName, "", z));
        if (i != 10) {
            if (i != 13) {
                if (i != 18) {
                    if (i != 19) {
                        c0w47 = 0;
                        c0w47 = 0;
                        switch (i) {
                            case 0:
                                Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
                                View viewLJFF = PandaViewUtils.LJFF(this.B, this.C);
                                C1DXT c1dxt = new C1DXT();
                                LLZLL(c1dxt);
                                C1DXS c1dxs = new C1DXS();
                                c1dxs.LJII = this.D;
                                c1dxs.LJIILIIL = new InterfaceC2261811DYa() { // from class: X.1DYF
                                    @Override // X.InterfaceC2261811DYa
                                    public final C2387021IPp LIZ() {
                                        C10UV c10uv = this.LIZ.f4723O;
                                        if (c10uv instanceof C2387021IPp) {
                                            return (C2387021IPp) c10uv;
                                        }
                                        return null;
                                    }
                                };
                                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1dxt, c1dxs);
                                listMutableListOf.addAll(C1DXD.LIZIZ());
                                listMutableListOf.add(new C2261461DWr());
                                if (this.C && LLLZZ() == 0) {
                                    CallScope callScope = new CallScope();
                                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                    if (!callScope.getHasMatched()) {
                                        callScope.getCallResult().value = Unit.INSTANCE;
                                    }
                                    callScope.getCallResult();
                                } else {
                                    listMutableListOf.add(new C2261421DWn());
                                }
                                if (viewLJFF != null) {
                                    c0w47 = new ProfileAwemeHolder(viewLJFF, listMutableListOf);
                                    c0w47.i2();
                                }
                                if (c0w47 != 0) {
                                }
                                this.f4725Y.LIZ(("onCreateBasicViewHolder" + i).hashCode());
                                return c0w47;
                            case 1:
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2bcf, parent, false);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                                c0w47 = new DraftBoxViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                                break;
                            case 2:
                                c0w47 = new C1DXN(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b14, parent, false), this.I, this.D);
                                break;
                            case 3:
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b2d, parent, false);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                                FragmentActivity fragmentActivity2 = this.B;
                                Intrinsics.checkNotNull(fragmentActivity2);
                                c0w47 = new LiveViewHolder(fragmentActivity2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                                break;
                            case 4:
                                this.R++;
                                if (this.K == null) {
                                    FragmentActivity fragmentActivity3 = this.B;
                                    Intrinsics.checkNotNull(fragmentActivity3);
                                    this.K = new C2263731DcG(fragmentActivity3);
                                }
                                C2263731DcG c2263731DcG = this.K;
                                if (c2263731DcG != null) {
                                    c0w47 = c2263731DcG.LIZIZ(parent, null);
                                }
                                if (c0w47 != 0) {
                                }
                                this.f4725Y.LIZ(("onCreateBasicViewHolder" + i).hashCode());
                                return c0w47;
                            case 5:
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b2e, parent, false);
                                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                                c0w47 = new PostGuideViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                                break;
                            case 6:
                                this.R++;
                                c0w47 = C08ZH.LIZIZ(parent);
                                if (c0w47 != 0) {
                                }
                                this.f4725Y.LIZ(("onCreateBasicViewHolder" + i).hashCode());
                                return c0w47;
                            default:
                                FragmentActivity fragmentActivity4 = this.B;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Unknown viewType: ");
                                sb2.append(i);
                                throw new RuntimeException(StringBuilderCache.release(sb2));
                        }
                    } else {
                        c0w47 = new C10ME(parent, new DmtStatusView(parent.getContext()));
                    }
                } else {
                    c0w47 = new C2261821DYb(new View(parent.getContext()));
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b38, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                c0w47 = new C2261751DXu(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "personal_homepage_shoot", false);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b13, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
            c0w47 = new C0W47(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, LLLZZ());
        }
        c0w47.itemView.setTag("talk_back_root_flag");
        this.f4725Y.LIZ(("onCreateBasicViewHolder" + i).hashCode());
        return c0w47;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<?> payloads) {
        Aweme awemeLLLZLZ;
        ProfileAwemeHolder profileAwemeHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        if (obj instanceof Integer) {
            if (Intrinsics.areEqual(obj, (Object) 1)) {
                if (getItemViewType(i) == 0 && (awemeLLLZLZ = LLLZLZ(i)) != null && (holder instanceof ProfileAwemeHolder) && (profileAwemeHolder = (ProfileAwemeHolder) holder) != null) {
                    profileAwemeHolder.l2(awemeLLLZLZ);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(obj, (Object) 3) || getItemViewType(i) != 4) {
                return;
            }
            LLLZIL(i, holder);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2261671DXm(Fragment fragment, FragmentActivity fragmentActivity, InterfaceC1477705jg onAwemeClickListener, InterfaceC869940Xxl onViewAttachedToWindowListener, String str, String str2, boolean z) {
        String str3;
        super(true);
        Intrinsics.checkNotNullParameter(onAwemeClickListener, "onAwemeClickListener");
        Intrinsics.checkNotNullParameter(onViewAttachedToWindowListener, "onViewAttachedToWindowListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.B = fragmentActivity;
        this.C = z;
        this.D = onAwemeClickListener;
        this.E = onViewAttachedToWindowListener;
        this.F = str;
        this.G = str2;
        this.H = fragment;
        if (z) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        this.I = str3;
        this.f4722J = true;
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 473));
        this.M = true;
        this.Q = new ArrayList<>();
        this.T = new C1DY2(this);
        this.U = -1;
        this.V = true;
        this.f4725Y = new C1DYJ();
        this.Z = -1;
        this.H0 = -1L;
    }
}
