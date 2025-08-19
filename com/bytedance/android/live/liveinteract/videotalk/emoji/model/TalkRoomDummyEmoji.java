package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.AbstractC264980AJx;
import X.C0AK0;
import X.C0AOC;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;

/* loaded from: classes51.dex */
public class TalkRoomDummyEmoji extends TalkRoomBaseDynamicEmoji {
    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITalkRoomDynamicEmojiFlex>> R castTo(Class<R> cls) {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITalkRoomDynamicEmojiFlex>> R castToOrNull(Class<R> cls) {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public C0AK0 digitAvatarEmojiData() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public IImageModel emojiDynamicImage() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public IImageModel emojiImage() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public C0AOC emojiPermission() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public AbstractC264980AJx emojiTag() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public EmojiCustomizedRandomResource getCustomizedRandomResource() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public C0AK0 getDigitAvatarEmojiData() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean getDisable() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public int getEmojiCategory() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public long getEmojiId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public IImageModel getEmojiImage() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public String getEmojiName() {
        return "";
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public C0AOC getEmojiPermission() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public String getEmojiSoundUrl() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public int getEmojiStatus() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public int getEmojiType() {
        return 0;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public ITalkRoomInteractEmoji getInteractEmoji() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public ITalkRoomInteractEmoji interactEmoji() {
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean isRandomEmoji() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public void setRandomEmoji(boolean z) {
    }

    public TalkRoomDummyEmoji() {
        this.type = TalkRoomBaseDynamicEmoji.Type.DummyEmoji;
    }
}
