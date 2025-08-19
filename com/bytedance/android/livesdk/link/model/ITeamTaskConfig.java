package com.bytedance.android.livesdk.link.model;

import X.C262370A9w;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ITeamTaskConfig extends FlexModel<ITeamTaskConfig> {
    public static final C262370A9w Companion = C262370A9w.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getRewardBuffMultiple();

    int getRewardType();

    List<Long> getStageRewardBuffMultiple();

    int getTargetType();

    int getTaskType();

    Map<Long, ITeamTaskPeriodConfig> getTeamTaskPeriodConfig();

    int getWorkType();
}
