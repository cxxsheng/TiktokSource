package com.bytedance.android.livesdk.chatroom.model;

import X.C17V1;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILuckyBoxBonus extends FlexModel<ILuckyBoxBonus> {
    public static final C17V1 Companion = C17V1.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBoxIdStr();

    IConsumedGift getConsumedGift();

    Integer getOpenType();

    void setBoxIdStr(String str);

    void setConsumedGift(IConsumedGift iConsumedGift);

    void setOpenType(Integer num);
}
