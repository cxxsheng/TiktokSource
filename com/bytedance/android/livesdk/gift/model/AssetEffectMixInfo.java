package com.bytedance.android.livesdk.gift.model;

import X.C1638990sdy;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface AssetEffectMixInfo extends FlexModel<AssetEffectMixInfo> {
    public static final C1638990sdy Companion = C1638990sdy.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<EffectMixImageInfo> getEffectMixImageInfoList();

    List<EffectMixTextInfo> getEffectMixTextInfoList();

    void setEffectMixImageInfoList(List<? extends EffectMixImageInfo> list);

    void setEffectMixTextInfoList(List<? extends EffectMixTextInfo> list);
}
