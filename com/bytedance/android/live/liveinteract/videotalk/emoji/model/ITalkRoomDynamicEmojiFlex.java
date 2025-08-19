package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.AbstractC264980AJx;
import X.C0AD5;
import X.C0AK0;
import X.C0AOC;
import X.C0C0K;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ITalkRoomDynamicEmojiFlex extends FlexModel<ITalkRoomDynamicEmojiFlex>, C0AD5 {
    public static final C0C0K Companion = new Object() { // from class: X.0C0K
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ C0AK0 digitAvatarEmojiData();

    IImageModel emojiDynamicImage();

    IImageModel emojiImage();

    C0AOC emojiPermission();

    AbstractC264980AJx emojiTag();

    EmojiCustomizedRandomResource getCustomizedRandomResource();

    C0AK0 getDigitAvatarEmojiData();

    boolean getDisable();

    int getEmojiCategory();

    long getEmojiId();

    IImageModel getEmojiImage();

    String getEmojiName();

    C0AOC getEmojiPermission();

    String getEmojiSoundUrl();

    int getEmojiStatus();

    int getEmojiType();

    ITalkRoomInteractEmoji getInteractEmoji();

    ITalkRoomInteractEmoji interactEmoji();

    boolean isDigitAvatarEmoji();

    boolean isInteractEmoji();

    boolean isRandomEmoji();

    boolean isSoundEmoji();

    void setRandomEmoji(boolean z);
}
