package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenItemViewHolder;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655290PgK extends C0XF0<MusicPanel, WantListenItemViewHolder> {
    public final InterfaceC655990PhS b;

    public C655290PgK(InterfaceC655990PhS songListViewCallback) {
        Intrinsics.checkNotNullParameter(songListViewCallback, "songListViewCallback");
        this.b = songListViewCallback;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, MusicPanel musicPanel) {
        WantListenItemViewHolder viewHolder2 = (WantListenItemViewHolder) viewHolder;
        MusicPanel data = musicPanel;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        viewHolder2.LLLJ(data, TriggerType.Bind);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d9e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new WantListenItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }
}
