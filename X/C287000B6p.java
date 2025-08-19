package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287000B6p extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function1<Pair<String, String>, Unit> a;
    public final List<C287040B6t> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C287000B6p(Function1<? super Pair<String, String>, Unit> clickCallback) {
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = clickCallback;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = ((ArrayList) this.b).get(i);
        if (obj instanceof C287030B6s) {
            return 0;
        }
        if (obj instanceof C287020B6r) {
            return 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid type ");
        sb.append(((ArrayList) this.b).get(i).getClass().getName());
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i == 1) {
                View viewLLLLIL = LLLLIL(this, R.layout.__res_0x7f0d0e34, parent);
                Intrinsics.checkNotNullExpressionValue(viewLLLLIL, "inflateView$default(...)");
                return new C287010B6q(viewLLLLIL);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid type ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        View viewLLLLIL2 = LLLLIL(this, R.layout.__res_0x7f0d0e32, parent);
        Intrinsics.checkNotNullExpressionValue(viewLLLLIL2, "inflateView$default(...)");
        return new C286990B6o(viewLLLLIL2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C287020B6r c287020B6r;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C287040B6t c287040B6t = (C287040B6t) ((ArrayList) this.b).get(i);
        if (holder instanceof C286990B6o) {
            if ((c287040B6t instanceof C287030B6s) && c287040B6t != null) {
                ((C286990B6o) holder).a.setText(c287040B6t.LIZ);
                return;
            }
            return;
        }
        if (holder instanceof C287010B6q) {
            if (!(c287040B6t instanceof C287020B6r) || (c287020B6r = (C287020B6r) c287040B6t) == null) {
                return;
            }
            C287010B6q c287010B6q = (C287010B6q) holder;
            TextView textView = c287010B6q.a;
            textView.setText(c287040B6t.LIZ);
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C287020B6r c287020B6r2 = (C287020B6r) c287040B6t;
            if (c287020B6r2.LIZJ) {
                i2 = R.color.__res_0x7f060a55;
            } else {
                i2 = R.color.__res_0x7f060a71;
            }
            textView.setTextColor(PluginResourcesKt.color(context, i2));
            ImageView imageView = c287010B6q.b;
            if (c287020B6r2.LIZJ) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            imageView.setVisibility(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS19S0200000_6(this, c287020B6r, 48));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid type ");
        sb.append(((ArrayList) this.b).get(i).getClass().getName());
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static View LLLLIL(C287000B6p c287000B6p, int i, ViewGroup viewGroup) {
        c287000B6p.getClass();
        Context context = viewGroup.getContext();
        Context contextPluginContext = null;
        if (context != null) {
            contextPluginContext = PluginResourcesKt.pluginContext(context, true);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextPluginContext), i, viewGroup, false);
    }
}
