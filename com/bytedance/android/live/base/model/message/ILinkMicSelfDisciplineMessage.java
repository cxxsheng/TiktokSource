package com.bytedance.android.live.base.model.message;

import X.C09XN;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.ss.ugc.live.sdk.message.data.IMessage;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicSelfDisciplineMessage extends FlexModel<ILinkMicSelfDisciplineMessage>, IMessage {
    public static final C09XN Companion = new Object() { // from class: X.09XN
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkMicSelfDisciplineConfigContent getConfigContent();

    ILinkMicSelfDisciplineLikeContent getLikeContent();

    int getMsgType();
}
