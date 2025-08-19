package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0JK0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JK0 extends RecyclerView.Adapter<C0JK6> {
    public final LayoutInflater a;
    public final List<C488370Iym> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C0JK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(context)");
        this.a = layoutInflaterFrom;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d2544, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "layoutInflater.inflate(\n…, false\n                )");
        return new C0JK6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws InterruptedException {
        C0JK6 holder = (C0JK6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C488370Iym message = (C488370Iym) ((ArrayList) this.b).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(message, "message");
        String strLIZIZ = message.LIZIZ();
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            C494300JJx.LIZ(holder.a, message);
        } else {
            holder.a.setVisibility(8);
        }
    }
}
