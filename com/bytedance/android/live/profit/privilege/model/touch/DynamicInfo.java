package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21207017s9;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface DynamicInfo extends FlexModel<DynamicInfo> {
    public static final C21207017s9 Companion = C21207017s9.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Long getDurationMs();

    Long getShowAfterTimeMs();

    List<RichText> getText();

    void setDurationMs(Long l);

    void setShowAfterTimeMs(Long l);

    void setText(List<? extends RichText> list);
}
