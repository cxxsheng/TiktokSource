package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.filepicker.FilePickInfo;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xa4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828770xa4 extends RecyclerView.Adapter<ViewOnClickListenerC1828760xa3> {
    public final Function1<? super C1831660xej, Unit> a;
    public final Function1<? super C1831660xej, Unit> b;
    public List<C1831660xej> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1831660xej> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1828770xa4(Function1<? super C1831660xej, Unit> onReUpload, Function1<? super C1831660xej, Unit> onDelete) {
        Intrinsics.checkNotNullParameter(onReUpload, "onReUpload");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        this.a = onReUpload;
        this.b = onDelete;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d06bd, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new ViewOnClickListenerC1828760xa3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1831660xej c1831660xej;
        ViewOnClickListenerC1828760xa3 holder = (ViewOnClickListenerC1828760xa3) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C1831660xej> list = this.c;
        if (list != null && (c1831660xej = list.get(i)) != null) {
            holder.getClass();
            holder.i = c1831660xej;
            FilePickInfo filePickInfo = c1831660xej.LIZ;
            int iLJ = filePickInfo.LJ();
            if (iLJ != 1) {
                if (iLJ != 2) {
                    if (iLJ == 3) {
                        holder.d.setImageResource(R.drawable.__res_0x7f081031);
                        holder.f.setText(C0LWW.LIZIZ((int) filePickInfo.getDuration()));
                        TextView tvDuration = holder.f;
                        Intrinsics.checkNotNullExpressionValue(tvDuration, "tvDuration");
                        tvDuration.setVisibility(0);
                    }
                } else {
                    SimpleDraweeView ivContent = holder.d;
                    Intrinsics.checkNotNullExpressionValue(ivContent, "ivContent");
                    holder.i2(ivContent, c1831660xej);
                    TextView tvDuration2 = holder.f;
                    Intrinsics.checkNotNullExpressionValue(tvDuration2, "tvDuration");
                    tvDuration2.setVisibility(8);
                }
            } else {
                SimpleDraweeView ivContent2 = holder.d;
                Intrinsics.checkNotNullExpressionValue(ivContent2, "ivContent");
                holder.i2(ivContent2, c1831660xej);
                holder.f.setText(C0LWW.LIZIZ((int) filePickInfo.getDuration()));
                TextView tvDuration3 = holder.f;
                Intrinsics.checkNotNullExpressionValue(tvDuration3, "tvDuration");
                tvDuration3.setVisibility(0);
            }
            holder.j2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        ViewOnClickListenerC1828760xa3 holder = (ViewOnClickListenerC1828760xa3) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Iterator it = payloads.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(next, holder.i)) {
                if (next != null) {
                    holder.j2();
                    return;
                }
            }
        }
        if (!payloads.isEmpty()) {
            return;
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
