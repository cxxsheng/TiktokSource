package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1798706uM extends RecyclerView.Adapter<C1798606uL> {
    public final C06U7 a;
    public final Lazy b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((List) this.b.getValue()).size();
    }

    public C1798706uM(C1710520uVL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(428));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1798606uL viewHolder2 = (C1798606uL) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        C1798806uN answer = (C1798806uN) ((List) this.b.getValue()).get(i);
        boolean z = true;
        int i2 = 0;
        if (i != getItemCount() - 1) {
            z = false;
        }
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(answer, "answer");
        viewHolder2.c = answer;
        viewHolder2.a.setText(answer.LIZ());
        View view = viewHolder2.b;
        if (z) {
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18d7, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1798606uL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }
}
