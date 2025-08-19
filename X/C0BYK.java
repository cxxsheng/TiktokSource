package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.TalkRoomNormalApplyTitleViewHolder;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BYK extends C0XF0<C0BYJ, TalkRoomNormalApplyTitleViewHolder> {
    public final BaseTalkApplyListPresenter b;
    public final LinkedList<?> c;

    public C0BYK(BaseTalkApplyListPresenter baseTalkApplyListPresenter, LinkedList<?> linkedList) {
        this.b = baseTalkApplyListPresenter;
        this.c = linkedList;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0BYJ c0byj) {
        TalkRoomNormalApplyTitleViewHolder holder = (TalkRoomNormalApplyTitleViewHolder) viewHolder;
        C0BYJ item = c0byj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.h2(item.LIZ, item.LIZIZ, item.LIZJ);
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d45, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new TalkRoomNormalApplyTitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
    }
}
