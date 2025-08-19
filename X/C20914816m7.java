package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtra;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16m7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20914816m7 {
    public static final int LIZ(ISwitchSceneData iSwitchSceneData) {
        Intrinsics.checkNotNullParameter(iSwitchSceneData, "<this>");
        List<IAnchorLinkUser> linkedUsers = iSwitchSceneData.getLinkedUsers();
        if (linkedUsers != null) {
            return linkedUsers.size();
        }
        return 0;
    }

    public static final IMultiAnchorExtra LIZIZ(ISwitchSceneData iSwitchSceneData) {
        Intrinsics.checkNotNullParameter(iSwitchSceneData, "<this>");
        IMultiAnchorExtraBridge multiAnchorExtra = iSwitchSceneData.getMultiAnchorExtra();
        if (multiAnchorExtra != null) {
            return (IMultiAnchorExtra) multiAnchorExtra.castTo(IMultiAnchorExtra.class);
        }
        return null;
    }

    public static final boolean LIZJ(ISwitchSceneData iSwitchSceneData) {
        Intrinsics.checkNotNullParameter(iSwitchSceneData, "<this>");
        if (iSwitchSceneData.getToLinkerId() > 0) {
            return true;
        }
        return false;
    }
}
