package X;

import Y.ACListenerS12S0101000_16;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.commercialize.model.AdSearchProductInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877330YNc extends RecyclerView.Adapter<C877340YNd> {
    public final List<AdSearchProductInfo> a;
    public InterfaceC674520QRb b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C877330YNc(List<AdSearchProductInfo> searchAdProductInfoList) {
        Intrinsics.checkNotNullParameter(searchAdProductInfoList, "searchAdProductInfoList");
        this.a = searchAdProductInfoList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d20d1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C877340YNd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C877340YNd holder = (C877340YNd) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i <= this.a.size() - 1) {
            AdSearchProductInfo adSearchProductInfo = this.a.get(i);
            FrescoHelper.LIZJ(holder.a, adSearchProductInfo.getImageUrl());
            holder.b.setText(adSearchProductInfo.getTitle());
            holder.c.setText(adSearchProductInfo.getSource());
            Context context = holder.a.getContext();
            holder.b.setTextColor(C877350YNe.LIZ(this.c, R.color.__res_0x7f0601ad, R.color.__res_0x7f0601ae));
            holder.c.setTextColor(C877350YNe.LIZ(this.c, R.color.__res_0x7f060291, R.color.__res_0x7f0601c0));
            View view = holder.itemView;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(context, 2.0f));
            gradientDrawable.setColor(C877350YNe.LIZ(this.c, R.color.__res_0x7f060127, R.color.__res_0x7f06004e));
            view.setBackground(gradientDrawable);
            if (i == 0) {
                C1214150hak.LJI(holder.itemView, (int) UIUtils.dip2Px(context, 16.0f));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS12S0101000_16(this, i, 3));
        }
    }
}
