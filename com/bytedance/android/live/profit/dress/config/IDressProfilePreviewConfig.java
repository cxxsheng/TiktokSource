package com.bytedance.android.live.profit.dress.config;

import X.C1635980sZ7;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IDressProfilePreviewConfig extends FlexModel<IDressProfilePreviewConfig> {
    public static final C1635980sZ7 Companion = C1635980sZ7.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IButtonConfig getButtonConfig();

    boolean getEnablePreview();

    String getLogExtra();

    long getProfilePreviewAssetId();

    int getProfileTextAlignTypeInt();
}
