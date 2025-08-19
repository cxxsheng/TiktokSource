package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.06m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1747206m3 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<C1747406m5> a;
    public final FansClubData b;
    public boolean c = true;
    public final InterfaceC1746906m0 d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1747406m5> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == this.a.size() - 1) {
            return 1;
        }
        return 0;
    }

    public final void LLLLJI(C1747406m5 c1747406m5) {
        if (c1747406m5 != null) {
            c1747406m5.LJFF = true;
        }
        for (C1747406m5 c1747406m52 : this.a) {
            if (c1747406m52 != null && !c1747406m52.equals(c1747406m5)) {
                c1747406m52.LJFF = false;
            }
        }
        notifyDataSetChanged();
    }

    public static void LLLLIL(int i, View view) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1747306m4(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3ca1, viewGroup, false), i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        FansClubData fansClubData;
        C1747306m4 c1747306m4 = (C1747306m4) viewHolder;
        C1747406m5 c1747406m5 = this.a.get(i);
        c1747306m4.g = c1747406m5;
        int i2 = 0;
        if (c1747306m4.h == 1) {
            C1747206m3 c1747206m3 = c1747306m4.i;
            TextView textView = c1747306m4.f;
            c1747206m3.getClass();
            LLLLIL(0, textView);
            C1747206m3 c1747206m32 = c1747306m4.i;
            HSImageView hSImageView = c1747306m4.a;
            c1747206m32.getClass();
            LLLLIL(8, hSImageView);
            C1747206m3 c1747206m33 = c1747306m4.i;
            TextView textView2 = c1747306m4.b;
            c1747206m33.getClass();
            LLLLIL(8, textView2);
            C1747206m3 c1747206m34 = c1747306m4.i;
            TextView textView3 = c1747306m4.c;
            c1747206m34.getClass();
            LLLLIL(8, textView3);
            C1747206m3 c1747206m35 = c1747306m4.i;
            TextView textView4 = c1747306m4.d;
            c1747206m35.getClass();
            LLLLIL(8, textView4);
            if (c1747406m5 == null) {
                return;
            }
        } else {
            C1747206m3 c1747206m36 = c1747306m4.i;
            TextView textView5 = c1747306m4.f;
            c1747206m36.getClass();
            LLLLIL(8, textView5);
            C1747206m3 c1747206m37 = c1747306m4.i;
            HSImageView hSImageView2 = c1747306m4.a;
            c1747206m37.getClass();
            LLLLIL(0, hSImageView2);
            C1747206m3 c1747206m38 = c1747306m4.i;
            TextView textView6 = c1747306m4.b;
            c1747206m38.getClass();
            LLLLIL(0, textView6);
            C1747206m3 c1747206m39 = c1747306m4.i;
            TextView textView7 = c1747306m4.c;
            c1747206m39.getClass();
            LLLLIL(0, textView7);
            C1747206m3 c1747206m310 = c1747306m4.i;
            TextView textView8 = c1747306m4.d;
            c1747206m310.getClass();
            LLLLIL(0, textView8);
            if (c1747406m5.LIZIZ() != null) {
                ImageLoader.LJFF(c1747306m4.a, c1747406m5.LIZIZ().LIZ());
                c1747306m4.b.setText(c1747406m5.LIZIZ().LIZIZ());
            }
            c1747306m4.c.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119680, String.valueOf(c1747406m5.LIZJ())));
            if (c1747406m5.LIZ() != null) {
                c1747306m4.d.setText(c1747406m5.LIZ().getNickName());
            }
            C1747206m3 c1747206m311 = c1747306m4.i;
            if (c1747206m311.c && (fansClubData = c1747206m311.b) != null && !TextUtils.isEmpty(fansClubData.clubName) && c1747306m4.i.b.clubName.equals(c1747406m5.LIZIZ().LIZIZ())) {
                c1747406m5.LJFF = true;
                c1747306m4.i.c = false;
            }
        }
        View view = c1747306m4.e;
        if (!c1747406m5.LJFF) {
            i2 = 4;
        }
        view.setVisibility(i2);
    }

    public C1747206m3(List<C1747406m5> list, FansClubData fansClubData, InterfaceC1746906m0 interfaceC1746906m0) {
        if (list != null) {
            C1747406m5 c1747406m5 = new C1747406m5();
            if (fansClubData == null) {
                c1747406m5.LJFF = true;
            }
            list.add(c1747406m5);
        }
        this.a = list;
        this.b = fansClubData;
        this.d = interfaceC1746906m0;
    }
}
