package com.bytedance.android.live.liveinteract.chatroom.chatroom.seat;

import X.AbstractC667770Q1c;
import X.C0CJ3;
import X.C307220BuH;
import X.InterfaceC667780Q1d;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.livesdk.chatroom.ui.DynamicEmojiView;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class DynamicEmojiTask extends AbstractC667770Q1c {
    public final InterfaceC667780Q1d LIZIZ;
    public final DynamicEmojiView LIZJ;
    public final HSImageView LIZLLL;

    @Override // X.AbstractC667770Q1c
    public final void LIZIZ(C307220BuH event) {
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C0CJ3) {
            C0CJ3 c0cj3 = (C0CJ3) event;
            DynamicEmojiCoreInfo dynamicEmojiCoreInfo = c0cj3.LIZ;
            if (dynamicEmojiCoreInfo != null && (talkRoomBaseDynamicEmoji = dynamicEmojiCoreInfo.LIZIZ) != null && talkRoomBaseDynamicEmoji.isNewRandomEmoji()) {
                return;
            }
            this.LIZIZ.LIZ(SeatAnimTaskState.DYNAMIC_EMOJI);
            HSImageView hSImageView = this.LIZLLL;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            DynamicEmojiView dynamicEmojiView = this.LIZJ;
            if (dynamicEmojiView != null) {
                dynamicEmojiView.LIZIZ(c0cj3.LIZ, new ALambdaS540S0200000_15(this, event, 8));
                return;
            }
            return;
        }
        AbstractC667770Q1c abstractC667770Q1c = this.LIZ;
        if (abstractC667770Q1c != null) {
            abstractC667770Q1c.LIZIZ(event);
        }
    }

    public DynamicEmojiTask(InterfaceC667780Q1d taskStateListener, DynamicEmojiView dynamicEmojiView, HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(taskStateListener, "taskStateListener");
        this.LIZIZ = taskStateListener;
        this.LIZJ = dynamicEmojiView;
        this.LIZLLL = hSImageView;
    }
}
