package com.bytedance.android.livesdk.gift.model;

import X.C264950AJu;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface SubscribeGiftPackInfo extends FlexModel<SubscribeGiftPackInfo> {
    public static final C264950AJu Companion = C264950AJu.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getEntranceSchemeUrl();

    String getEntranceSchemeUrlQueryParams();

    int getLeftScores();

    long getOfflineTimeSecond();

    long getRelatedGiftId();

    void setEntranceSchemeUrl(String str);

    void setEntranceSchemeUrlQueryParams(String str);

    void setLeftScores(int i);

    void setOfflineTimeSecond(long j);

    void setRelatedGiftId(long j);
}
