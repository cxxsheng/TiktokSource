package X;

import Y.ACListenerS16S0200000_2;
import Y.AObjectS299S0100000_8;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05VL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05VL extends RecyclerView.Adapter<C05VM> {
    public final List<C383870Euc> a;
    public final Function1<C383870Euc, Unit> b;
    public C383870Euc c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C05VL(List pages, AObjectS299S0100000_8 pageSelectCallback) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(pageSelectCallback, "pageSelectCallback");
        this.a = pages;
        this.b = pageSelectCallback;
        this.c = (C383870Euc) CollectionsKt___CollectionsKt.first(pages);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        AppCompatTextView appCompatTextView = new AppCompatTextView(parent.getContext());
        appCompatTextView.setTextSize(12.0f);
        int iDip2Px = (int) UIUtils.dip2Px(appCompatTextView.getContext(), 6.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(appCompatTextView.getContext(), 8.0f);
        appCompatTextView.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
        appCompatTextView.setBackgroundResource(R.drawable.im_contact_picker_filter_button);
        return new C05VM(appCompatTextView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C05VM holder = (C05VM) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C383870Euc c383870Euc = this.a.get(i);
        if (this.a.indexOf(this.c) == i) {
            holder.a.setTextColor(C817760Vvn.LIZIZ(R.color.TextPrimary));
            ViewExtensionFunctionsKt.setBold(holder.a, true, false);
        } else {
            holder.a.setTextColor(C817760Vvn.LIZIZ(R.color.__res_0x7f060198));
            ViewExtensionFunctionsKt.setBold(holder.a, false, false);
        }
        holder.a.setText(c383870Euc.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS16S0200000_2(this, c383870Euc, 668));
    }
}
