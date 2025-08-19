package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775760wCZ extends RecyclerView.Adapter<C1775770wCa> {
    public List<C1775640wCN> a;
    public InterfaceC1775750wCY b;
    public final int c = C1775600wCJ.LIZIZ(64);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C1775640wCN> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1775760wCZ() {
        C1775600wCJ.LIZIZ(8);
        this.a = null;
        this.b = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4511, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1775770wCa(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        final List<C1775640wCN> list;
        C1775770wCa holder = (C1775770wCa) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!Lists.isEmpty(this.a) && (list = this.a) != null) {
            C1775640wCN c1775640wCN = list.get(i);
            holder.getClass();
            if (c1775640wCN != null) {
                Uri uri = c1775640wCN.LIZJ;
                if (uri != null) {
                    Intrinsics.checkNotNull(uri);
                    LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(uri);
                    int i2 = holder.e.c;
                    lightenImageRequestBuilderLIZJ.resize(i2, i2);
                    lightenImageRequestBuilderLIZJ.bitmapConfig(Bitmap.Config.RGB_565);
                    lightenImageRequestBuilderLIZJ.actualImageScaleType(ScaleType.CENTER_CROP);
                    lightenImageRequestBuilderLIZJ.into(holder.a);
                    lightenImageRequestBuilderLIZJ.display();
                }
                holder.b.setText(c1775640wCN.LIZ);
                holder.c.setText(String.valueOf(c1775640wCN.LIZIZ));
                if (c1775640wCN.LIZLLL) {
                    holder.d.setVisibility(0);
                } else {
                    holder.d.setVisibility(8);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new AbstractViewOnClickListenerC680810QgO() { // from class: X.0wCX
                @Override // X.AbstractViewOnClickListenerC680810QgO
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (list.get(i).LIZLLL) {
                        InterfaceC1775750wCY interfaceC1775750wCY = this.b;
                        if (interfaceC1775750wCY != null) {
                            interfaceC1775750wCY.NU(list.get(i), false);
                            return;
                        }
                        return;
                    }
                    int size = list.size();
                    int i3 = 0;
                    while (true) {
                        boolean z = true;
                        if (i3 >= size) {
                            break;
                        }
                        C1775640wCN c1775640wCN2 = list.get(i3);
                        if (i3 != i) {
                            z = false;
                        }
                        c1775640wCN2.LIZLLL = z;
                        i3++;
                    }
                    this.notifyDataSetChanged();
                    InterfaceC1775750wCY interfaceC1775750wCY2 = this.b;
                    if (interfaceC1775750wCY2 != null) {
                        interfaceC1775750wCY2.NU(list.get(i), true);
                    }
                }
            });
        }
    }
}
