package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742740vLJ extends BaseAdapter<C1742600vL5> {
    public final boolean A;
    public boolean B;
    public final int x;
    public final C0BCD y;
    public final RecyclerView z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < this.mItems.size()) {
            return ((C1742600vL5) this.mItems.get(i)).LIZ;
        }
        return super.getItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof C1742730vLI) {
            int i = this.x;
            C1742730vLI c1742730vLI = (C1742730vLI) holder;
            int iIntValue = c1742730vLI.i;
            Integer num = ((C1742600vL5) this.mItems.get(iIntValue)).LIZLLL;
            if (num != null) {
                iIntValue -= num.intValue();
            }
            EmojiBusinessMobHelper.LJJIFFI(i, "emoji_store_list", iIntValue, c1742730vLI.h);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                int i2 = C1742730vLI.j;
                return C0BI4.LIZ(parent, this.y);
            }
            int i3 = C1742770vLM.e;
            C0BCD listener = this.y;
            Intrinsics.checkNotNullParameter(listener, "listener");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f96, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1742770vLM(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
        }
        int i4 = C1742800vLP.a;
        C0BCD listener2 = this.y;
        Intrinsics.checkNotNullParameter(listener2, "listener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f97, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS40S0100000_2(listener2, 4683));
        C1474605jB.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, parent.getContext().getString(R.string.__res_0x7f112b0b));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1742800vLP(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, listener2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, final int r9) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1742740vLJ.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C1742740vLJ(int i, EmojiStoreActivity.AnonymousClass4 listener, RecyclerView rv, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.x = i;
        this.y = listener;
        this.z = rv;
        this.A = z;
    }
}
