package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0abU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945530abU extends AbstractC945540abV {
    public final InterfaceC945500abR d;
    public final int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C945520abT) {
            C945520abT c945520abT = (C945520abT) holder;
            c945520abT.getClass();
            Context context = c945520abT.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HotSearchItem hotSearchItem = c945520abT.i;
            if (hotSearchItem != null) {
                numValueOf = Integer.valueOf(hotSearchItem.getPosition());
            } else {
                numValueOf = null;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_show", (Map<String, String>) C1320190kLm.LIZLLL(context, hotSearchItem, false, numValueOf), "com.ss.android.ugc.aweme.hotspot.list.RelatedHotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.RelatedHotSpotViewHolder", "reportMob", "()V", "0");
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0abW] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                int i2 = C945520abT.j;
                return C945510abS.LIZ(parent, this.d, this.e);
            }
            int i3 = C945520abT.j;
            return C945510abS.LIZ(parent, this.d, this.e);
        }
        int i4 = C1249004nt.a;
        ?? r3 = new InterfaceC1249204nv() { // from class: X.0abW
            @Override // X.InterfaceC1249204nv
            public final void LIZ() {
                C945530abU c945530abU = this.LIZ;
                c945530abU.b.addAll(c945530abU.c);
                C945530abU c945530abU2 = this.LIZ;
                c945530abU2.notifyItemRangeInserted(c945530abU2.b.size(), this.LIZ.c.size());
                C945530abU c945530abU3 = this.LIZ;
                c945530abU3.notifyItemRangeRemoved(c945530abU3.b.size(), 1);
                this.LIZ.a.setExpandedRelatedWords(true);
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d15f4, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1249004nt(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        boolean z;
        long jLongValue;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (getItemViewType(i) == 1) {
            final C945520abT c945520abT = (C945520abT) holder;
            CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList = this.b;
            HotSearchItem hotSearchItem = null;
            if (copyOnWriteArrayList != null) {
                hotSearchItem = copyOnWriteArrayList.get(i);
            }
            if (hotSearchItem != null) {
                c945520abT.i = hotSearchItem;
                c945520abT.e.setText(c945520abT.itemView.getContext().getString(R.string.__res_0x7f113a00, Integer.valueOf(hotSearchItem.getVideoCount())));
                DmtTextView dmtTextView = c945520abT.d;
                String desc = hotSearchItem.getDesc();
                if (desc != null && desc.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!Boolean.valueOf(z).booleanValue() || desc == null) {
                    desc = hotSearchItem.getWord();
                }
                dmtTextView.setText(desc);
                c945520abT.e.setVisibility(8);
                TimonTransmit.android_view_View_post(c945520abT.d, new Runnable() { // from class: X.0abX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z2;
                        if (c945520abT.d.getLineCount() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ViewUtils.LJIILL(z2, c945520abT.e);
                    }
                });
                DmtTextView dmtTextView2 = c945520abT.c;
                Context context = c945520abT.itemView.getContext();
                Long eventTime = hotSearchItem.getEventTime();
                if (eventTime != null) {
                    jLongValue = eventTime.longValue();
                } else {
                    jLongValue = 0;
                }
                dmtTextView2.setText(C207520162h.LIZJ(jLongValue * 1000, context));
                Activity activity = ViewUtils.getActivity(c945520abT.itemView.getContext());
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                FragmentActivity fragmentActivity = (FragmentActivity) activity;
                c945520abT.h2(C1319970kLQ.LIZLLL(fragmentActivity), C1319970kLQ.LIZJ(fragmentActivity));
            } else {
                c945520abT.getClass();
            }
            ViewUtils.LJIILIIL(c945520abT.g, 0);
            ViewUtils.LJIILIIL(c945520abT.h, 0);
            if (i == 0) {
                ViewUtils.LJIILIIL(c945520abT.g, 4);
            }
            if (i == this.b.size() - 1 && this.a.getExpandedRelatedWords()) {
                ViewUtils.LJIILIIL(c945520abT.h, 4);
            }
            if (this.c.size() == 0 && i == this.b.size() - 1) {
                ViewUtils.LJIILIIL(c945520abT.h, 4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C945530abU(HotSearchItem item, InterfaceC945500abR mListener, int i) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.d = mListener;
        this.e = i;
    }
}
