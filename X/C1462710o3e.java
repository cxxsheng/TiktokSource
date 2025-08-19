package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462710o3e extends AbstractC1462770o3k<C1462500o3J, C1462620o3V> {
    public final InterfaceC1462830o3q LIZ;
    public final boolean LIZIZ = true;

    public C1462710o3e(InterfaceC1462830o3q interfaceC1462830o3q) {
        this.LIZ = interfaceC1462830o3q;
    }

    @Override // X.InterfaceC1462950o42
    public final boolean accept(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data instanceof C1462500o3J) {
            ExtendedToolbarButton.NetworkIcon networkIcon = (ExtendedToolbarButton.NetworkIcon) data;
            if (networkIcon.getInteractId() == InteractID.InteractLoki.getValue() || networkIcon.getInteractId() == InteractID.InteractGamePlus.getValue() || networkIcon.getInteractId() == InteractID.InteractMiniApp.getValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1462790o3m
    public final RecyclerView.ViewHolder LIZ(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fdb, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1462620o3V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ, this.LIZIZ);
    }
}
