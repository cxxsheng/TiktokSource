package X;

import Y.AConsumerS121S1100000_29;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lM8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358850lM8 extends RecyclerView.Adapter<C1358830lM6> {
    public List<String> a;
    public final Function2<Integer, String, Unit> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1358850lM8(List<String> historyList, Function2<? super Integer, ? super String, Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(historyList, "historyList");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = historyList;
        this.b = clickCallback;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f6e, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1358830lM6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1358830lM6 holder = (C1358830lM6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String text = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        holder.b.setText(text);
        C945200aax c945200aax = new C945200aax(holder.itemView);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c945200aax.throttleFirst(500L, timeUnit).subscribe(new AConsumerS121S1100000_29(holder, text, 0));
        new C945200aax(holder.c).throttleFirst(500L, timeUnit).subscribe(new AConsumerS121S1100000_29(holder, text, 1));
    }
}
