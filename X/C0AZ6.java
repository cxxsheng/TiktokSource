package X;

import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import java.util.List;

/* renamed from: X.0AZ6, reason: invalid class name */
/* loaded from: classes51.dex */
public interface C0AZ6 extends InterfaceC1530705sE {
    void onFetchEntranceListSuccess(List<? extends ILinkmicEntranceList> list);

    void onFetchGuestHonorFailed(Throwable th);

    void onFetchGuestHonorSuccess(ContributeShowResponse.OwnerHonorInfo ownerHonorInfo);

    void onFetchInteractEntranceFailed(Throwable th);

    void onFetchInteractEntranceSuccess(List<? extends ILinkmicInteractEntrance> list);

    void onFollowOperationFailed(Throwable th);

    void onFollowOperationSuccess(IFollowPair iFollowPair);

    void onGetInteractEmojiListFailed(Throwable th);

    void onGetInteractEmojiListSuccess(ITalkRoomEmojiListResponse iTalkRoomEmojiListResponse);

    void onSendInteractEmojiFailed(Throwable th);

    void onSendInteractEmojiSuccess(C0A2M c0a2m);
}
