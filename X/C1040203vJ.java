package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03vJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1040203vJ extends RecyclerView.Adapter<C1040303vK> {
    public List<String> a;
    public final boolean b;
    public final boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0716, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1040303vK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        String str;
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1040303vK holder = (C1040303vK) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String giftReward = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(giftReward, "giftReward");
        if (holder.a) {
            i2 = R.drawable.__res_0x7f08116f;
        } else if (i == 0) {
            i2 = R.drawable.__res_0x7f08116e;
        } else if (i == 1) {
            i2 = R.drawable.__res_0x7f081172;
        } else if (i == 2) {
            i2 = R.drawable.__res_0x7f081173;
        } else {
            i2 = R.drawable.__res_0x7f081171;
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._34v_res_0x7f0ac338)).setImageResource(i2);
        if (holder.a) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._34v_res_0x7f0ac338);
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            f = 0.15f;
                        } else {
                            f = 0.3f;
                        }
                    } else {
                        f = 0.5f;
                    }
                } else {
                    f = 0.8f;
                }
            } else {
                f = 1.0f;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(f);
            if (i == 0) {
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = 1;
                    }
                } else {
                    marginLayoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
            }
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._1jm_res_0x7f0ab342)).setText(giftReward);
        if (holder.a) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._1jm_res_0x7f0ab342);
            if (holder.b) {
                str = "#FFFFFF";
            } else {
                str = "#161823";
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
    }

    public C1040203vJ(List<String> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
        this.b = z;
        this.c = z2;
    }
}
