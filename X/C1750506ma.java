package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1750506ma {
    @JvmStatic
    public static final void LIZ(IBaseUser owner) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(owner, "owner");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1703006ev border = owner.getBorder();
        if (border == null || (strLIZIZ = ((C0AXZ) border).LIZIZ()) == null) {
            strLIZIZ = "none";
        }
        linkedHashMap.put("wear_id", strLIZIZ);
        MiddlewareLiveLogger.inst().sendLog("livesdk_user_icon_show", linkedHashMap, C274780Aj3.class, IRoom.class);
    }
}
