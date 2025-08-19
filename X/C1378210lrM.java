package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378210lrM extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC1378410lrg a;
    public List<C1113820eyv> b;
    public int c;
    public HashMap<String, Bitmap> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C1378210lrM(Context context, C1378340lrZ c1378340lrZ) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c1378340lrZ;
        this.b = new ArrayList();
        this.d = new HashMap<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1fe1, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1378240lrP(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        C1378240lrP c1378240lrP = (C1378240lrP) viewHolder;
        C1113820eyv c1113820eyv = this.b.get(i);
        c1378240lrP.getClass();
        if (c1113820eyv != null && !TextUtils.isEmpty(c1113820eyv.LIZIZ) && c1113820eyv.LIZJ != null) {
            HashMap<String, Bitmap> map = c1378240lrP.g.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1113820eyv.LJFF);
            sb.append("");
            Bitmap bitmap = map.get(StringBuilderCache.release(sb));
            if (bitmap != null && !bitmap.isRecycled()) {
                c1378240lrP.a.setImageBitmap(bitmap);
            } else {
                c1378240lrP.a.setBackground(C0QSK.LIZ(0, 654311423, 0, C0WQY.LIZ(2.0f)));
            }
            if (c1378240lrP.g.c == i) {
                c1378240lrP.b.setBackground(C0QSK.LIZ(0, 654311423, 0, C0WQY.LIZ(4.0f)));
            } else {
                c1378240lrP.b.setBackground(C0QSK.LIZ(0, 150994943, 0, C0WQY.LIZ(4.0f)));
            }
            c1378240lrP.c.setVisibility(0);
            if (!c1113820eyv.LIZ()) {
                c1378240lrP.c.setText(c1378240lrP.b.getContext().getResources().getString(R.string.__res_0x7f1121ba));
                if (c1378240lrP.g.c == i) {
                    c1378240lrP.c.setVisibility(8);
                }
            } else {
                c1378240lrP.c.setText(c1113820eyv.LIZJ);
            }
            if (c1378240lrP.g.c == i) {
                c1378240lrP.c.setTextColor(-1);
                c1378240lrP.d.setVisibility(0);
                if (!c1113820eyv.LIZ()) {
                    c1378240lrP.e.setVisibility(8);
                } else {
                    c1378240lrP.e.setVisibility(0);
                }
            } else {
                if (!c1113820eyv.LIZ()) {
                    c1378240lrP.c.setTextColor(1476395007);
                } else {
                    c1378240lrP.c.setTextColor(-2130706433);
                }
                c1378240lrP.d.setVisibility(8);
                c1378240lrP.e.setVisibility(8);
            }
            View itemView = c1378240lrP.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C1112680ex5.LIZ(itemView, new ALambdaS303S0300000_29(c1378240lrP.g, c1378240lrP, c1113820eyv, 0));
            if (i == c1378240lrP.g.getItemCount() - 1) {
                c1378240lrP.f.setVisibility(8);
            } else {
                c1378240lrP.f.setVisibility(0);
            }
        }
    }
}
