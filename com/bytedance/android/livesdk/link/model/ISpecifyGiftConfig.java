package com.bytedance.android.livesdk.link.model;

import X.C0AW5;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ISpecifyGiftConfig extends FlexModel<ISpecifyGiftConfig> {
    public static final C0AW5 Companion = C0AW5.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<Long> getGiftIds();

    Map<Long, ISpecifyGiftDetail> getGiftMap();

    String getSetUid();

    void setGiftIds(List<Long> list);

    void setGiftMap(Map<Long, ? extends ISpecifyGiftDetail> map);

    void setSetUid(String str);
}
