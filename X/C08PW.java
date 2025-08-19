package X;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08PW, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08PW extends RecyclerView.Adapter<C08PV> {
    public List<C1369290lcy> a;
    public final Function1<C1369290lcy, Unit> b;
    public final Lazy c;

    public C08PW() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C08PW(Function1 tabClick) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(tabClick, "tabClick");
        this.a = arrayList;
        this.b = tabClick;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 694));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d20bb, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08PV(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C08PV holder = (C08PV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1369290lcy currentData = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(currentData, "currentData");
        holder.d = currentData;
        if (currentData.LIZ) {
            TextView textView = holder.c;
            if (textView != null) {
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            }
            TextView textView2 = holder.c;
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getResources(), R.color.__res_0x7f061c27));
            }
            TextView textView3 = holder.c;
            if (textView3 != null) {
                textView3.setSelected(true);
            }
        } else {
            TextView textView4 = holder.c;
            if (textView4 != null) {
                textView4.setTypeface(Typeface.DEFAULT);
            }
            TextView textView5 = holder.c;
            if (textView5 != null) {
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(holder.a.getResources(), R.color.__res_0x7f061c28));
            }
            TextView textView6 = holder.c;
            if (textView6 != null) {
                textView6.setSelected(false);
            }
        }
        TextView textView7 = holder.c;
        if (textView7 != null) {
            textView7.setText(currentData.LIZIZ);
        }
    }
}
