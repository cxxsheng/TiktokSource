package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577560r2t {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(IBaseLiveMessage message) {
        IRoomMessage iRoomMessage;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!Intrinsics.areEqual(message.getMessageMethod(), "WebcastRoomMessage") || !(message instanceof IRoomMessage) || (iRoomMessage = (IRoomMessage) message) == null || !iRoomMessage.isGiftTypeMessage()) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(IBaseLiveMessage iBaseLiveMessage) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        String idString;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null && (iBaseLiveMessage instanceof IGiftMessage)) {
            IBaseUser fromUser = ((IGiftMessage) iBaseLiveMessage).getFromUser();
            if (fromUser != null) {
                idString = fromUser.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(currentUserIdStr, idString)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
