package com.bytedance.android.live.profit.dress.config;

import X.C21195317qG;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes8.dex */
public interface ILinkmicRealTimeChorusStage extends FlexModel<ILinkmicRealTimeChorusStage> {
    public static final C21195317qG Companion = C21195317qG.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBgImage();

    IImageModel getCloseEffectImage();

    IImageModel getEnterBtnImage();

    IChorusEvaluateEffectConfig getEvaluateConfig();

    IImageModel getJoinChorusBtnImage();

    IImageModel getLeadSingerIconImage();

    IChorusMidiConfig getMidiConfig();

    IImageModel getShareBgImage();

    IImageModel getSongTitleBgImage();

    IChorusStageEffectConfig getStageEffectConfig();

    String getThemeColor();

    List<IImageModel> getVoiceWaveImages();
}
