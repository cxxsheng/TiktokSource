package com.bytedance.android.livesdk.gift.model;

import X.AnonymousClass1825;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface GiftTrayInfo extends FlexModel<GiftTrayInfo> {
    public static final AnonymousClass1825 Companion = AnonymousClass1825.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBuffLevel();

    long getDuration();

    long getOriginGiftId();

    String getToast();

    String getToolbarCardName();

    IImageModel getTrayBaseImg();

    IImageModel getTrayBaseImgV2();

    IImageModel getTrayBaseWebpImg();

    IText getTrayDisplayText();

    IImageModel getTrayDynamicImg();

    int getTrayGroupMode();

    IImageModel getTrayHeadImg();

    long getTrayLevel();

    TrayPostEffect getTrayPostEffect();

    TrayPreEffect getTrayPreEffect();

    IImageModel getTrayRightImg();

    IImageModel getTrayRightImgV2();

    String getTraySchemaUrl();

    int getTraySlideRate();

    int getTrayType();

    boolean getUserHighLayer();

    void setTrayPostEffect(TrayPostEffect trayPostEffect);
}
