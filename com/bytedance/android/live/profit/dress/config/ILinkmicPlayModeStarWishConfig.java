package com.bytedance.android.live.profit.dress.config;

import X.C21198217qj;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILinkmicPlayModeStarWishConfig extends FlexModel<ILinkmicPlayModeStarWishConfig> {
    public static final C21198217qj Companion = C21198217qj.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAllowListId();

    String getBannerBgImg();

    String getBannerBgImgAudience();

    List<Integer> getEffectScenes();

    boolean getGlobalValid();

    String getHonorRanklistBgImg();

    String getPlayModeDetailImg();

    String getStartPlayModeBgImg();

    void setBannerBgImgAudience(String str);
}
