package com.bytedance.android.livesdk.interactivity.comment.frequentchat.util;

import X.AbstractC1582200rAN;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.interactivity.FrequentChatConfig;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class FrequentChatABHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(312));

    public static FrequentChatConfig LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrequentChatConfig) value;
    }

    public static boolean LIZIZ(AbstractC1582200rAN panelBridges) {
        CommentInputConfig.State state;
        IRoom iRoomMiddlewareRoom;
        boolean z;
        boolean z2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        CommentInputConfig commentInputConfig;
        Intrinsics.checkNotNullParameter(panelBridges, "panelBridges");
        CommentFlowContext commentFlowContextLJJIL = panelBridges.LJJIL();
        Boolean boolValueOf = null;
        currentUser = null;
        IBaseUser currentUser = null;
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LJIIIIZZ;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen) {
            ALogger.i("FrequentChatEnable", "config force use frequent chat");
            return true;
        }
        if (state == CommentInputConfig.State.ForeClose) {
            ALogger.i("FrequentChatEnable", "config force close frequent chat");
            return false;
        }
        DataCenter dataCenterLJJIJLIJ = panelBridges.LJJIJLIJ();
        if (dataCenterLJJIJLIJ != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenterLJJIJLIJ)) != null) {
            IRoomAuthStatus roomAuthStatus = iRoomMiddlewareRoom.getRoomAuthStatus();
            if (roomAuthStatus != null && roomAuthStatus.isFrequentChatEnable()) {
                z = true;
            } else {
                z = false;
            }
            if (z && LIZ().enable) {
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) != null) {
                    currentUser = iMiddlewareUserCenterUser2.getCurrentUser();
                }
                String ownerUserIdString = iRoomMiddlewareRoom.getOwnerUserIdString();
                if (currentUser != null && ownerUserIdString != null && !Intrinsics.areEqual(ownerUserIdString, "0") && TextUtils.equals(currentUser.getIdString(), ownerUserIdString)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!panelBridges.LJJJLZIJ() && !z2) {
                    IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null && iMiddlewareUserCenterUser.isAdmin()) {
                        ALogger.i("FrequentChatEnable", "is Admin");
                        return true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isAnchor: ");
                    sb.append(panelBridges.LJJJLZIJ());
                    sb.append(", is Anchor Audience: ");
                    sb.append(z2);
                    sb.append(", isAdmin: ");
                    sb.append(false);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    ALogger.i("FrequentChatUnable", msg);
                    return false;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isAnchor: ");
                sb2.append(panelBridges.LJJJLZIJ());
                sb2.append(", is Anchor Audience: ");
                sb2.append(z2);
                String msg2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg2, "msg");
                ALogger.i("FrequentChatEnable", msg2);
                return true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("roomauth: ");
            IRoomAuthStatus roomAuthStatus2 = iRoomMiddlewareRoom.getRoomAuthStatus();
            if (roomAuthStatus2 != null) {
                boolValueOf = Boolean.valueOf(roomAuthStatus2.isFrequentChatEnable());
            }
            sb3.append(boolValueOf);
            sb3.append(", setting value: ");
            sb3.append(LIZ().enable);
            String msg3 = StringBuilderCache.release(sb3);
            Intrinsics.checkNotNullParameter(msg3, "msg");
            ALogger.i("FrequentChatUnable", msg3);
        }
        return false;
    }
}
