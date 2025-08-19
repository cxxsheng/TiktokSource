package com.bytedance.android.live.recharge.platform.model;

import X.C21171917mU;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface DiamondBuyPanelSignInfoData extends FlexModel<DiamondBuyPanelSignInfoData> {
    public static final C21171917mU Companion = C21171917mU.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getRenderDataInfo();

    List<SignData> getSignInfos();

    int getType();

    void setRenderDataInfo(String str);

    void setSignInfos(List<? extends SignData> list);

    void setType(int i);
}
