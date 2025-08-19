package X;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7K, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7K {
    @JvmStatic
    public static TalkRoomFeedbackDialog LIZ(int i, boolean z, String requestPage, String str, InterfaceC1763706oi interfaceC1763706oi, DataCenter dataCenter, boolean z2, C308890Bwy c308890Bwy, Integer num, Object obj) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        TalkRoomFeedbackDialog talkRoomFeedbackDialog = new TalkRoomFeedbackDialog();
        talkRoomFeedbackDialog.room = C309360Bxj.LJIIJ().getCurrentRoom();
        talkRoomFeedbackDialog.isAnchor = z;
        talkRoomFeedbackDialog.scene = i;
        talkRoomFeedbackDialog.requestPage = requestPage;
        talkRoomFeedbackDialog.setCancelable(false);
        if (str != null) {
            talkRoomFeedbackDialog.thirdPartyScene = str;
        }
        if (interfaceC1763706oi != null) {
            talkRoomFeedbackDialog.dialogListener = interfaceC1763706oi;
        }
        talkRoomFeedbackDialog.dataCenter = dataCenter;
        talkRoomFeedbackDialog.isOnlyFeedbackMode = z2;
        talkRoomFeedbackDialog.optTexts = c308890Bwy;
        talkRoomFeedbackDialog.playMode = num;
        talkRoomFeedbackDialog.extra = obj;
        return talkRoomFeedbackDialog;
    }
}
