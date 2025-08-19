package X;

import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2;
import com.bytedance.android.livesdk.chatroom.model.AudienceLeaveSourceEnum;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.IUserInfoDuringLinkmic;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291760BOx {
    @JvmStatic
    public static LinkResultDialogFragmentV2 LIZIZ(ILinkerKickOutContent kickOutContent, AudienceLeaveSourceEnum liveSource, C0BP1 c0bp1) {
        Intrinsics.checkNotNullParameter(kickOutContent, "kickOutContent");
        Intrinsics.checkNotNullParameter(liveSource, "liveSource");
        String str = LinkResultDialogFragmentV2.TAG;
        String str2 = String.format("newInstance, kickOutContent: %s", Arrays.copyOf(new Object[]{kickOutContent}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ALogger.d(str, str2);
        LinkResultDialogFragmentV2 linkResultDialogFragmentV2 = new LinkResultDialogFragmentV2();
        Bundle bundle = new Bundle();
        bundle.putLong("KEY_LINK_DURATION", kickOutContent.getLink_duration());
        bundle.putString("KEY_LINK_LINKMIC_UNIQUE_ID", C0C58.LJIIL().LJIL);
        bundle.putInt("KEY_LINK_LEAVE_SOURCE", liveSource.getValue());
        linkResultDialogFragmentV2.setArguments(bundle);
        linkResultDialogFragmentV2.mBannerCallback = c0bp1;
        linkResultDialogFragmentV2.kickOutSource = kickOutContent.getKickOutSource();
        return linkResultDialogFragmentV2;
    }

    @JvmStatic
    public static LinkResultDialogFragmentV2 LIZJ(LinkerSysKickOutContent sysKickOutContent, AudienceLeaveSourceEnum liveSource, C0BP1 c0bp1) {
        Intrinsics.checkNotNullParameter(sysKickOutContent, "sysKickOutContent");
        Intrinsics.checkNotNullParameter(liveSource, "liveSource");
        String str = LinkResultDialogFragmentV2.TAG;
        String str2 = String.format("newInstance, sysKickOutContent: %s", Arrays.copyOf(new Object[]{sysKickOutContent}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ALogger.d(str, str2);
        LinkResultDialogFragmentV2 linkResultDialogFragmentV2 = new LinkResultDialogFragmentV2();
        Bundle bundle = new Bundle();
        bundle.putString("KEY_LINK_LINKMIC_UNIQUE_ID", C0C58.LJIIL().LJIL);
        bundle.putInt("KEY_LINK_LEAVE_SOURCE", liveSource.getValue());
        linkResultDialogFragmentV2.setArguments(bundle);
        linkResultDialogFragmentV2.mBannerCallback = c0bp1;
        linkResultDialogFragmentV2.kickOutSource = sysKickOutContent.kickOutSource;
        return linkResultDialogFragmentV2;
    }

    @JvmStatic
    public static LinkResultDialogFragmentV2 LIZ(ILeaveChannelResponse leaveChannelRsp, AudienceLeaveSourceEnum liveSource, C0BP1 c0bp1) {
        long addFollowerCount;
        String fanTicket;
        Intrinsics.checkNotNullParameter(leaveChannelRsp, "leaveChannelRsp");
        Intrinsics.checkNotNullParameter(liveSource, "liveSource");
        String str = LinkResultDialogFragmentV2.TAG;
        String str2 = String.format("newInstance, leaveChannelRsp: %s", Arrays.copyOf(new Object[]{leaveChannelRsp}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ALogger.d(str, str2);
        LinkResultDialogFragmentV2 linkResultDialogFragmentV2 = new LinkResultDialogFragmentV2();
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
        bundle.putString("KEY_LINK_LINKMIC_UNIQUE_ID", C0C58.LJIIL().LJIL);
        bundle.putInt("KEY_LINK_LEAVE_SOURCE", liveSource.getValue());
        linkResultDialogFragmentV2.setArguments(bundle);
        linkResultDialogFragmentV2.mBannerCallback = c0bp1;
        return linkResultDialogFragmentV2;
    }
}
