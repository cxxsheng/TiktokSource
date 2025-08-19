package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0AD5;
import X.C0AK0;
import X.InterfaceC21248217yn;
import android.text.TextUtils;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes51.dex */
public abstract class TalkRoomBaseDynamicEmoji implements C0AD5, ITalkRoomDynamicEmojiFlex {

    @IgnoreProtoFieldCheck
    @SerializedName("disable")
    public boolean disable;

    @SerializedName("category_type")
    public int emojiCategory;

    @SerializedName("emoji_id")
    public long emojiId;

    @SerializedName("emoji_name")
    public String emojiName;

    @SerializedName("emoji_sound")
    public String emojiSoundUrl;

    @SerializedName("type")
    public int emojiType;

    @SerializedName("is_random")
    public boolean isRandomEmoji;
    public transient Type type = Type.NormalEmoji;

    @SerializedName("animation_duration_ms")
    public long animationDuration = 1000;

    @SerializedName("emoji_result_duration_ms")
    public long emojiResultShowDuration = 1000;

    public enum Type {
        DummyEmoji,
        NormalEmoji
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public abstract /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public abstract /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public abstract /* synthetic */ C0AK0 digitAvatarEmojiData();

    public String getEmojiLabelOrNull() {
        return null;
    }

    public boolean isNewRandomEmoji() {
        return false;
    }

    public long getDynamicAnimDuration() {
        long j = this.animationDuration;
        if (j < 1000) {
            return 1000L;
        }
        return j;
    }

    public long getEmojiResultShowDuration() {
        long j = this.emojiResultShowDuration;
        if (j < 1000) {
            return 1000L;
        }
        return j;
    }

    public boolean isComboEmoji() {
        if (this.emojiType == 3) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean isDigitAvatarEmoji() {
        if (this.emojiCategory == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean isInteractEmoji() {
        if (this.emojiType == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex
    public boolean isSoundEmoji() {
        return !TextUtils.isEmpty(this.emojiSoundUrl);
    }

    public boolean isThanksInteractEmoji() {
        if (this.emojiCategory == 4) {
            return true;
        }
        return false;
    }
}
