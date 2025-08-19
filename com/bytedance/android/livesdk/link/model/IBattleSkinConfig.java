package com.bytedance.android.livesdk.link.model;

import X.C0AWV;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleSkinConfig extends FlexModel<IBattleSkinConfig> {
    public static final C0AWV Companion = C0AWV.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getDrawAnimationUrl();

    Long getEnterShowTimeMs();

    Long getEnterUserInfoPosition();

    String getLoseAnimationUrl();

    IImageModel getRoomBgBottomImage();

    IImageModel getRoomBgTopImage();

    String getStartAnimationUrl();

    String getWinAnimationUrl();

    boolean isShowEnterUserInfo();

    void setEnterShowTimeMs(Long l);

    void setEnterUserInfoPosition(Long l);
}
