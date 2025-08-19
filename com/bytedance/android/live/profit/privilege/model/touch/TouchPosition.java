package com.bytedance.android.live.profit.privilege.model.touch;

import X.C262940ACb;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface TouchPosition extends FlexModel<TouchPosition> {
    public static final C262940ACb Companion = C262940ACb.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Map<String, String> getBizExtra();

    TouchPositionDetail getDetail();

    TouchPositionMeta getMeta();

    void setBizExtra(Map<String, String> map);

    void setDetail(TouchPositionDetail touchPositionDetail);

    void setMeta(TouchPositionMeta touchPositionMeta);
}
