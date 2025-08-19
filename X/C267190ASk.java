package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IListUserContent;
import com.bytedance.android.livesdk.link.model.IListUserLinkmicContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkmicContentBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267190ASk {
    public static final IAnchorLinkMicIdInfoBridge LIZIZ(IAnchorLinkUser iAnchorLinkUser) {
        IListUserLinkmicContentBridge linkMicContent;
        Intrinsics.checkNotNullParameter(iAnchorLinkUser, "<this>");
        IListUserContentBridge content = iAnchorLinkUser.getContent();
        if (content != null && (linkMicContent = content.getLinkMicContent()) != null) {
            return linkMicContent.getAnchorLinkMicIdInfo();
        }
        return null;
    }

    public static final IListUserContent LIZJ(IAnchorLinkUser iAnchorLinkUser) {
        IListUserContentBridge content;
        if (iAnchorLinkUser != null && (content = iAnchorLinkUser.getContent()) != null) {
            return (IListUserContent) content.castTo(IListUserContent.class);
        }
        return null;
    }

    public static final int LIZ(IAnchorLinkUser iAnchorLinkUser) {
        IListUserLinkmicContentBridge linkMicContent;
        IListUserLinkmicContentBridge iListUserLinkmicContentBridge;
        Intrinsics.checkNotNullParameter(iAnchorLinkUser, "<this>");
        IListUserContentBridge content = iAnchorLinkUser.getContent();
        if (content != null && (linkMicContent = content.getLinkMicContent()) != null && (iListUserLinkmicContentBridge = (IListUserLinkmicContentBridge) linkMicContent.castTo(IListUserLinkmicContent.class)) != null) {
            return iListUserLinkmicContentBridge.getAnchorAuthRole();
        }
        return IListUserLinkmicContent.IAnchorAuthRole.AnchorAuthRoleGeneral.ordinal();
    }

    public static final int LIZLLL(IAnchorLinkUser iAnchorLinkUser) {
        IListUserLinkmicContentBridge linkMicContent;
        IListUserLinkmicContent iListUserLinkmicContent;
        Intrinsics.checkNotNullParameter(iAnchorLinkUser, "<this>");
        IListUserContentBridge content = iAnchorLinkUser.getContent();
        if (content != null && (linkMicContent = content.getLinkMicContent()) != null && (iListUserLinkmicContent = (IListUserLinkmicContent) linkMicContent.castTo(IListUserLinkmicContent.class)) != null) {
            return iListUserLinkmicContent.getRole();
        }
        return 0;
    }
}
