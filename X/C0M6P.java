package X;

import Y.ACListenerS40S0100000_2;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6P, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6P extends C0M6U {
    public final MediaChooseViewModel2 j;
    public boolean k;
    public final long l;

    public final boolean LLLLLJLJLL() {
        if (this.k && super.getItemCount() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.C0M6T, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (LLLLLJLJLL()) {
            return super.getItemCount() + 1;
        }
        return super.getItemCount();
    }

    @Override // X.C0M6T, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        if (LLLLLJLJLL()) {
            if (i == 0) {
                return this.l;
            }
            return super.getItemId(i - 1);
        }
        return super.getItemId(i);
    }

    @Override // X.C0M6T, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (LLLLLJLJLL()) {
            if (i == 0) {
                return 3;
            }
            return super.getItemViewType(i - 1);
        }
        return super.getItemViewType(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0M6P(MediaChooseViewModel2 vm, ImFastScrollRecyclerView recyclerView) {
        super(vm, recyclerView);
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.j = vm;
        this.l = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    @Override // X.C0M6U, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 3) {
            int i2 = C1388105Oq.b;
            return C1388205Or.LIZ(parent, this.j);
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNull(viewHolderOnCreateViewHolder);
        return viewHolderOnCreateViewHolder;
    }

    @Override // X.C0M6T, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (LLLLLJLJLL()) {
            if (i == 0) {
                if (holder instanceof C1388105Oq) {
                    C1388105Oq c1388105Oq = (C1388105Oq) holder;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1388105Oq.itemView, new ACListenerS40S0100000_2(c1388105Oq, 2));
                    return;
                }
                return;
            }
            super.onBindViewHolder(holder, i - 1);
            return;
        }
        super.onBindViewHolder(holder, i);
    }
}
