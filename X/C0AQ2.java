package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.multianchor.model.ListUserLinkmicContent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQ2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AQ2 {
    public static final AnchorLinkUser LIZ(List<? extends AnchorLinkUser> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        for (AnchorLinkUser anchorLinkUser : list) {
            if (anchorLinkUser.getAnchorAuthRole() == ListUserLinkmicContent.AnchorAuthRole.AnchorAuthRoleOrganizer.ordinal()) {
                return anchorLinkUser;
            }
        }
        return null;
    }

    public static final String LIZIZ(List<? extends AnchorLinkUser> list) {
        String idString;
        String nickName;
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder("LinkAnchors{size=");
        sb.append(list.size());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        for (AnchorLinkUser anchorLinkUser : list) {
            sb.append("[");
            if (anchorLinkUser.getUser() != null) {
                sb.append("id=");
                User user = anchorLinkUser.getUser();
                Long lValueOf = null;
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                sb.append(idString);
                sb.append(",name=");
                User user2 = anchorLinkUser.getUser();
                if (user2 != null) {
                    nickName = user2.getNickName();
                } else {
                    nickName = null;
                }
                sb.append(nickName);
                sb.append(",room=");
                User user3 = anchorLinkUser.getUser();
                if (user3 != null) {
                    lValueOf = Long.valueOf(user3.getLiveRoomId());
                }
                sb.append(lValueOf);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("link_id=");
            sb.append(anchorLinkUser.getLinkMicIdStr());
            sb.append(",link_status=");
            sb.append(anchorLinkUser.getStatus());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (anchorLinkUser.getPkRole() != 0) {
                sb.append("pk_role=");
                sb.append(anchorLinkUser.getPkRole());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (anchorLinkUser.getAnchorLinkMicIdInfo() != null) {
                sb.append("linkMicIdInfo=");
                sb.append(anchorLinkUser.getAnchorLinkMicIdInfo());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (anchorLinkUser.getAnchorAuthRole() != 0) {
                sb.append("anchor_auth_role=");
                sb.append(anchorLinkUser.getAnchorAuthRole());
            }
            sb.append("]");
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
