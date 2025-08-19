package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08RS, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08RS extends RecyclerView.Adapter<C08RR> {
    public final C08RP a;
    public List<C2166608Ub> b;
    public SessionInfo c;
    public final Boolean d = Boolean.FALSE;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C2166608Ub> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C08RS(C08RP c08rp) {
        this.a = c08rp;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C08RR.d;
        C08RP c08rp = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d171a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08RR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c08rp);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C2166608Ub c2166608Ub;
        C08RR holder = (C08RR) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C2166608Ub> list = this.b;
        if (list != null) {
            c2166608Ub = list.get(i);
        } else {
            c2166608Ub = null;
        }
        SessionInfo sessionInfo = this.c;
        Boolean bool = this.d;
        holder.getClass();
        if (c2166608Ub != null && c2166608Ub.LIZLLL()) {
            holder.c = holder.a.getBackground();
            if (sessionInfo == null || !sessionInfo.getFromHalfScreen()) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    holder.a.setBackgroundResource(R.drawable.im_tray_phrase_item_bg_chat_full_bg);
                } else {
                    holder.a.setBackground(holder.c);
                }
            }
            holder.b = c2166608Ub;
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.a, R.id._2v__res_0x7f0abb8c)).setText(c2166608Ub.LIZ());
        }
    }
}
