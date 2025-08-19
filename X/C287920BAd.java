package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287920BAd extends RecyclerView.Adapter<C287930BAe> {
    public boolean a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup root, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d02a6, root, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C287930BAe(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C287930BAe vh = (C287930BAe) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        if (this.a) {
            TextView textView = vh.a;
            if (textView != null) {
                Drawable background = textView.getBackground();
                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.BGInputReverse));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.TextReverse));
                return;
            }
            return;
        }
        TextView textView2 = vh.a;
        if (textView2 == null) {
            return;
        }
        textView2.setBackgroundDrawable(textView2.getResources().getDrawable(R.drawable.__res_0x7f080550));
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.__res_0x7f060095));
    }
}
