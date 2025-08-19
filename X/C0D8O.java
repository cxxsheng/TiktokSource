package X;

import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8O, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D8O {
    @JvmStatic
    public static final void LIZ(IOrderSchema iOrderSchema, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(sessionId);
        if (interfaceC335580CyvLIZJ != null) {
            interfaceC335580CyvLIZJ.LJFF(new ALambdaS838S0100000_7(iOrderSchema, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        }
    }
}
