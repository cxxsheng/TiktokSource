package X;

import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BP0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BP0 {
    @JvmStatic
    public static LinkResultDialogFragment LIZ(ILeaveChannelResponse leaveChannelRsp, C0BP1 c0bp1) {
        long addFollowerCount;
        String fanTicket;
        Intrinsics.checkNotNullParameter(leaveChannelRsp, "leaveChannelRsp");
        String str = LinkResultDialogFragment.TAG;
        String str2 = String.format("newInstance, leaveChannelRsp: %s", Arrays.copyOf(new Object[]{leaveChannelRsp}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ALogger.d(str, str2);
        LinkResultDialogFragment linkResultDialogFragment = new LinkResultDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("KEY_LINK_DURATION", leaveChannelRsp.getLink_duration());
        IUserInfoDuringLinkmic userInfoDuringLinkmic = leaveChannelRsp.getUserInfoDuringLinkmic();
        long scoreBeyond = 0;
        if (userInfoDuringLinkmic != null) {
            addFollowerCount = userInfoDuringLinkmic.getAddFollowerCount();
        } else {
            addFollowerCount = 0;
        }
        bundle.putLong("KEY_ADD_FOLLOWER_COUNT", addFollowerCount);
        IUserInfoDuringLinkmic userInfoDuringLinkmic2 = leaveChannelRsp.getUserInfoDuringLinkmic();
        if (userInfoDuringLinkmic2 != null) {
            scoreBeyond = userInfoDuringLinkmic2.getScoreBeyond();
        }
        bundle.putLong("KEY_SCORE_BEYOND", scoreBeyond);
        IUserInfoDuringLinkmic userInfoDuringLinkmic3 = leaveChannelRsp.getUserInfoDuringLinkmic();
        if (userInfoDuringLinkmic3 == null || (fanTicket = userInfoDuringLinkmic3.getFanTicket()) == null) {
            fanTicket = "0";
        }
        bundle.putString("KEY_FAN_TICKET", fanTicket);
        linkResultDialogFragment.setArguments(bundle);
        linkResultDialogFragment.mBannerCallback = c0bp1;
        return linkResultDialogFragment;
    }
}
