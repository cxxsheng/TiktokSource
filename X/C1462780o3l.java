package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462780o3l {
    public final List<? extends InterfaceC1462790o3m<?, ?>> LIZ;

    public C1462780o3l(List<? extends InterfaceC1462790o3m<?, ?>> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.LIZ = delegates;
    }

    public final InterfaceC1462790o3m<Object, AbstractC1462760o3j<Object>> LIZ(Object obj) {
        try {
            for (InterfaceC1462790o3m<?, ?> interfaceC1462790o3m : this.LIZ) {
                if (interfaceC1462790o3m.accept(obj)) {
                    Intrinsics.checkNotNull(interfaceC1462790o3m, "null cannot be cast to non-null type com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewholder.delegate.Delegate<kotlin.Any, com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewholder.AbsOpenFeatureTabListItemViewHolder<kotlin.Any>>");
                    return interfaceC1462790o3m;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.vie.del.ope122", "gdel2bty", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return new AbstractC1462770o3k<C1462500o3J, C1462640o3X>() { // from class: X.0o3c
            @Override // X.InterfaceC1462950o42
            public final boolean accept(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return false;
            }

            @Override // X.InterfaceC1462790o3m
            public final RecyclerView.ViewHolder LIZ(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Room value;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                InterfaceC1162204Zt<Room> room;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                if (value != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd3, parent, false);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3fd4, parent, false);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1462640o3X(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, null);
            }
        };
    }
}
