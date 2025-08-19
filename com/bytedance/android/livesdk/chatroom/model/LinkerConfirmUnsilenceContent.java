package com.bytedance.android.livesdk.chatroom.model;

import X.C0A0C;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface LinkerConfirmUnsilenceContent extends FlexModel<LinkerConfirmUnsilenceContent> {
    public static final C0A0C Companion = C0A0C.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getFromRoomId();

    String getToast();

    String get_fromOpenId();

    long get_fromUserId();

    void setFromRoomId(long j);

    void setToast(String str);

    void set_fromOpenId(String str);

    void set_fromUserId(long j);
}
