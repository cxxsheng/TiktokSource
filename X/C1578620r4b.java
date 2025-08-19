package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578620r4b {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final ChatChannelCreateAndInviteRequestV3 LIZIZ(Context context, RoomContext roomContext, InterfaceC1579000r5D chatManager, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        return new ChatChannelCreateAndInviteRequestV3(context, roomContext, chatManager, null, dataCenter);
    }

    @JvmStatic
    public static final ChatChannelCreateAndInviteRequestV3 LIZ(Context context, RoomContext roomContext, InterfaceC1579000r5D chatManager, C1578630r4c createConfig, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        return new ChatChannelCreateAndInviteRequestV3(context, roomContext, chatManager, createConfig, dataCenter);
    }
}
