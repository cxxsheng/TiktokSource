package X;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.vs.panel.viewholder.VSGiftDialogViewHolder;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.180R, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C180R extends RecyclerView.Adapter<C180T<AbsPanel<?>>> {
    public final C1649910sva a;
    public final List<AbsPanel<?>> b;
    public final LayoutInflater c;
    public final C1647940ssP d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
    }

    public final AbsPanel<?> LLLLJI(long j) {
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            AbsPanel<?> absPanel = (AbsPanel) it.next();
            if (absPanel != null && absPanel.LIZJ() == j) {
                return absPanel;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < ((ArrayList) this.b).size()) {
            AbsPanel absPanel = (AbsPanel) ((ArrayList) this.b).get(i);
            if (absPanel != null) {
                return absPanel.LIZ;
            }
            return super.getItemViewType(i);
        }
        return super.getItemViewType(i);
    }

    public final void LLLLIL(List list) {
        AbsPanel.GiftPanelSelectType giftPanelSelectType;
        if (list == null) {
            return;
        }
        ((ArrayList) this.b).clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbsPanel absPanel = (AbsPanel) it.next();
            AbsPanel<?> absPanelLIZLLL = C1648290ssy.LIZLLL();
            if (absPanelLIZLLL != null && absPanelLIZLLL.LIZJ() == absPanel.LIZJ()) {
                AbsPanel<?> absPanelLIZLLL2 = C1648290ssy.LIZLLL();
                if (absPanelLIZLLL2 != null) {
                    giftPanelSelectType = absPanelLIZLLL2.LIZLLL;
                } else {
                    giftPanelSelectType = null;
                }
                absPanel.LIZLLL = giftPanelSelectType;
            } else {
                absPanel.LIZLLL = AbsPanel.GiftPanelSelectType.IDLE;
            }
            ((ArrayList) this.b).add(absPanel);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        MutableLiveData<C2459209db> mutableLiveData;
        C2459209db value;
        String str;
        VSGiftDialogViewHolder vSGiftDialogViewHolder;
        C180T liveGiftViewHolder = (C180T) viewHolder;
        Intrinsics.checkNotNullParameter(liveGiftViewHolder, "liveGiftViewHolder");
        AbsPanel absPanel = (AbsPanel) ((ArrayList) this.b).get(i);
        if (absPanel != null) {
            Integer numValueOf = Integer.valueOf(absPanel.LIZ);
            if (numValueOf.intValue() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                numValueOf.intValue();
                liveGiftViewHolder.itemView.setVisibility(4);
            }
            C1649910sva c1649910sva = this.a;
            if (c1649910sva != null && (mutableLiveData = c1649910sva.b) != null && (value = mutableLiveData.getValue()) != null && (str = value.c) != null && (liveGiftViewHolder instanceof VSGiftDialogViewHolder) && (vSGiftDialogViewHolder = (VSGiftDialogViewHolder) liveGiftViewHolder) != null) {
                vSGiftDialogViewHolder.t2().LJI(str);
            }
            liveGiftViewHolder.a = i;
            liveGiftViewHolder.h2(absPanel);
            this.e = Math.max(i, this.e);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        float fDip2Px;
        int i2;
        WindowManager windowManager;
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = this.c.inflate(R.layout.__res_0x7f0d3828, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        VSGiftDialogViewHolder vSGiftDialogViewHolder = new VSGiftDialogViewHolder(viewInflate, this.d);
        vSGiftDialogViewHolder.C = false;
        vSGiftDialogViewHolder.B = false;
        Context context = vSGiftDialogViewHolder.itemView.getContext();
        if (context != null) {
            Point point = new Point();
            Object systemService = context.getSystemService("window");
            if (systemService != null && (systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                defaultDisplay.getSize(point);
            }
            if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
                if (this.d.c) {
                    i2 = point.x / 4;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vSGiftDialogViewHolder.itemView, new ViewGroup.LayoutParams(i2, (int) UIUtils.dip2Px(context, 110.0f)));
                } else {
                    fDip2Px = UIUtils.dip2Px(context, 364.0f);
                }
            } else {
                fDip2Px = UIUtils.dip2Px(context, 375.0f);
            }
            i2 = (int) (fDip2Px / 4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vSGiftDialogViewHolder.itemView, new ViewGroup.LayoutParams(i2, (int) UIUtils.dip2Px(context, 110.0f)));
        }
        return vSGiftDialogViewHolder;
    }

    public C180R(Context context, C1647940ssP viewModel, C1649910sva c1649910sva) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = c1649910sva;
        this.b = new ArrayList();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.c = layoutInflaterFrom;
        this.d = viewModel;
        this.e = -1;
    }
}
