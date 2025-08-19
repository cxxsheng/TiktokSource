package com.bytedance.android.livesdk.gift.model;

import X.C0ADO;
import X.C0ADP;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IGiftExtraListModel extends FlexModel<IGiftExtraListModel>, C0ADP {
    public static final C0ADO Companion = C0ADO.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.C0ADP
    List<IGiftExtraWrapper> getGiftExtras();

    @Override // X.C0ADP
    Map<Long, IPageExtraWrapper> getPageExtra();

    @Override // X.C0ADP
    Map<String, IGiftSceneConfig> getSceneConfigMap();
}
