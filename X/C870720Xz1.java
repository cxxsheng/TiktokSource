package X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.chapter.SearchChapterRepository;
import com.ss.android.ugc.aweme.chapter.VideoChapterResultPageUiOptimizeExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C870720Xz1 extends RecyclerView.Adapter<C870710Xz0> {
    public final SearchChapterRepository a;
    public Function0<Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.LIZ().LIZ.size();
    }

    public C870720Xz1(SearchChapterRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f39, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C870710Xz0 c870710Xz0 = new C870710Xz0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        c870710Xz0.e = new ALambdaS852S0100000_21(this, 133);
        return c870710Xz0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        C870710Xz0 holder = (C870710Xz0) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C870730Xz2 dataList = this.a.LIZ();
        holder.getClass();
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        holder.c = dataList;
        C870750Xz4 data = dataList.LIZ.get(i);
        Intrinsics.checkNotNullParameter(data, "data");
        holder.d = data;
        if (data.LIZIZ) {
            TextView textView = holder.b;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f061829));
            }
            TextView textView2 = holder.b;
            if (textView2 != null) {
                textView2.setTypeface(Typeface.DEFAULT_BOLD);
            }
            View view = holder.a;
            if (view != null) {
                Resources resources = holder.itemView.getContext().getResources();
                if (VideoChapterResultPageUiOptimizeExperiment.LIZ()) {
                    i2 = R.drawable.__res_0x7f0853ce;
                } else {
                    i2 = R.drawable.__res_0x7f0853cd;
                }
                view.setBackground(resources.getDrawable(i2));
            }
        } else {
            TextView textView3 = holder.b;
            if (textView3 != null) {
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f06182a));
            }
            TextView textView4 = holder.b;
            if (textView4 != null) {
                textView4.setTypeface(Typeface.DEFAULT);
            }
            View view2 = holder.a;
            if (view2 != null) {
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.itemView.getContext().getResources(), R.color.__res_0x7f061827));
            }
        }
        C870750Xz4 c870750Xz4 = holder.d;
        if (c870750Xz4 != null) {
            String str = c870750Xz4.LIZ.searchDesc;
            TextView textView5 = holder.b;
            if (textView5 != null) {
                textView5.setText(str);
            }
        }
    }
}
