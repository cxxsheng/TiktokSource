package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.SelfFansGroupListFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.IAction;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.OperationBannerViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other.PublicGroupOtherViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.self.NewSelfGroupShowHintViewHolder;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.self.NewSelfGroupViewHolder;
import com.ss.android.ugc.aweme.im.sdk.monitor.ImMonitorHelper;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05d7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1437005d7 extends AbstractC1334170kiK implements InterfaceC1835680xlD, InterfaceC1726530uvA {
    public final RecyclerView v;
    public final SelfFansGroupListFragment w;
    public IAction x;
    public List<SelfFansGroup> y;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.y.size();
    }

    @Override // X.InterfaceC1835680xlD
    public final void LJJIL(int i) {
        notifyItemRemoved(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        SelfFansGroup selfFansGroup = this.y.get(i);
        if (selfFansGroup != null) {
            return selfFansGroup.LJIIIZ;
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        OperationBannerViewHolder operationBannerViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof OperationBannerViewHolder) && (operationBannerViewHolder = (OperationBannerViewHolder) holder) != null) {
            IMLog iMLog = IMLog.LIZ;
            FansGroupBannerRecyclerView fansGroupBannerRecyclerView = operationBannerViewHolder.d;
            if (fansGroupBannerRecyclerView != null) {
                fansGroupBannerRecyclerView.setAutoPlay(false);
            }
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C1435605ct c1435605ct;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1436805d5) {
            SelfFansGroupListFragment selfFansGroupListFragment = this.w;
            if (!selfFansGroupListFragment.k) {
                selfFansGroupListFragment.k = true;
                C1437305dA c1437305dA = ((C1436805d5) holder).d;
                if (c1437305dA == null || (strLIZJ = c1437305dA.LIZJ()) == null) {
                    strLIZJ = "";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("banner_id", strLIZJ);
                C1866710yZG.LJFF("fan_group_banner_show", c1849320y7D.builder());
            }
        }
        if ((holder instanceof C1435605ct) && (c1435605ct = (C1435605ct) holder) != null) {
            c1435605ct.onAttachedToWindow();
        }
    }

    @Override // X.InterfaceC1726530uvA
    public final void LJJIJIIJI(int i, int i2) {
        notifyItemMoved(i, i2);
    }

    public C1437005d7(RecyclerView recyclerView, SelfFansGroupListFragment fragment) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = recyclerView;
        this.w = fragment;
        this.y = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C1435605ct) {
            ((C1435605ct) viewHolder).i2(this.y.get(i), i);
        }
        MonitorData monitorDataLIZ = ImMonitorHelper.LIZ("im_self_fans_group_activity");
        if (monitorDataLIZ != null) {
            monitorDataLIZ.endInViewHolder(this.v, i);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 6) {
                            if (i != 8) {
                                if (i != 9) {
                                    int i2 = C1436805d5.h;
                                    if (i == 5) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a2b, parent, false);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a28, parent, false);
                                    }
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    C1436805d5 c1436805d5 = new C1436805d5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    c1436805d5.c = this.x;
                                    return c1436805d5;
                                }
                                int i3 = PublicGroupOtherViewHolder.f;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a2f, parent, false);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                                PublicGroupOtherViewHolder publicGroupOtherViewHolder = new PublicGroupOtherViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                                publicGroupOtherViewHolder.c = this.x;
                                return publicGroupOtherViewHolder;
                            }
                            int i4 = C1435005cn.f;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a27, parent, false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                            C1435005cn c1435005cn = new C1435005cn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                            c1435005cn.c = this.x;
                            return c1435005cn;
                        }
                        int i5 = OperationBannerViewHolder.l;
                        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d1a29, (ViewGroup) null);
                        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                        OperationBannerViewHolder operationBannerViewHolder = new OperationBannerViewHolder(viewInflate);
                        operationBannerViewHolder.c = this.x;
                        return operationBannerViewHolder;
                    }
                    int i6 = C1437105d8.a;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a2a, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                    return new C1437105d8(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                }
                int i7 = C1436505d2.g;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a2c, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                return new C1436505d2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
            }
            int i8 = NewSelfGroupShowHintViewHolder.j;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a2e, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
            NewSelfGroupShowHintViewHolder newSelfGroupShowHintViewHolder = new NewSelfGroupShowHintViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
            newSelfGroupShowHintViewHolder.c = this.x;
            return newSelfGroupShowHintViewHolder;
        }
        int i9 = NewSelfGroupViewHolder.l;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a2d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
        NewSelfGroupViewHolder newSelfGroupViewHolder = new NewSelfGroupViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
        newSelfGroupViewHolder.c = this.x;
        return newSelfGroupViewHolder;
    }

    @Override // X.InterfaceC1835680xlD
    public final void LLLLIILL(int i, int i2, int[] additionalPosChange) {
        Intrinsics.checkNotNullParameter(additionalPosChange, "additionalPosChange");
        notifyItemMoved(i, i2);
        notifyItemChanged(i);
        notifyItemChanged(i2);
        if (additionalPosChange.length != 0) {
            for (int i3 : additionalPosChange) {
                notifyItemChanged(i3);
            }
        }
    }
}
