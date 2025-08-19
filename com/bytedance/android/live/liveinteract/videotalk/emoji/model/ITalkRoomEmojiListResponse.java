package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes52.dex */
public interface ITalkRoomEmojiListResponse extends FlexModel<ITalkRoomEmojiListResponse> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<ITalkRoomDynamicEmojiFlex> getEmojiList();

    String getSendLimitDesc();

    long getSendLimitTime();
}
