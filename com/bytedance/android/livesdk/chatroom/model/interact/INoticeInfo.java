package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C0BX6;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface INoticeInfo extends FlexModel<INoticeInfo> {
    public static final C0BX6 Companion = new Object() { // from class: X.0BX6
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAction();

    long getAppId();

    boolean getNeedPush();

    long getUserId();

    void setAction(String str);

    void setAppId(long j);

    void setNeedPush(boolean z);

    void setUserId(long j);
}
