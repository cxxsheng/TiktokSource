package com.bytedance.android.live.liveinteract.videotalk.emoji.widget;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class DynamicEmojiCoreInfo {
    public final IBaseUser LIZ;
    public final TalkRoomBaseDynamicEmoji LIZIZ;
    public final IImageModel LIZJ;
    public final ICommonMessageData LIZLLL;

    public final ICommonMessageData getBaseMessage() {
        return this.LIZLLL;
    }

    public DynamicEmojiCoreInfo(IBaseUser fromUser, TalkRoomBaseDynamicEmoji dynamicEmoji, IImageModel iImageModel, ICommonMessageData iCommonMessageData) {
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(dynamicEmoji, "dynamicEmoji");
        this.LIZ = fromUser;
        this.LIZIZ = dynamicEmoji;
        this.LIZJ = iImageModel;
        this.LIZLLL = iCommonMessageData;
    }
}
