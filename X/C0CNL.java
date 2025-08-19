package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomEmojiListResponse;

/* renamed from: X.0CNL, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CNL extends InterfaceC1530705sE {
    void onGetDynamicEmojiListFailure(Throwable th);

    void onGetDynamicEmojiListSuccess(TalkRoomEmojiListResponse talkRoomEmojiListResponse);

    void onSendDynamicEmojiFailure(Throwable th);

    void onSendDynamicEmojiSuccess(C0A2M c0a2m);

    void onSilenceFailed(String str, Throwable th);

    void onSilenceSuccess(String str);

    void onUnSilenceFailed(String str, Throwable th);

    void onUnSilenceSuccess(String str);
}
