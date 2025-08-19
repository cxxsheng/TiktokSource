package com.bytedance.android.livesdk.link.model;

import X.C268000AVn;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleRivalsWithTab extends FlexModel<IBattleRivalsWithTab> {
    public static final C268000AVn Companion = C268000AVn.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getDefaultGroup();

    Map<Long, IGroupRivals> getGroupRivals();

    List<IBattleRival> getRivals();

    String getSubRecommendTitle();

    IBattleRivalTab getTab();

    void setGroupRivals(Map<Long, ? extends IGroupRivals> map);
}
