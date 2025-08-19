package com.bytedance.android.livesdk.link.model;

import X.C0AWC;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IReserveRecord extends FlexModel<IReserveRecord> {
    public static final C0AWC Companion = C0AWC.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBattleAttachedInfo();

    String getDescText();

    IButton getInviteBtn();

    IButton getReplyBtn();

    String getReserveId();

    IRoom getRoom();

    List<IBattleRivalTag> getTags();

    IBaseUser getUser();

    void setTags(List<? extends IBattleRivalTag> list);
}
