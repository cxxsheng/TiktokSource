package X;

import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import io.reactivex.functions.Consumer;

/* renamed from: X.0Bzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310630Bzm implements Consumer<C12M5<ILeaveChannelResponse>> {
    @Override // io.reactivex.functions.Consumer
    public final void accept(C12M5<ILeaveChannelResponse> c12m5) {
        ILeaveChannelResponse iLeaveChannelResponse;
        C12M5<ILeaveChannelResponse> c12m52 = c12m5;
        if (c12m52 != null && (iLeaveChannelResponse = c12m52.LIZJ) != null) {
            TalkRoomLogUtils.LJJJJL(0, iLeaveChannelResponse.getTotalApplyNum(), iLeaveChannelResponse.getTotalLinkedNum());
        }
    }
}
