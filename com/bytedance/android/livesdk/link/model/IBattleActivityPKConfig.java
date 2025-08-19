package com.bytedance.android.livesdk.link.model;

import X.C0AXA;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleActivityPKConfig extends FlexModel<IBattleActivityPKConfig> {
    public static final C0AXA Companion = C0AXA.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityName();

    List<IImageModel> getBackgroundImageList();

    IText getDisplayTabText();

    long getEndTime();

    String getHistoryPageUrl();

    IImageModel getInviteButtonImage();

    String getInviteButtonText();

    IImageModel getRandomButtonImage();

    String getRandomButtonText();

    String getRulePageUrl();

    String getSearchTabText();

    long getStartTime();

    String getStep();

    List<IImageModel> getTabImageList();

    IImageModel getTopRightImage();

    String getTopRightUrl();
}
