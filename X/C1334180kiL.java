package X;

import Y.ACListenerS65S0100000_28;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;

/* renamed from: X.0kiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1334180kiL extends RecyclerView.ViewHolder {
    public C858650XfY a;
    public final TextView b;
    public final /* synthetic */ AbstractC1334170kiK c;

    public final void bind() {
        InterfaceC1512505pI interfaceC1512505pI;
        this.b.setMovementMethod(null);
        DmtStatusView dmtStatusView = (DmtStatusView) this.itemView;
        dmtStatusView.setStatus(this.c.a);
        if (!(this.c.o instanceof InterfaceC1334200kiN) && dmtStatusView.isReset() && (interfaceC1512505pI = this.c.o) != null) {
            interfaceC1512505pI.loadMore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1334180kiL(AbstractC1334170kiK abstractC1334170kiK, DmtStatusView dmtStatusView, TextView textView) {
        super(dmtStatusView);
        this.c = abstractC1334170kiK;
        this.b = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS65S0100000_28(this, 99));
    }
}
