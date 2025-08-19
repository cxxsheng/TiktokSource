package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2455609d1;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicStarWishMessage extends FlexModel<ILinkMicStarWishMessage> {
    public static final C2455609d1 Companion = new Object() { // from class: X.09d1
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ILinkMicStarWishCloseContent getCloseContent();

    int getMsgType();

    ILinkMicStarWishOpenContent getOpenContent();

    ILinkMicStarWishUpdateContent getUpdateContent();
}
