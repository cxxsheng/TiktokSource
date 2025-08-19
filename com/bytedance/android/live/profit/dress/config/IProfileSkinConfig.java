package com.bytedance.android.live.profit.dress.config;

import X.C21198717qo;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.IFlexImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IProfileSkinConfig extends FlexModel<IProfileSkinConfig> {
    public static final C21198717qo Companion = C21198717qo.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBorderPng();

    IFlexImageModel getBorderPoint9();

    IFlexImageModel getMainButtonPng();

    IImageModel getMainButtonWebp();

    IImageModel getOverallBgImg();

    IImageModel getPanelLoopEffect();

    IImageModel getPanelOpenEffect();

    long getParallaxAssetId();

    long getProfileDisplayAssetId();

    IImageModel getRightPng();
}
