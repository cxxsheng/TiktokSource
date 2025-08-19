package X;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.rlv.MDLyricsSentenceItemView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lS1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362500lS1 extends RecyclerView.Adapter<C1362510lS2> implements InterfaceC1362530lS4 {
    public MDLyricsSentenceItemView a;
    public C1362470lRy b = new C1362470lRy();
    public final ArrayList<C1362540lS5> c = new ArrayList<>();
    public View.OnClickListener d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // X.InterfaceC1362530lS4
    public final void setConfig(C1362470lRy config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InterfaceC1362520lS3 interfaceC1362520lS3;
        C1362510lS2 holder = (C1362510lS2) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.setConfig(this.b);
        C1362540lS5 c1362540lS5 = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(c1362540lS5, "get(...)");
        KeyEvent.Callback callback = holder.a;
        MDLyricsSentenceItemView mDLyricsSentenceItemView = null;
        if ((callback instanceof InterfaceC1362520lS3) && (interfaceC1362520lS3 = (InterfaceC1362520lS3) callback) != null) {
            interfaceC1362520lS3.LJJJI(c1362540lS5);
        }
        if (this.c.get(i).LIZLLL) {
            View view = holder.itemView;
            if (view instanceof MDLyricsSentenceItemView) {
                mDLyricsSentenceItemView = (MDLyricsSentenceItemView) view;
            }
            this.a = mDLyricsSentenceItemView;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, this.d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        View c1362480lRz;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    c1362480lRz = new View(parent.getContext());
                } else {
                    RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
                    Context context = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c1362480lRz = new MDLyricsSentenceItemView(context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1362480lRz, layoutParams);
                }
            } else {
                RecyclerView.LayoutParams layoutParams2 = new RecyclerView.LayoutParams(-1, this.b.LIZ());
                c1362480lRz = new C1362490lS0(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1362480lRz, layoutParams2);
            }
        } else {
            RecyclerView.LayoutParams layoutParams3 = new RecyclerView.LayoutParams(-1, this.b.LJIIIZ());
            c1362480lRz = new C1362480lRz(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1362480lRz, layoutParams3);
        }
        return new C1362510lS2(c1362480lRz);
    }
}
