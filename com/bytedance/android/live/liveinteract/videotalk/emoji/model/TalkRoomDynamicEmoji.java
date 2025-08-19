package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.AbstractC264980AJx;
import X.C0AK0;
import X.C0AOC;
import X.C264990AJy;
import X.InterfaceC21248217yn;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TalkRoomDynamicEmoji extends TalkRoomBaseDynamicEmoji implements FlexModel.Delegated<ITalkRoomDynamicEmojiFlex> {

    @SerializedName("customized_random_resource")
    public EmojiCustomizedRandomResource customizedRandomResource;
    public transient FlexModelDelegate<ITalkRoomDynamicEmojiFlex> delegate = new FlexModelDelegate<>(ITalkRoomDynamicEmojiFlex.class, this);

    @SerializedName("avatar_resource")
    public TalkRoomDigitAvatarEmoji digitAvatarEmojiData;

    @SerializedName("emoji_dynamic_image")
    public IImageModel emojiDynamicImage;

    @SerializedName("emoji_image")
    public IImageModel emojiImage;

    @SerializedName("emoji_label")
    public String emojiLabel;

    @SerializedName("permission")
    public TalkRoomEmojiPermission emojiPermission;

    @SerializedName("emoji_status")
    public int emojiStatus;

    @SerializedName("emoji_tag")
    public C264990AJy emojiTag;

    @SerializedName("interact_resource")
    public TalkRoomInteractEmoji interactEmoji;

    @SerializedName("need_reverse")
    public boolean needReverse;

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public C0AK0 digitAvatarEmojiData() {
        return this.digitAvatarEmojiData;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public IImageModel emojiDynamicImage() {
        return this.emojiDynamicImage;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public IImageModel emojiImage() {
        return this.emojiImage;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public C0AOC emojiPermission() {
        return this.emojiPermission;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public AbstractC264980AJx emojiTag() {
        return this.emojiTag;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public EmojiCustomizedRandomResource getCustomizedRandomResource() {
        return this.customizedRandomResource;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ITalkRoomDynamicEmojiFlex> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public TalkRoomDigitAvatarEmoji getDigitAvatarEmojiData() {
        return this.digitAvatarEmojiData;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean getDisable() {
        return this.disable;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public int getEmojiCategory() {
        return this.emojiCategory;
    }

    public IImageModel getEmojiDynamicImage() {
        return this.emojiDynamicImage;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public long getEmojiId() {
        return this.emojiId;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public IImageModel getEmojiImage() {
        return this.emojiImage;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji
    public String getEmojiLabelOrNull() {
        return this.emojiLabel;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public String getEmojiName() {
        return this.emojiName;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public TalkRoomEmojiPermission getEmojiPermission() {
        return this.emojiPermission;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public String getEmojiSoundUrl() {
        return this.emojiSoundUrl;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public int getEmojiStatus() {
        return this.emojiStatus;
    }

    public C264990AJy getEmojiTag() {
        return this.emojiTag;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public int getEmojiType() {
        return this.emojiType;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public ITalkRoomInteractEmoji getInteractEmoji() {
        return this.interactEmoji;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public ITalkRoomInteractEmoji interactEmoji() {
        return this.interactEmoji;
    }

    public boolean isNeedReverse() {
        return this.needReverse;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean isRandomEmoji() {
        return this.isRandomEmoji;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji
    public long getDynamicAnimDuration() {
        long j = this.animationDuration;
        if (j < 1000) {
            return 1000L;
        }
        return j;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji
    public long getEmojiResultShowDuration() {
        long j = this.emojiResultShowDuration;
        if (j < 1000) {
            return 1000L;
        }
        return j;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean isInteractEmoji() {
        if (this.emojiType == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji
    public boolean isNewRandomEmoji() {
        EmojiCustomizedRandomResource emojiCustomizedRandomResource = this.customizedRandomResource;
        if (emojiCustomizedRandomResource == null || emojiCustomizedRandomResource.getType() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean isSoundEmoji() {
        return !TextUtils.isEmpty(this.emojiSoundUrl);
    }

    public TalkRoomDynamicEmoji() {
        this.type = TalkRoomBaseDynamicEmoji.Type.NormalEmoji;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public void setRandomEmoji(boolean z) {
        this.isRandomEmoji = z;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITalkRoomDynamicEmojiFlex>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ITalkRoomDynamicEmojiFlex>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
