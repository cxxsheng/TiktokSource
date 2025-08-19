package com.bytedance.android.live.profit.privilege.model.touch;

import X.C260520A2t;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface TouchPositionMeta extends FlexModel<TouchPositionMeta> {
    public static final C260520A2t Companion = C260520A2t.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Long getDuration();

    List<FreqCtrlParams> getFreqCtrlParamsList();

    Long getId();

    Long getMetaId();

    int getPosition();

    Long getPriority();

    List<RefreshParams> getRefreshParamsList();

    Long getTemplate();

    void setDuration(Long l);

    void setFreqCtrlParamsList(List<? extends FreqCtrlParams> list);

    void setId(Long l);

    void setMetaId(Long l);

    void setPosition(int i);

    void setPriority(Long l);

    void setRefreshParamsList(List<? extends RefreshParams> list);

    void setTemplate(Long l);
}
