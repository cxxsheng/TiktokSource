package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C288050BAq extends RecyclerView.Adapter<AbstractC288060BAr<BaseSticker>> {
    public BaseSticker b;
    public InterfaceC288020BAn d;
    public final List<BaseSticker> a = new CopyOnWriteArrayList();
    public int c = -1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((CopyOnWriteArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = ((CopyOnWriteArrayList) this.a).get(i);
        if (obj instanceof C733480Sj9) {
            return 1;
        }
        if (obj instanceof TextStickerV2) {
            return 2;
        }
        if (obj instanceof C733600SjL) {
            return 3;
        }
        throw new IllegalStateException("not support type");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC288060BAr holder = (AbstractC288060BAr) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        BaseSticker baseSticker = (BaseSticker) ((CopyOnWriteArrayList) this.a).get(i);
        if (Intrinsics.areEqual(baseSticker, this.b)) {
            this.c = i;
        }
        holder.h2(baseSticker, Intrinsics.areEqual(baseSticker, this.b));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36f9, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C0BO6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d);
                }
                throw new IllegalStateException("not support type");
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36f8, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C736260Snd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.d);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d45, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C736280Snf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.d);
    }
}
