package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelLandscapeDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585570rFo {
    @JvmStatic
    public static void LIZ(Context context, RoomContext roomContext, DataCenter dataCenter, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("ChatChannelLandscapeDialog") instanceof ChatChannelLandscapeDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ChatChannelLandscapeDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelLandscapeDialog");
                ChatChannelLandscapeDialog chatChannelLandscapeDialog = (ChatChannelLandscapeDialog) fragmentFindFragmentByTag;
                chatChannelLandscapeDialog.setAnimationType("right");
                chatChannelLandscapeDialog.roomContext = roomContext;
                chatChannelLandscapeDialog.dataCenter = dataCenter;
                chatChannelLandscapeDialog.channelId = j;
                chatChannelLandscapeDialog.showNow(supportFragmentManager, "ChatChannelLandscapeDialog");
                return;
            }
            ChatChannelLandscapeDialog chatChannelLandscapeDialog2 = new ChatChannelLandscapeDialog();
            chatChannelLandscapeDialog2.roomContext = roomContext;
            chatChannelLandscapeDialog2.dataCenter = dataCenter;
            chatChannelLandscapeDialog2.channelId = j;
            chatChannelLandscapeDialog2.showNow(supportFragmentManager, "ChatChannelLandscapeDialog");
        }
    }
}
