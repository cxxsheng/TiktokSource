package com.bytedance.android.livesdk.link.model;

import X.C0AW0;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattlePanel extends FlexModel<IBattlePanel> {
    public static final C0AW0 Companion = C0AW0.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBackImg();

    int getBattlePanelType();

    IPanelBtn getButton();

    ICustomConfig getCustomConfig();

    String getForbiddenText();

    IProfitGameConfig getGameConfig();

    IBattleSelfData getSelfData();

    long getSelfDataIndex();

    IBattleShellConfig getShellConfig();

    ISpecifyGiftConfig getSpecifyGiftConfig();

    String getTagText();

    IPanelTitle getTitle();

    Boolean isForbidden();

    void setCustomConfig(ICustomConfig iCustomConfig);

    void setSpecifyGiftConfig(ISpecifyGiftConfig iSpecifyGiftConfig);
}
