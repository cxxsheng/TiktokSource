package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Azt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285220Azt {
    public static final Boolean LIZ = new SSettingKey<Boolean>() { // from class: X.0Azu
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    public static boolean LIZ(IRoom iRoom) {
        Boolean boolValueOf;
        String currentUserIdStr;
        IRoomAuthStatus roomAuthStatus;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IRoomAuthStatus roomAuthStatus2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAI = ");
        Boolean bool = LIZ;
        sb.append(bool);
        sb.append(", roomAuth:");
        String anchorId = null;
        if (iRoom != null && (roomAuthStatus2 = iRoom.getRoomAuthStatus()) != null) {
            boolValueOf = Boolean.valueOf(roomAuthStatus2.isEnableAIClone());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.i("AICloneTag", StringBuilderCache.release(sb));
        boolean zLIZJ = PadConfigUtils.LIZJ();
        boolean zLJFF = FoldScreenUtils.LJFF();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if (iRoom != null) {
            anchorId = iRoom.getAnchorId();
        }
        boolean zAreEqual = Intrinsics.areEqual(currentUserIdStr, anchorId);
        if (zLIZJ || zLJFF || zAreEqual || !bool.booleanValue() || iRoom == null || (roomAuthStatus = iRoom.getRoomAuthStatus()) == null || !roomAuthStatus.isEnableAIClone()) {
            return false;
        }
        return true;
    }
}
