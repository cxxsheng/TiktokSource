package X;

import com.bytedance.android.live.liveinteract.plantform.model.ContributeShowResponse;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomEmojiListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicEntranceList;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import java.util.List;

/* renamed from: X.0AZ5, reason: invalid class name */
/* loaded from: classes51.dex */
public interface C0AZ5 extends InterfaceC1530705sE {
    void onFetchBannerListSuccess(List<? extends ILinkmicInteractEntrance> list);

    void onFetchEntranceListSuccess(List<? extends ILinkmicEntranceList> list);

    void onFetchGuestHonorFailed(Throwable th);

    void onFetchGuestHonorSuccess(ContributeShowResponse.OwnerHonorInfo ownerHonorInfo);

    void onFetchInteractEntranceFailed(Throwable th);

    void onFetchInteractEntranceSuccess(List<? extends ILinkmicInteractEntrance> list);

    void onGetDynamicEmojiListFailure(Throwable th);

    void onGetDynamicEmojiListSuccess(ITalkRoomEmojiListResponse iTalkRoomEmojiListResponse);

    void onSendDynamicEmojiFailure(Throwable th);

    void onSendDynamicEmojiSuccess(C0A2M c0a2m);

    void onSilenceFailed(String str, Throwable th);

    void onSilenceSuccess(String str);

    void onUnSilenceFailed(String str, Throwable th);

    void onUnSilenceSuccess(String str);
}
