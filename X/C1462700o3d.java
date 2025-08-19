package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462700o3d extends AbstractC1462770o3k<C1462500o3J, C1462640o3X> {
    public final InterfaceC1462830o3q LIZ;

    @Override // X.InterfaceC1462950o42
    public final boolean accept(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return true;
    }

    public C1462700o3d(InterfaceC1462830o3q interfaceC1462830o3q) {
        this.LIZ = interfaceC1462830o3q;
    }

    @Override // X.InterfaceC1462790o3m
    public final RecyclerView.ViewHolder LIZ(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        InterfaceC1162204Zt<Room> room;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        if (value != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd3, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd4, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1462640o3X(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.LIZ);
    }
}
