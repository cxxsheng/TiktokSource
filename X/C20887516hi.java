package X;

import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkerEnterContent;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerEnterContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20887516hi {
    public static final IBattleLinkerInviteMessageExtra LIZ(ILinkerMessage iLinkerMessage) {
        String extraStr;
        if (iLinkerMessage != null && (extraStr = iLinkerMessage.getExtraStr()) != null) {
            return (IBattleLinkerInviteMessageExtra) ((FlexModel) C21248617yr.LIZJ(C1643100skb.LIZ(extraStr), IBattleLinkerInviteMessageExtra.class));
        }
        return null;
    }

    public static final ILinkerEnterContent LIZIZ(ILinkerMessage iLinkerMessage) {
        Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
        ILinkerEnterContentBridge enter = iLinkerMessage.getEnter();
        if (enter != null) {
            return (ILinkerEnterContent) enter.castTo(ILinkerEnterContent.class);
        }
        return null;
    }

    public static final ILinkerLeaveContent LIZJ(ILinkerMessage iLinkerMessage) {
        ILinkerLeaveContentBridge leave;
        if (iLinkerMessage != null && (leave = iLinkerMessage.getLeave()) != null) {
            return (ILinkerLeaveContent) leave.castTo(ILinkerLeaveContent.class);
        }
        return null;
    }
}
