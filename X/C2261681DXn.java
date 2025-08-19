package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.adapter.CollectionTabFolderCoverViewHolder;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1DXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261681DXn extends AbstractC1328450kZ6 {
    public final FragmentActivity B;
    public final Fragment C;
    public final boolean D;
    public final InterfaceC1477705jg E;
    public final InterfaceC869940Xxl<RecyclerView.ViewHolder> F;
    public String G;
    public String H;
    public long H0;
    public C10UV I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4726J;
    public String K;
    public JSONObject L;
    public boolean L0;
    public boolean M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4727O;
    public C1334180kiL P;
    public long P0;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public String U;
    public C143Q V;
    public final C1DY2 W;

    /* renamed from: X, reason: collision with root package name */
    public int f4728X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4729Y;
    public RecyclerView Z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final List<Aweme> getData() {
        return this.mItems;
    }

    public final int LLLZLZ() {
        return super.getBasicItemCount();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return LLLZIL() + super.getBasicItemCount();
    }

    public final int LLLZIL() {
        if (this.f4729Y) {
            this.f4729Y = false;
        }
        int i = (this.Q ? 1 : 0) + (this.R ? 1 : 0) + (this.S ? 1 : 0);
        this.f4728X = i;
        return i;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        PandaLog.LIZLLL("PostTabFragment2TAG", "AwemeAdapter clearData()");
        this.Q = false;
        this.f4729Y = true;
        super.clearData();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int basicItemCount = getBasicItemCount();
        if (basicItemCount != 0 && basicItemCount != this.Q) {
            if (this.mShowFooter) {
                return basicItemCount + 1;
            }
            return basicItemCount;
        }
        return 0;
    }

    public final void LLLZL() {
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            if (C2261691DXo.LJIILIIL(view) || (super.getBasicItemCount() < 10 && super.getBasicItemCount() % 3 != 0)) {
                InterfaceC1512505pI interfaceC1512505pI = this.o;
                if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                    Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                    ((InterfaceC1334200kiN) interfaceC1512505pI).loadMore(0);
                }
            }
        }
    }

    public final void onDestroy() {
        RecyclerView recyclerView = this.Z;
        if (recyclerView != null) {
            for (RecyclerView.ViewHolder viewHolder : C2253308lU.LIZ(recyclerView)) {
                if (viewHolder instanceof ProfileAwemeHolder) {
                    viewHolder.getClass();
                    EventBusWrapper.unregister(viewHolder);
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
        sb.append("profileListType: TYPE_COLLECT_AWEME, itemCount: ");
        sb.append(getItemCount());
        sb.append(", baseCount: ");
        sb.append(getBasicItemCount());
        sb.append(", mShowFooter: ");
        sb.append(this.mShowFooter);
        sb.append(", isMyProfile: ");
        sb.append(this.D);
        return StringBuilderCache.release(sb);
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
        this.f4729Y = true;
        this.f4728X = -1;
    }

    public final Aweme LLLZLL(int i) {
        int iLLLZIL = i - LLLZIL();
        List<T> list = this.mItems;
        if (list == 0 || iLLLZIL < 0 || iLLLZIL >= list.size()) {
            return null;
        }
        return (Aweme) this.mItems.get(iLLLZIL);
    }

    public final void LLZIL(boolean z) {
        this.f4729Y = true;
        if (z && !this.f4727O) {
            this.f4727O = z;
            this.f4729Y = true;
            notifyDataSetChanged();
            return;
        }
        this.f4727O = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (hasStableIds()) {
            if (getItemViewType(i) == 0) {
                i = ((Aweme) this.mItems.get(i - this.f4728X)).hashCode();
            }
            return i;
        }
        return -1L;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.W.LIZIZ.get(i, -1);
        if (-1 == i2) {
            int itemViewType = super.getItemViewType(i);
            this.W.LIZIZ.put(i, itemViewType);
            return itemViewType;
        }
        return i2;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.Z = recyclerView;
        C1DY2 c1dy2 = this.W;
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
        return this.P;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        onDestroy();
        this.Z = null;
        C1DY2 c1dy2 = this.W;
        c1dy2.LIZ();
        c1dy2.LIZ.unregisterAdapterDataObserver(c1dy2.LIZJ);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        int i2;
        if (this.Q) {
            if (i == 0) {
                return 10;
            }
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (this.R) {
            if (i2 == i) {
                return 12;
            }
            i2++;
        }
        if (this.S && i2 == i) {
            return 15;
        }
        Aweme awemeLLLZLL = LLLZLL(i);
        if (awemeLLLZLL != null && awemeLLLZLL.getAwemeType() == 2) {
            return 2;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof CollectionTabFolderCoverViewHolder) {
            CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) holder;
            Disposable disposable = collectionTabFolderCoverViewHolder.a;
            if (disposable != null) {
                disposable.dispose();
            }
            EventBusWrapper.unregister(collectionTabFolderCoverViewHolder);
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(this.N, this.D);
        if (interfaceC20123613hnLIZJ.LJI() && (holder instanceof ProfileAwemeHolder)) {
            interfaceC20123613hnLIZJ.LJIIJJI(holder.getLayoutPosition());
        }
        if (holder instanceof ProfileAwemeHolder) {
            holder.getClass();
            EventBusWrapper.unregister(holder);
        }
    }

    public final void LLLZZ(boolean z) throws JSONException {
        boolean zLJIILIIL;
        C1334180kiL c1334180kiL = this.n;
        if (c1334180kiL != null) {
            C2261691DXo c2261691DXo = C2261691DXo.LIZ;
            View view = c1334180kiL.itemView;
            c2261691DXo.getClass();
            zLJIILIIL = C2261691DXo.LJIILIIL(view);
        } else {
            zLJIILIIL = false;
        }
        if (this.L0 != zLJIILIIL) {
            if (zLJIILIIL && z) {
                if (this.H0 < 0) {
                    this.H0 = System.currentTimeMillis();
                }
            } else if (this.H0 > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.H0;
                if (jCurrentTimeMillis > 0) {
                    this.H0 = -1L;
                    this.P0 += jCurrentTimeMillis;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        C2261691DXo c2261691DXo2 = C2261691DXo.LIZ;
                        int i = this.N;
                        c2261691DXo2.getClass();
                        jSONObject.put("tab_name", C2261691DXo.LJIIJ(i));
                        jSONObject.put("load_type", "load_more");
                        jSONObject.put("duration", jCurrentTimeMillis);
                        LLZ("profile_tab_loading_status", jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.col30", "rlomor", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
            this.L0 = zLJIILIIL;
        }
    }

    public final void LLZILL(String str) {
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
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.M && LLLZI(holder)) {
            this.F.LJFF(holder);
        }
        if (holder instanceof CollectionTabFolderCoverViewHolder) {
            EventBusWrapper.register(holder);
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(this.N, this.D);
        interfaceC20123613hnLIZJ.LJIILLIIL();
        if (interfaceC20123613hnLIZJ.LJI() && !(holder instanceof ProfileAwemeHolder)) {
            interfaceC20123613hnLIZJ.LJIIJJI(holder.getLayoutPosition());
        }
        if (holder instanceof ProfileAwemeHolder) {
            EventBusWrapper.register(holder);
        }
    }

    public final void LLZ(String str, JSONObject jSONObject) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                eventMapBuilderNewBuilder.appendParam(next, jSONObject.get(next));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.col30", "r", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_tab_loading_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeAdapter", "com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeAdapter", "report", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "0");
    }

    public final void LLZLI(C1DXT dataComponent, Aweme aweme) {
        PostLayoutType postLayoutType;
        Intrinsics.checkNotNullParameter(dataComponent, "dataComponent");
        dataComponent.LJIIIIZZ = this.N;
        dataComponent.LJIIIZ = this.D;
        dataComponent.LJIILIIL = this.M;
        dataComponent.LJIILJJIL = this.K;
        dataComponent.LJIILL = this.U;
        dataComponent.LJIILLIIL = null;
        dataComponent.LJIJJLI = this.L;
        dataComponent.LJIL = this;
        dataComponent.LJJ = this.C;
        if (this.f4726J) {
            postLayoutType = PostLayoutType.waterfall;
        } else {
            postLayoutType = PostLayoutType.triplex;
        }
        Intrinsics.checkNotNullParameter(postLayoutType, "<set-?>");
        dataComponent.LJIIJ = postLayoutType;
        dataComponent.LJIJ = aweme;
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        int itemViewType = getItemViewType(i);
        Aweme awemeLLLZLL = LLLZLL(i);
        if (itemViewType != 0) {
            if (itemViewType != 2) {
                if (itemViewType != 10 && itemViewType != 12 && itemViewType == 15 && (holder instanceof CollectionTabFolderCoverViewHolder) && this.S) {
                    CollectionTabFolderCoverViewHolder collectionTabFolderCoverViewHolder = (CollectionTabFolderCoverViewHolder) holder;
                    collectionTabFolderCoverViewHolder.h2();
                    collectionTabFolderCoverViewHolder.h = this;
                    return;
                }
                return;
            }
            ((C1DXN) holder).p2(awemeLLLZLL, i, this.M, this.K, this.D, this.N);
            if (this.N != 16 || C1DYD.LIZIZ.LIZ() || awemeLLLZLL == null) {
                return;
            }
            C1DYD.LIZIZ.LIZIZ(awemeLLLZLL);
            return;
        }
        ProfileAwemeHolder profileAwemeHolder = (ProfileAwemeHolder) holder;
        int i2 = this.T;
        if (this.Q) {
            i2++;
        }
        profileAwemeHolder.getClass();
        C1DXT c1dxt = (C1DXT) profileAwemeHolder.h2(C1DXT.class);
        if (c1dxt != null) {
            LLZLI(c1dxt, awemeLLLZLL);
        }
        profileAwemeHolder.bind(awemeLLLZLL);
        Fragment fragment = this.C;
        if (fragment != null) {
            C19293210Tf.LIZ(fragment, this.D).LJIILJJIL(16, i, i2);
        }
        if (this.N != 16 || C1DYD.LIZIZ.LIZ() || awemeLLLZLL == null) {
            return;
        }
        C1DYD.LIZIZ.LIZIZ(awemeLLLZLL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cf  */
    /* JADX WARN: Type inference failed for: r0v41, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r2v4, types: [T, X.10xn] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(android.view.ViewGroup r18, int r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2261681DXn.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2261681DXn(Fragment fragment, FragmentActivity fragmentActivity, InterfaceC1477705jg onAwemeClickListener, InterfaceC869940Xxl onViewAttachedToWindowListener, String str, String str2, boolean z) {
        String str3;
        super(true);
        Intrinsics.checkNotNullParameter(onAwemeClickListener, "onAwemeClickListener");
        Intrinsics.checkNotNullParameter(onViewAttachedToWindowListener, "onViewAttachedToWindowListener");
        this.B = fragmentActivity;
        this.C = fragment;
        this.D = z;
        this.E = onAwemeClickListener;
        this.F = onViewAttachedToWindowListener;
        this.G = str;
        this.H = str2;
        if (z) {
            str3 = "personal_homepage";
        } else {
            str3 = "others_homepage";
        }
        this.K = str3;
        this.N = 16;
        this.f4727O = true;
        this.W = new C1DY2(this);
        this.f4728X = -1;
        this.f4729Y = true;
        this.H0 = -1L;
    }
}
