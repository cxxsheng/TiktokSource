package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QVQ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QVQ extends RecyclerView.Adapter<C0QVR> {
    public boolean a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1db9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0QVR(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0QVR holder = (C0QVR) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = holder.b;
        if (textView != null) {
            C0QZ3 c0qz3 = new C0QZ3();
            c0qz3.LIZLLL(0);
            Context context = holder.b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c0qz3.LIZJ(UIUtils.dip2Px(context, 2.0f));
            c0qz3.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.b.getResources(), R.color.__res_0x7f060078));
            textView.setBackground(c0qz3.LIZ());
        }
        if (this.a) {
            TextView textView2 = holder.b;
            Drawable background = textView2.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.BGInputReverse));
            holder.c.getHierarchy().setPlaceholderImage(R.color.BGInputReverse);
            return;
        }
        holder.c.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060078);
    }
}
