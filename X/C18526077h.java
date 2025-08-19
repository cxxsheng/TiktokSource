package X;

import android.view.ViewGroup;
import android.widget.GridLayout;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.077h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C18526077h extends AbstractC18532077n {
    @Override // X.AbstractC18532077n
    public final boolean LIZJ(List<ToolbarButton> buttons, ViewGroup rootView, Function2<? super ToolbarButton, ? super GridLayout, Unit> loader) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(loader, "loader");
        return false;
    }

    @Override // X.AbstractC18532077n
    public String LIZIZ() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) == null || !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            return null;
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f1191ac);
    }

    @Override // X.AbstractC18532077n
    public final int LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (!DataCenterExtensionsKt.isBroadcastVideo(dataCenter) && !DataCenterExtensionsKt.isBroadcastAudio(dataCenter) && !DataCenterExtensionsKt.isBroadcastScreenRecord(dataCenter) && !DataCenterExtensionsKt.isBroadcastThirdParty(dataCenter) && !DataCenterExtensionsKt.isBroadcastMedia(dataCenter) && DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            if (PadConfigUtils.LIZJ()) {
                return R.layout.__res_0x7f0d3953;
            }
            return R.layout.__res_0x7f0d3952;
        }
        if (C18581079k.LIZ(DataCenterExtensionsKt.isAnchor(dataCenter, false))) {
            return R.layout.__res_0x7f0d3946;
        }
        return R.layout.__res_0x7f0d3947;
    }
}
