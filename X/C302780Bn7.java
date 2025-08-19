package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302780Bn7 {
    public static ChatMatchDialog LIZ(IRoom iRoom, DataCenter dataCenter, IText iText, boolean z, ChatMatchViewModel chatMatchViewModel, Boolean bool) {
        ChatMatchDialog chatMatchDialog = new ChatMatchDialog();
        chatMatchDialog.setRoom(iRoom);
        chatMatchDialog.setDataCenter(dataCenter);
        chatMatchDialog.setTitleText(iText);
        chatMatchDialog.setFromApplyReason(z);
        if (chatMatchViewModel == null) {
            chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget");
        }
        chatMatchDialog.setVm(chatMatchViewModel);
        chatMatchDialog.setPrepareApplyMode(Intrinsics.areEqual(bool, Boolean.TRUE));
        return chatMatchDialog;
    }
}
