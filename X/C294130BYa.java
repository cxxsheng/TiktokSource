package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294130BYa extends C0XF0<C294150BYc, C294140BYb> {
    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c9b, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C294140BYb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C294150BYc c294150BYc) {
        C294140BYb holder = (C294140BYb) viewHolder;
        C294150BYc item = c294150BYc;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = item.LIZ;
        Intrinsics.checkNotNull(holder.itemView, "null cannot be cast to non-null type android.widget.TextView");
        switch (i) {
            case 0:
                holder.h2(C1621630sBy.LIZJ(60.0f));
                View view = holder.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view).setText(R.string.__res_0x7f119cb4);
                break;
            case 1:
                holder.h2(C1621630sBy.LIZJ(60.0f));
                View view2 = holder.itemView;
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view2).setText(R.string.__res_0x7f119cb5);
                break;
            case 2:
                holder.h2(-1);
                View view3 = holder.itemView;
                Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view3).setText(R.string.__res_0x7f11a99e);
                break;
            case 3:
                holder.h2(-1);
                View view4 = holder.itemView;
                Intrinsics.checkNotNull(view4, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view4).setText(R.string.__res_0x7f11a99d);
                break;
            case 4:
                holder.h2(C1621630sBy.LIZJ(60.0f));
                View view5 = holder.itemView;
                Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view5).setText(R.string.__res_0x7f11a99d);
                break;
            case 5:
                holder.h2(-1);
                View view6 = holder.itemView;
                Intrinsics.checkNotNull(view6, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view6).setText(R.string.__res_0x7f11a7bb);
                break;
            case 6:
                holder.h2(C1621630sBy.LIZJ(60.0f));
                View view7 = holder.itemView;
                Intrinsics.checkNotNull(view7, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) view7).setText(R.string.__res_0x7f11a7bb);
                break;
        }
    }
}
