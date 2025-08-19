package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05D1, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05D1 extends BaseAdapter<C1433305cW> {
    public final Function2<String, Boolean, Boolean> x;
    public AttachmentType y;

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<T> list = this.mItems;
        if (list != 0) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C05D1(Function2<? super String, ? super Boolean, Boolean> clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.x = clickListener;
        this.y = AttachmentType.ALL;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1716, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1247804nh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1433305cW c1433305cW;
        List<T> list = this.mItems;
        if (list != 0 && (c1433305cW = (C1433305cW) list.get(i)) != null && (viewHolder instanceof C1247804nh)) {
            C1247804nh c1247804nh = (C1247804nh) viewHolder;
            AttachmentType type = this.y;
            c1247804nh.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            DuxTextView duxTextView = c1247804nh.e;
            if (duxTextView != null) {
                duxTextView.setText(C1447705eq.LIZ(c1433305cW.LIZ(type, true)));
            }
            c1247804nh.f = c1433305cW.LIZ;
            ImageView imageView = c1247804nh.b;
            if (imageView != null) {
                imageView.setSelected(c1433305cW.LJFF);
            }
            C1725900uu9.LIZ(c1433305cW, i, c1247804nh.c, c1247804nh.d);
        }
    }
}
