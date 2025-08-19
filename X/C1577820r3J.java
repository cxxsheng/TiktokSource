package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577820r3J {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(AbstractC1587520rIx abstractC1587520rIx) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        String idString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IBaseUser currentUser2;
        String webcastId;
        IPublicAreaCommon iPublicAreaCommonLJJ;
        C2520109nQ chatMentionInfo;
        List<String> list;
        C2520109nQ chatMentionInfo2;
        List<String> list2;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
            return false;
        }
        IPublicAreaCommon iPublicAreaCommonLJJ2 = abstractC1587520rIx.LJJ();
        if (iPublicAreaCommonLJJ2 != null && (chatMentionInfo2 = iPublicAreaCommonLJJ2.getChatMentionInfo()) != null && (list2 = chatMentionInfo2.b) != null && list2.contains(idString)) {
            return true;
        }
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 == null || (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) == null || (currentUser2 = iMiddlewareUserCenterUser2.getCurrentUser()) == null || (webcastId = currentUser2.getWebcastId()) == null || (iPublicAreaCommonLJJ = abstractC1587520rIx.LJJ()) == null || (chatMentionInfo = iPublicAreaCommonLJJ.getChatMentionInfo()) == null || (list = chatMentionInfo.c) == null || !list.contains(webcastId)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(AbstractC1582200rAN bridge, IRoom iRoom) {
        IRoomAuthStatus roomAuthStatus;
        CommentInputConfig commentInputConfig;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        CommentFlowContext commentFlowContextLJJIL = bridge.LJJIL();
        if ((commentFlowContextLJJIL == null || ((commentInputConfig = commentFlowContextLJJIL.LJFF) != null && commentInputConfig.LJIJI)) && iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.enableChatMentionV2() && roomAuthStatus.isEnableUserCard() && new SettingKey<Boolean>() { // from class: X.082U
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }
}
