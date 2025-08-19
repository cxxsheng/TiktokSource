package com.bytedance.android.livesdk.gift.model;

import X.C17V4;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface DSAlertInfo extends FlexModel<DSAlertInfo> {
    public static final C17V4 Companion = C17V4.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBackground();

    int getErrorCode();

    String getIcon();

    String getLeftButtonText();

    String getLimitScene();

    String getRightButtonText();

    String getSchemaUrl();

    String getSlogan();

    String getText();

    String getTitle();
}
