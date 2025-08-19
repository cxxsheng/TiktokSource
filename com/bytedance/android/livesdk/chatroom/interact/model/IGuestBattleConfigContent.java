package com.bytedance.android.livesdk.chatroom.interact.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IGuestBattleConfigContent extends FlexModel<IGuestBattleConfigContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getLast_battle_duration_by_anchor();

    long getLoserNum();

    int getScoreType();

    long is_anchor_involved();

    void setLast_battle_duration_by_anchor(long j);

    void setLoserNum(long j);

    void setScoreType(int i);

    void set_anchor_involved(long j);
}
