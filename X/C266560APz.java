package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.CPositionModeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266560APz {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        StringBuilder sb = new StringBuilder("ListUsers{size=");
        sb.append(list.size());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) it.next();
            sb.append("[");
            if (iAnchorLinkUserBridge.getUser() != null) {
                sb.append("id=");
                IBaseUser user = iAnchorLinkUserBridge.getUser();
                Intrinsics.checkNotNull(user);
                sb.append(user.getIdString());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.append("pos=");
            sb.append(iAnchorLinkUserBridge.getUserPosition());
            sb.append(",silence=");
            sb.append(iAnchorLinkUserBridge.getSilenceStatus());
            sb.append(",linkId=");
            sb.append(iAnchorLinkUserBridge.getLinkMicIdStr());
            sb.append(",linkType=");
            sb.append(iAnchorLinkUserBridge.getLinkType());
            sb.append(",isBg=");
            sb.append(iAnchorLinkUserBridge.isBackground());
            sb.append(",mc=");
            sb.append(iAnchorLinkUserBridge.getMcStatus());
            sb.append(",isCPos=");
            sb.append(CPositionModeUtil.isCPositionUser(iAnchorLinkUserBridge));
            sb.append("]");
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
