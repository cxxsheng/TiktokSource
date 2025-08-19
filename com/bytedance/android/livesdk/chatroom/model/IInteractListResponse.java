package com.bytedance.android.livesdk.chatroom.model;

import X.C261320A5v;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface IInteractListResponse extends FlexModel<IInteractListResponse> {
    public static final int[] CURRENT_VERSION_SUPPORT_TYPE = {1, 3, 2, 5, 6, 10, 7, 8, 10};

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<Integer> getCurInteractType();

    Map<Long, ? extends IExclusiveList> getExclusiveList();

    List<ILinkmicInteractItem> getInteractItems();

    List<Long> getPlayingList();

    List<C261320A5v> getRoomModeItemList();
}
