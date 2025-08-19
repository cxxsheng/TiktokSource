package X;

import Y.ACListenerS0S1301000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.longvideo.panel.PadLongVideoResolutionDialogPanel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08OO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OO extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<String> a = new ArrayList();
    public int b = -1;
    public final /* synthetic */ PadLongVideoResolutionDialogPanel c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C08OO(PadLongVideoResolutionDialogPanel padLongVideoResolutionDialogPanel) {
        this.c = padLongVideoResolutionDialogPanel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2c90, parent, false);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.08OP
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = (String) ((ArrayList) this.a).get(i);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.v5f);
        duxTextView.setText(str);
        if (i == this.b) {
            duxTextView.setTextColor(PadLongVideoResolutionDialogPanel.COLOR_SELECTED);
        } else {
            duxTextView.setTextColor(PadLongVideoResolutionDialogPanel.COLOR_UNSELECTED);
        }
        if (i == getItemCount() - 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.f_z_res_0x7f0a2c81).setVisibility(4);
        }
        Intrinsics.checkNotNull(duxTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS0S1301000_4(duxTextView, this, i, this.c, str, 2));
    }
}
