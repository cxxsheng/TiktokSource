package com.bytedance.android.livesdk.link.model;

import X.C2508009lT;
import X.InterfaceC21248217yn;
import X.InterfaceC2479609gt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleEffectInfo extends FlexModel<IBattleEffectInfo>, InterfaceC2479609gt {
    public static final C2508009lT Companion = C2508009lT.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ Map<String, IAnchorEffect> getAnchorEffectMap();
}
