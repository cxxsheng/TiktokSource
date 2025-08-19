package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21208117sK;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ProgressBar extends FlexModel<ProgressBar> {
    public static final C21208117sK Companion = C21208117sK.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getColor();

    String getCurrentvalue();

    Long getProgressRate();

    String getTargetvalue();

    void setColor(String str);

    void setCurrentvalue(String str);

    void setProgressRate(Long l);

    void setTargetvalue(String str);
}
