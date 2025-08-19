package com.bytedance.android.livesdk.link.model;

import X.AnonymousClass1732;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IMultiPKModeInfo extends FlexModel<IMultiPKModeInfo> {
    public static final AnonymousClass1732 Companion = AnonymousClass1732.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    /* synthetic */ String getBattleConfigSettingStr();

    /* synthetic */ int getModeTab();

    Map<String, Long> getRevUserIdToTeamId();

    /* synthetic */ int getSwitchSource();

    /* synthetic */ long getVersion();
}
