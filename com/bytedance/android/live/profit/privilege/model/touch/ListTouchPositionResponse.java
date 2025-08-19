package com.bytedance.android.live.profit.privilege.model.touch;

import X.C262960ACd;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ListTouchPositionResponse extends FlexModel<ListTouchPositionResponse> {
    public static final C262960ACd Companion = C262960ACd.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Map<Long, TouchPositions> getTouchPositionMap();

    List<TouchPosition> getTouchPositions();

    String getTouchPositionsStr();

    void setTouchPositionMap(Map<Long, ? extends TouchPositions> map);

    void setTouchPositions(List<? extends TouchPosition> list);

    void setTouchPositionsStr(String str);
}
