package com.bytedance.android.live.profit.privilege.model.touch;

import X.C17U2;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface FreqCtrlParams extends FlexModel<FreqCtrlParams> {
    public static final C17U2 Companion = C17U2.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Long getCur();

    Long getDuration();

    String getKey();

    Long getLimit();

    int getStrategy();

    void setCur(Long l);

    void setDuration(Long l);

    void setKey(String str);

    void setLimit(Long l);

    void setStrategy(int i);
}
