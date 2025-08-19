package com.bytedance.android.livesdk.gift.model;

import X.C0AKY;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface GroupContainerData extends FlexModel<GroupContainerData> {
    public static final C0AKY Companion = C0AKY.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getCanAdjustPosition();

    String getContainerPayload();

    String getFoldUrl();

    String getHorizontalUrl();

    String getPositionJson();

    String getPreviewUrl();

    long getPriority();

    int getType();

    String getUrl();
}
