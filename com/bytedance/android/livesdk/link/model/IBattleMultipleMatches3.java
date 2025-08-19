package com.bytedance.android.livesdk.link.model;

import X.C2495609jT;
import X.InterfaceC21248217yn;
import X.InterfaceC2479609gt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleMultipleMatches3 extends FlexModel<IBattleMultipleMatches3>, InterfaceC2479609gt {
    public static final C2495609jT Companion = C2495609jT.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ boolean getEnd();

    /* synthetic */ Map<String, IBattleMultipleMatchesUserInfo> getUserInfoMap();
}
