package com.bytedance.android.live.profit.dress.config;

import X.C21197617qd;
import X.C21197717qe;
import X.C21197817qf;
import X.C21197917qg;
import X.C21198017qh;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IGuestBattleThemeElementConfig extends FlexModel<IGuestBattleThemeElementConfig> {
    public static final C21197717qe Companion = C21197717qe.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IGuestBattleFirstConfig extends FlexModel<IGuestBattleFirstConfig> {
        public static final C21197817qf Companion = C21197817qf.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        List<IGuestBattleGradeConfig> getGradeConfigs();

        String getName();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IGuestBattleGradeConfig extends FlexModel<IGuestBattleGradeConfig> {
        public static final C21198017qh Companion = C21198017qh.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getBeautyEffectId();

        String getDecorationId();

        IImageModel getLinkMicEffect();

        String getName();

        IImageModel getPlayValueIcon();

        IImageModel getResultEffect();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IGuestBattlePlayerConfig extends FlexModel<IGuestBattlePlayerConfig> {
        public static final C21197917qg Companion = C21197917qg.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getDecorationId();
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IGuestBattleStragglerConfig extends FlexModel<IGuestBattleStragglerConfig> {
        public static final C21197617qd Companion = C21197617qd.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IGuestBattleGradeConfig getGradeConfig();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAllowListId();

    IImageModel getBannerBackground();

    IGuestBattleFirstConfig getFirstConfig();

    boolean getGlobalEnable();

    IImageModel getPlayRuleImage();

    IImageModel getRankListCrownBackground();

    IImageModel getRoomBackground();

    List<Long> getScenes();

    IGuestBattlePlayerConfig getSecondPlaceConfig();

    IGuestBattleStragglerConfig getStragglerConfig();

    IGuestBattlePlayerConfig getThirdPlaceConfig();
}
