package X;

import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.views.bottomdialog.OptionListViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358860lM9 extends RecyclerView.Adapter<OptionListViewHolder> {
    public final List<AnonymousClass0832> a;
    public final boolean b;
    public int c;
    public InterfaceC1358870lMA d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final void LLLLIL(int i) {
        int i2 = this.c;
        if (i2 != i) {
            if (i2 != -1) {
                notifyItemChanged(i2);
            }
            this.c = i;
            notifyItemChanged(i);
            InterfaceC1358870lMA interfaceC1358870lMA = this.d;
            if (interfaceC1358870lMA != null) {
                interfaceC1358870lMA.LIZ(i);
                return;
            }
            return;
        }
        this.c = -1;
        notifyItemChanged(i);
        InterfaceC1358870lMA interfaceC1358870lMA2 = this.d;
        if (interfaceC1358870lMA2 == null) {
            return;
        }
        interfaceC1358870lMA2.LIZ(-1);
    }

    public C1358860lM9(List<AnonymousClass0832> dataList, boolean z) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.a = dataList;
        this.b = z;
        this.c = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = OptionListViewHolder.c;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e68, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new OptionListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        String str;
        OptionListViewHolder holder = (OptionListViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean z2 = this.b;
        holder.getClass();
        AnonymousClass0832 anonymousClass0832 = this.a.get(i);
        int i2 = 0;
        if (i == this.c) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            View view = (View) holder.a.getValue();
            if (view != null) {
                view.setVisibility(0);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ye_);
                if (textView != null) {
                    textView.setText(anonymousClass0832.LIZIZ());
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ye7);
                if (imageView != null) {
                    if (!z) {
                        i2 = 4;
                    }
                    imageView.setVisibility(i2);
                }
            }
            View view2 = (View) holder.b.getValue();
            if (view2 != null) {
                view2.setVisibility(8);
            }
        } else {
            View view3 = (View) holder.a.getValue();
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = (View) holder.b.getValue();
            if (view4 != null) {
                view4.setVisibility(0);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.rpv);
                if (textView2 != null) {
                    textView2.setText(anonymousClass0832.LIZIZ());
                    if (z) {
                        str = "#fe2c55";
                    } else {
                        str = "#e6161823";
                    }
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 16));
    }
}
