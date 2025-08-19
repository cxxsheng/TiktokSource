package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C671890QGy;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes32.dex */
public interface ITalkRoomInteractEmoji extends FlexModel<ITalkRoomInteractEmoji> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IInteractEmojiAnim getPathEmoji();

    IInteractEmojiAnim getReceiverEmoji();

    C671890QGy getRevenueData();

    IInteractEmojiAnim getSenderEmoji();

    boolean isValid();

    void setPathEmoji(IInteractEmojiAnim iInteractEmojiAnim);

    void setReceiverEmoji(IInteractEmojiAnim iInteractEmojiAnim);

    void setRevenueData(C671890QGy c671890QGy);

    void setSenderEmoji(IInteractEmojiAnim iInteractEmojiAnim);
}
