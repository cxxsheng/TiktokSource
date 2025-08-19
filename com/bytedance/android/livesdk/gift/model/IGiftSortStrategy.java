package com.bytedance.android.livesdk.gift.model;

import X.C2504609kv;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IGiftSortStrategy extends FlexModel<IGiftSortStrategy> {
    public static final C2504609kv Companion = C2504609kv.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<Long> getEffectedGiftIds();

    long getEndTime();

    Map<String, String> getEventTrack();

    String getExtra();

    List<Long> getGiftIds();

    String getScene();

    long getStartTime();

    int getStrategyType();

    List<Long> getTagIds();

    int getUpdateType();

    void setEndTime(long j);

    void setEventTrack(Map<String, String> map);

    void setExtra(String str);

    void setGiftIds(List<Long> list);

    void setScene(String str);

    void setStartTime(long j);
}
