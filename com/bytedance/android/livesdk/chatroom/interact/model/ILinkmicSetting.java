package com.bytedance.android.livesdk.chatroom.interact.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ILinkmicSetting extends FlexModel<ILinkmicSetting> {

    /* renamed from: com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting$-CC, reason: invalid class name */
    /* loaded from: classes52.dex */
    public final /* synthetic */ class CC {
        public static boolean isOpen(int i) {
            return i == 0 || i == 1;
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    ISettingContent getContent();

    int getKey();

    int getValue();

    boolean isOpen();
}
