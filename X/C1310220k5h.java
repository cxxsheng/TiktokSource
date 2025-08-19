package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310220k5h extends RecyclerView.Adapter<AbstractC1310200k5f> {
    public final C1310450k64 a;
    public final List<Aweme> b = new ArrayList();
    public int c = -1;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C1310220k5h(C1310450k64 c1310450k64) {
        this.a = c1310450k64;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= ((ArrayList) this.b).size()) {
            return 0;
        }
        return C21629519e6.LJJJIL((Aweme) ((ArrayList) this.b).get(i)) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1310200k5f vh = (AbstractC1310200k5f) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        vh.h2(i, this.c, (Aweme) ((ArrayList) this.b).get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36e3, parent, false);
        if (i == 1) {
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new RecyclerView.LayoutParams((ScreenUtils.getScreenWidth(context) * 2) / 3, (((ScreenUtils.getScreenWidth(context) * 2) / 3) * 395) / 247));
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
            return new C1310210k5g(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNull(context2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new RecyclerView.LayoutParams((ScreenUtils.getScreenWidth(context2) * 2) / 3, (((ScreenUtils.getScreenWidth(context2) * 2) / 3) * 395) / 247));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return new C1310230k5i(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        String aid;
        String aid2;
        AbstractC1310200k5f holder = (AbstractC1310200k5f) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty()) {
            Aweme aweme = (Aweme) ((ArrayList) this.b).get(i);
            Aweme aweme2 = holder.a;
            String strLIZ = null;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            if (Intrinsics.areEqual(aid, aid2) && aweme != null) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.or__res_0x7f0a62a4);
                AwemeStatistics statistics = aweme.getStatistics();
                if (statistics != null) {
                    strLIZ = C874400YBv.LIZ(statistics.getDiggCount());
                }
                textView.setText(strLIZ);
                return;
            }
            return;
        }
        holder.h2(i, this.c, (Aweme) ((ArrayList) this.b).get(i));
    }
}
