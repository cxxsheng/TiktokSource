package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.revenue.vs.RevPlayViewControl$Key;
import com.bytedance.android.livesdk.revenue.vs.RevPlayViewControl$Style;
import com.bytedance.android.livesdk.revenue.vs.RevPlayViewControl$Type;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1733106jm implements InterfaceC1733306jo, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1733306jo
    public final void vD(RevPlayViewControl$Key key, RevPlayViewControl$Type type, RevPlayViewControl$Style style, AbstractC1638210sci view, float f, DataCenter dataCenter) {
        C06XK c06xkProvideVSPlayerViewControlService;
        PlayerViewControl.Type type2;
        PlayerViewControl.Style style2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(dataCenter)) != null) {
            if (C1733206jn.LIZ[key.ordinal()] == 1) {
                PlayerViewControl.KEY key2 = PlayerViewControl.KEY.GiftTray;
                switch (C1733206jn.LIZIZ[type.ordinal()]) {
                    case 1:
                        type2 = PlayerViewControl.Type.TOP;
                        break;
                    case 2:
                        type2 = PlayerViewControl.Type.BOTTOM;
                        break;
                    case 3:
                        type2 = PlayerViewControl.Type.LEFT;
                        break;
                    case 4:
                        type2 = PlayerViewControl.Type.RIGHT;
                        break;
                    case 5:
                        type2 = PlayerViewControl.Type.NONE;
                        break;
                    case 6:
                        type2 = PlayerViewControl.Type.ALPHA;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                int i = C1733206jn.LIZJ[style.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        style2 = PlayerViewControl.Style.HIDE;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    style2 = PlayerViewControl.Style.ATTACH;
                }
                c06xkProvideVSPlayerViewControlService.LIZLLL(f, view, null, key2, style2, type2, false, false, false);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
