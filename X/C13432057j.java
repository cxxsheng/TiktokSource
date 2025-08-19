package X;

import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.057j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13432057j extends RecyclerView.Adapter<C13433057k> {
    public final List<String> a;
    public final InterfaceC13431057i b;
    public final boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C13433057k holder = (C13433057k) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String text = this.a.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        holder.a.setText(text);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, this, 70));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (!this.c) {
            i2 = R.layout.__res_0x7f0d4341;
        } else {
            i2 = R.layout.__res_0x7f0d4342;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C13433057k(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public C13432057j(List scriptList, C1115740f21 listener, boolean z) {
        Intrinsics.checkNotNullParameter(scriptList, "scriptList");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = scriptList;
        this.b = listener;
        this.c = z;
    }
}
