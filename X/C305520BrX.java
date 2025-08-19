package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BrX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305520BrX extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final boolean a;
    public final List<C305500BrV> b = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C305520BrX(boolean z) {
        this.a = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = ((C305500BrV) ((ArrayList) this.b).get(i)).LIZIZ;
        if (i2 != 2 && i2 != 3 && i2 != 4) {
            if (i2 != 5) {
                return 2;
            }
            return 3;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C305530BrY) {
            C305530BrY c305530BrY = (C305530BrY) holder;
            C305500BrV device = (C305500BrV) ((ArrayList) this.b).get(i);
            c305530BrY.getClass();
            Intrinsics.checkNotNullParameter(device, "device");
            c305530BrY.a.setText(device.LIZ);
            int i4 = device.LIZIZ;
            if (i4 == 2 || i4 == 5) {
                ImageView imageView = c305530BrY.b;
                if (c305530BrY.c) {
                    i3 = R.color.__res_0x7f0601b1;
                } else {
                    i3 = R.color.__res_0x7f0602a8;
                }
                C1008903qG.LIZ(imageView, R.drawable.__res_0x7f082d4e, Integer.valueOf(i3));
            }
        } else if (holder instanceof C305540BrZ) {
            C305540BrZ c305540BrZ = (C305540BrZ) holder;
            Object device2 = ((ArrayList) this.b).get(i);
            c305540BrZ.getClass();
            Intrinsics.checkNotNullParameter(device2, "device");
            c305540BrZ.a.startAnimate();
        }
        if (((ArrayList) this.b).size() == 1) {
            return;
        }
        if (i == 0) {
            if (this.a) {
                i2 = R.drawable.__res_0x7f080bd4;
            } else {
                i2 = R.drawable.__res_0x7f080bd3;
            }
        } else if (i == getItemCount() - 1) {
            if (this.a) {
                i2 = R.drawable.__res_0x7f080bc5;
            } else {
                i2 = R.drawable.__res_0x7f080bc4;
            }
        } else if (this.a) {
            i2 = R.drawable.__res_0x7f080bca;
        } else {
            i2 = R.drawable.__res_0x7f080bc9;
        }
        View view = holder.itemView;
        view.setBackground(ContextCompat.getDrawable(view.getContext(), i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 3) {
                if (this.a) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d263b, parent, false);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d263a, parent, false);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new C305540BrZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            }
            if (this.a) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d262e, parent, false);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2630, parent, false);
            }
            boolean z = this.a;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C305530BrY(z, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        if (this.a) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d262d, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d262f, parent, false);
        }
        boolean z2 = this.a;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C305530BrY(z2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
