package com.bytedance.android.livesdk.link.model;

import X.C2528409ol;
import X.C2528509om;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMvpListInfo extends FlexModel<IMvpListInfo> {
    public static final C2528509om Companion = C2528509om.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IMvpExtra extends FlexModel<IMvpExtra> {
        public static final C2528409ol Companion = C2528409ol.LIZ;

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

        void setUserId(String str);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAnchorId();

    List<IMvpExtra> getRankList();

    void setRankList(List<? extends IMvpExtra> list);
}
