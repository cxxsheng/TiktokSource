package com.bytedance.android.livesdk.link.model;

import X.C2527909og;
import X.C2528109oi;
import X.C2528209oj;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkMicArmiesMessage extends InterfaceC21248217yn<ILinkMicArmiesMessageBridge>, ILinkMicArmiesMessageBridge {
    public static final C2527909og Companion = C2527909og.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IUserArmies extends FlexModel<IUserArmies> {
        public static final C2528109oi Companion = C2528109oi.LIZ;

        @JsonAdapter(FlexModelTypeAdapterFactory.class)
        public interface IUserArmy extends FlexModel<IUserArmy> {
            public static final C2528209oj Companion = C2528209oj.LIZ;

            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castTo(Class cls);

            @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
            /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

            IImageModel getAvatar();

            String getNickname();

            long getScore();

            String getUserId();

            void setAvatar(IImageModel iImageModel);

            void setNickname(String str);

            void setScore(long j);
        }

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        List<IUserArmy> getUserArmies();

        void setUserArmies(List<? extends IUserArmy> list);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    IBattleContributorsRankListV2 getRankListV2();

    String getTopShowText();

    List<IUserArmies> getUserArmiesList();

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);
}
