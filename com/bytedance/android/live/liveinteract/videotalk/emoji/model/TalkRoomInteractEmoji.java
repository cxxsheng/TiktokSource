package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C671890QGy;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TalkRoomInteractEmoji extends FlexModelBase<ITalkRoomInteractEmoji> implements ITalkRoomInteractEmoji {

    @SerializedName("pass_image")
    public InteractEmojiAnim pathEmoji;

    @SerializedName("to_image")
    public InteractEmojiAnim receiverEmoji;

    @IgnoreProtoDecode
    public transient String resourcePath;

    @IgnoreProtoDecode
    public transient C671890QGy revenueData;

    @SerializedName("from_image")
    public InteractEmojiAnim senderEmoji;

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public InteractEmojiAnim getPathEmoji() {
        return this.pathEmoji;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public InteractEmojiAnim getReceiverEmoji() {
        return this.receiverEmoji;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public C671890QGy getRevenueData() {
        return this.revenueData;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public InteractEmojiAnim getSenderEmoji() {
        return this.senderEmoji;
    }

    public InteractEmojiAnim pathEmoji() {
        return this.pathEmoji;
    }

    public InteractEmojiAnim receiverEmoji() {
        return this.receiverEmoji;
    }

    public InteractEmojiAnim senderEmoji() {
        return this.senderEmoji;
    }

    public TalkRoomInteractEmoji() {
        super(ITalkRoomInteractEmoji.class);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public boolean isValid() {
        InteractEmojiAnim interactEmojiAnim = this.pathEmoji;
        if (interactEmojiAnim != null && interactEmojiAnim.isValid()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public void setRevenueData(C671890QGy c671890QGy) {
        this.revenueData = c671890QGy;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public void setPathEmoji(IInteractEmojiAnim iInteractEmojiAnim) {
        this.pathEmoji = (InteractEmojiAnim) iInteractEmojiAnim;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public void setReceiverEmoji(IInteractEmojiAnim iInteractEmojiAnim) {
        this.receiverEmoji = (InteractEmojiAnim) iInteractEmojiAnim;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji
    public void setSenderEmoji(IInteractEmojiAnim iInteractEmojiAnim) {
        this.senderEmoji = (InteractEmojiAnim) iInteractEmojiAnim;
    }
}
