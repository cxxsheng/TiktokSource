package com.bytedance.android.live.profit.dress.config;

import X.C21233317wO;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IEnterEffectConfig extends FlexModel<IEnterEffectConfig> {
    public static final C21233317wO Companion = C21233317wO.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAlignment();

    long getAlignmentOffset();

    long getAnimAssetId();

    IImageModel getAnimatedBadge();

    String getAvatarBorderDressId();

    long getAvatarPos();

    IImageModel getBadge();

    long getCenterAnimAssetId();

    String getDressId();

    IImageModel getDynamicImage();

    Map<String, String> getExtra();

    boolean getHasSweepLight();

    IImageModel getIcon();

    long getMp4AnimAssetId();

    IDressProfilePreviewConfig getProfilePreviewConfig();

    int getStayTime();

    IText getTemplate();

    IText getText();

    IImageModel getTextIcon();

    IImageModel getTextIconOverlay();

    long getType();
}
