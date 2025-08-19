package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U3I, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U3I extends RecyclerView.Adapter<C0U3J> implements C08NF {
    public final List<C0U4F> a;
    public final C08NF b;
    public final C0U3H c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // X.C08NF
    public final void LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b.LIZ(i, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup root, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d02a5, root, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0U3J(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0U3J vh = (C0U3J) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        C0U4F item = this.a.get(i);
        vh.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = vh.b;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("# ");
            sb.append(item.LIZ.challengeName);
            textView.setText(StringBuilderCache.release(sb));
        }
        if (this.d) {
            TextView textView2 = vh.b;
            if (textView2 != null) {
                Drawable background = textView2.getBackground();
                Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.BGInputReverse));
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.TextReverse));
            }
        } else {
            TextView textView3 = vh.b;
            if (textView3 != null) {
                textView3.setBackgroundDrawable(textView3.getResources().getDrawable(R.drawable.__res_0x7f080550));
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView3.getResources(), R.color.__res_0x7f060095));
            }
        }
        this.c.onItemShow(i);
    }

    public C0U3I(List mItems, C0U3C onItemClickListener, C0U3D onItemShowListener) {
        Intrinsics.checkNotNullParameter(mItems, "mItems");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(onItemShowListener, "onItemShowListener");
        this.a = mItems;
        this.b = onItemClickListener;
        this.c = onItemShowListener;
    }
}
