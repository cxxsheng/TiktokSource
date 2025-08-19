package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContent;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYM {
    public static final String LIZLLL(List<? extends IAnchorLinkUser> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return LIZJ(CollectionsKt___CollectionsKt.toList(list));
    }

    public static final String LIZ(ILinkerMessage iLinkerMessage) {
        Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(msgId=");
        sb.append(iLinkerMessage.getMessageId());
        sb.append(" linkerId=");
        sb.append(iLinkerMessage.getLinkerId());
        sb.append(" scene=");
        sb.append(iLinkerMessage.getScene());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final IAnchorLinkUser LIZIZ(List<? extends IAnchorLinkUser> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        for (IAnchorLinkUser iAnchorLinkUser : list) {
            if (C267190ASk.LIZ(iAnchorLinkUser) == IListUserLinkmicContent.IAnchorAuthRole.AnchorAuthRoleOrganizer.ordinal()) {
                return iAnchorLinkUser;
            }
        }
        return null;
    }

    public static final String LIZJ(List<? extends IAnchorLinkUser> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder("LinkAnchors{size=");
        sb.append(list.size());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        for (IAnchorLinkUser iAnchorLinkUser : list) {
            sb.append("[");
            IBaseUser user = iAnchorLinkUser.getUser();
            if (user != null) {
                sb.append("id=");
                sb.append(user.getIdString());
                sb.append(",name=");
                sb.append(user.getNickName());
                sb.append(",room=");
                sb.append(C0AYN.LIZ(user));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("link_id=");
            sb.append(iAnchorLinkUser.getLinkMicIdStr());
            sb.append(",status=");
            sb.append(iAnchorLinkUser.getStatus());
            if (C267190ASk.LIZLLL(iAnchorLinkUser) != 0) {
                sb.append(",pk_role=");
                sb.append(C267190ASk.LIZLLL(iAnchorLinkUser));
            }
            if (C267190ASk.LIZIZ(iAnchorLinkUser) != null) {
                sb.append(",linkMicIdInfo=");
                sb.append(C267190ASk.LIZIZ(iAnchorLinkUser));
            }
            if (C267190ASk.LIZ(iAnchorLinkUser) != 0) {
                sb.append(",anchor_auth_role=");
                sb.append(C267190ASk.LIZ(iAnchorLinkUser));
            }
            sb.append("]");
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
