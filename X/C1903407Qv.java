package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1903407Qv {
    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter, ToolbarButton toolbarButton) {
        Boolean boolValueOf;
        C17GE multiAnchorServiceExternal;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
        if (roomContextLIZ == null) {
            return false;
        }
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null && (multiAnchorServiceExternal = iLinkServiceExternal.getMultiAnchorServiceExternal()) != null) {
            boolValueOf = Boolean.valueOf(multiAnchorServiceExternal.LIZ(idString));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && roomContextLIZ.um1().getValue().intValue() >= 0) {
            if (toolbarButton == ToolbarButton.INTERACT_GAME) {
                return false;
            }
            if (roomContextLIZ.um1().getValue().intValue() == 0) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aa4c, LivePluginProperties.LIVE_PIX_ACTIVITY_LEVEL_ZERO_TIME.LIZ()));
                return true;
            }
        }
        if (roomContextLIZ.um1().getValue().intValue() != -1) {
            return false;
        }
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11aa4d));
        return true;
    }
}
