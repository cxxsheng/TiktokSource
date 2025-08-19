package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public interface ILandscapeAreaCommonApi extends FlexModel<ILandscapeAreaCommonApi>, ILandscapeAreaCommon {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ List<String> getColorList();

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommon
    /* synthetic */ boolean getShowFontColor();

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommon
    /* synthetic */ boolean isShowHead();

    @Override // com.bytedance.android.live.base.model.message.ILandscapeAreaCommon
    /* synthetic */ boolean isStarMessage();
}
