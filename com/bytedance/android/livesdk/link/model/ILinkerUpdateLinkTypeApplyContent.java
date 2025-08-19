package com.bytedance.android.livesdk.link.model;

import X.C314430CEc;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkerUpdateLinkTypeApplyContent extends FlexModel<ILinkerUpdateLinkTypeApplyContent> {
    public static final C314430CEc Companion = new Object() { // from class: X.0CEc
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ String getAckMessage();

    Boolean getClientNoToast();

    String getFromUserIdString();

    /* synthetic */ int getLinkType();

    long getShowType();

    /* synthetic */ int getSource();

    String getToUserIdString();

    String getToast();

    void setClientNoToast(Boolean bool);
}
