package X;

import Y.ACListenerS40S0200000_28;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.0l85, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350140l85 extends RecyclerView.Adapter<C1350170l88> {
    public final LayoutInflater a;
    public final List<String> b;
    public InterfaceC1350190l8A c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<String> list = this.b;
        if (list != null && !list.isEmpty()) {
            return this.b.size();
        }
        return 0;
    }

    public C1350140l85(Context context, List<String> list) {
        this.b = list;
        this.a = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1350170l88(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d4439, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1350170l88 c1350170l88 = (C1350170l88) viewHolder;
        c1350170l88.a.setText(this.b.get(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1350170l88.a, new ACListenerS40S0200000_28(c1350170l88, this, 2));
    }
}
