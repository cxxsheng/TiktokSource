package X;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.discover.model.HotSearchEntity;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.experiment.NearbyJankOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.PageLoadReporter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017690cTs extends AbstractC1017700cTt implements InterfaceC1017730cTw {
    public final SparseIntArray L;
    public final C1017740cTx M;
    public final C1017670cTq N;

    /* renamed from: O, reason: collision with root package name */
    public C1018020cUP f2803O;
    public List<InterfaceC1007240cD1<List<? extends Aweme>>> P;
    public final C1017710cTu Q;

    @Override // X.InterfaceC1017730cTw
    public final void LLFFF() {
        this.L.clear();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return super.getBasicItemCount();
    }

    @Override // X.AbstractC1017700cTt
    public final List<InterfaceC1007240cD1<List<? extends Aweme>>> LLLZIL() {
        if (this.P == null) {
            this.P = Arrays.asList(this.M, this.N);
        }
        return this.P;
    }

    @Override // X.AbstractC1017700cTt
    public final C1018020cUP LLLZL() {
        if (this.f2803O == null) {
            this.f2803O = new C1018020cUP(this.H, this.E, this.C, this.B, this.G, this.D, this.M, this.N);
        }
        return this.f2803O;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
        dmtStatusView.setPadding(0, 0, 0, (int) UIUtils.dip2Px(dmtStatusView.getContext(), 32.0f));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (NearbyJankOptAB.LJ) {
            int i2 = this.L.get(i, -1);
            if (-1 == i2) {
                int itemViewType = super.getItemViewType(i);
                this.L.put(i, itemViewType);
                return itemViewType;
            }
            return i2;
        }
        return super.getItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        if (NearbyJankOptAB.LJ) {
            try {
                registerAdapterDataObserver(this.Q);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.nea42", "oatt1trec8v", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        if (NearbyJankOptAB.LJ) {
            try {
                unregisterAdapterDataObserver(this.Q);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.not1.sta9.f.ada.nea42", "odet2frec8v", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    @Override // X.AbstractC1017700cTt, X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if ((layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) && this.x != null && viewHolder.getLayoutPosition() == 0) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
        }
        PageLoadReporter.LJIJJLI(this.B).LJIILLIIL();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof C1334180kiL) {
            View view = viewHolder.itemView;
            if (view instanceof DmtStatusView) {
                TextView textView = (TextView) ((DmtStatusView) view).getStatusView(1);
                Context context = textView.getContext();
                if (C1003020c6D.LIZ()) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                }
                Lazy lazy = NearbyUtils.LIZ;
                textView.setText(context.getString(R.string.__res_0x7f11226e));
            }
        }
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.with("bpea-samecity_twocolumn_feed_load_trytolocate_cache_first"), null);
        super.onBindFooterViewHolder(viewHolder);
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        if (viewHolderOnCreateFooterViewHolder.itemView instanceof DmtStatusView) {
            Context context = viewGroup.getContext();
            DmtStatusView dmtStatusView = (DmtStatusView) viewHolderOnCreateFooterViewHolder.itemView;
            int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
            int iDip2Px2 = (int) UIUtils.dip2Px(context, 16.0f);
            TextView textView = (TextView) dmtStatusView.getStatusView(1);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setTextSize(1, 14.0f);
            textView.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
            TextView textView2 = (TextView) dmtStatusView.getStatusView(2);
            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
            textView2.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) dmtStatusView.getLayoutParams();
            marginLayoutParams.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, marginLayoutParams);
        }
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // X.AbstractC1017700cTt, X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(final RecyclerView.ViewHolder viewHolder, final int i) {
        super.onBindBasicViewHolder(viewHolder, i);
        if (!Keva.getRepo("nearbyr").getBoolean("low_active_user_guided", false) && C212800l9.LIZ) {
            if (i == 0 || i == 1) {
                TimonTransmit.android_view_View_post(viewHolder.itemView, new Runnable() { // from class: X.048W
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        EventBusWrapper.post(new C048V(viewHolder.itemView.getWidth(), viewHolder.itemView.getHeight(), i));
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cTu] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0cTx] */
    public C1017690cTs(AbstractC1017750cTy abstractC1017750cTy, String str, InterfaceC1477705jg interfaceC1477705jg, InterfaceC869940Xxl<AbstractC874350YBq> interfaceC869940Xxl, int i, int i2) {
        super(abstractC1017750cTy, str, interfaceC1477705jg, interfaceC869940Xxl, i2);
        this.L = new SparseIntArray();
        this.Q = new RecyclerView.AdapterDataObserver() { // from class: X.0cTu
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i3, int i4) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i3, int i4) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i3, int i4) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i3, int i4, int i5) {
                this.LIZ.LLFFF();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i3, int i4, Object obj) {
                this.LIZ.LLFFF();
            }
        };
        this.M = new InterfaceC1007240cD1<List<? extends Aweme>>() { // from class: X.0cTx
            public String LIZ;

            @Override // X.InterfaceC1007240cD1
            public final void LIZ() {
            }

            @Override // X.InterfaceC1007240cD1
            public final void LIZIZ(List<? extends Aweme> list) {
                Object next;
                List<HotSearchItem> list2;
                List<HotSearchItem> listTake;
                List<? extends Aweme> list3 = list;
                String strRelease = null;
                if (list3 != null && !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((Aweme) next).getAwemeType() == 104) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    Aweme aweme = (Aweme) next;
                    if (aweme != null) {
                        HotSearchEntity cellHotSpotData = aweme.getCellHotSpotData();
                        if (cellHotSpotData != null && (list2 = cellHotSpotData.getList()) != null && (listTake = CollectionsKt___CollectionsKt.take(list2, 3)) != null) {
                            for (HotSearchItem hotSearchItem : listTake) {
                                if (strRelease == null) {
                                    strRelease = "";
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strRelease);
                                sb.append(hotSearchItem.getWord());
                                strRelease = StringBuilderCache.release(sb);
                            }
                        }
                        Intrinsics.areEqual(strRelease, this.LIZ);
                        this.LIZ = strRelease;
                        return;
                    }
                    return;
                }
                this.LIZ = null;
            }
        };
        this.N = new C1017670cTq();
    }
}
