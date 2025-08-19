package X;

import Y.ACListenerS11S0101000_13;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552050LeC extends RecyclerView.Adapter<C552060LeD> {
    public final InterfaceC549230LZe a;
    public List<? extends SheetAction> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C552050LeC(InterfaceC549230LZe listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C552060LeD holder = (C552060LeD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Animation animation = holder.a.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        super.onViewDetachedFromWindow(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C552060LeD holder = (C552060LeD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < getItemCount()) {
            this.b.get(adapterPosition).onIconViewAttachedToWindow(holder.a);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d20e3, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C552060LeD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        float f;
        C552060LeD holder = (C552060LeD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a.setImageDrawable(holder.a.getContext().getResources().getDrawable(this.b.get(i).iconId()));
        this.b.get(i).setLabel(holder.b);
        View view = holder.c;
        if (this.b.get(i).badge()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
        ImageView imageView = holder.a;
        float f2 = 1.0f;
        if (this.b.get(i).enable()) {
            f = 1.0f;
        } else {
            f = 0.34f;
        }
        imageView.setAlpha(f);
        DmtTextView dmtTextView = holder.b;
        if (!this.b.get(i).enable()) {
            f2 = 0.34f;
        }
        dmtTextView.setAlpha(f2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS11S0101000_13(i, this, 4));
    }
}
