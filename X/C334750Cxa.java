package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334750Cxa extends C343520DRz {
    public InterfaceC333440CvT g;

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onDestroy() {
    }

    public final boolean LLLLLIL() {
        if (this.g != null) {
            return true;
        }
        return false;
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return super.getItemCount() + (LLLLLIL() ? 1 : 0);
    }

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        onViewAttachedToWindow((C334750Cxa) viewHolder);
    }

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        onViewDetachedFromWindow((C334750Cxa) viewHolder);
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (LLLLLIL()) {
            if (i == 0) {
                return 100;
            }
            return super.getItemViewType(i - 1);
        }
        return super.getItemViewType(i);
    }

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onViewAttachedToWindow(TransitionViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (LLLLLIL()) {
            boolean z = holder instanceof C334740CxZ;
        }
    }

    @Override // X.C343520DRz, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onViewDetachedFromWindow(TransitionViewHolder holder) {
        InterfaceC333440CvT interfaceC333440CvT;
        PlayerBlock player;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (LLLLLIL() && (holder instanceof C334740CxZ) && (interfaceC333440CvT = this.g) != null && (player = interfaceC333440CvT.getPlayer()) != null) {
            player.LJJII(true);
        }
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(i, (TransitionViewHolder) viewHolder);
    }

    @Override // X.C343520DRz, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    @Override // X.C343520DRz
    /* renamed from: LLLLJI */
    public final void onBindViewHolder(int i, TransitionViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LLLLLIL()) {
            if (i > 0) {
                super.onBindViewHolder(i - 1, holder);
                return;
            }
            return;
        }
        super.onBindViewHolder(i, holder);
    }

    @Override // X.C343520DRz
    /* renamed from: LLLLL */
    public final TransitionViewHolder onCreateViewHolder(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 2) {
            if (i != 100) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d41, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C0DSC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d45, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            InterfaceC333440CvT interfaceC333440CvT = this.g;
            Intrinsics.checkNotNull(interfaceC333440CvT);
            C334740CxZ c334740CxZ = new C334740CxZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, interfaceC333440CvT);
            Intrinsics.checkNotNull(c334740CxZ, "null cannot be cast to non-null type com.bytedance.android.shopping.gallery2.playerblockcompat.VideoPlayerBlockCompatVH");
            return c334740CxZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d44, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        C0DS1 c0ds1 = new C0DS1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        this.c.add(c0ds1);
        return c0ds1;
    }
}
