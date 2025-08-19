package com.bytedance.android.livesdk.chatroom.vs_base.base.api;

import X.C07WH;
import X.C21248617yr;
import X.C2517309my;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public class ReplayInfoApi_IMainEpisodeInfoResponseDataExtensionImpl extends ModelExtensionBase<ReplayInfoApi.IEpisodeInfoResponseData, ReplayInfoApi.IMainEpisodeInfoResponseData> implements ReplayInfoApi.IMainEpisodeInfoResponseData, C07WH {
    public Long longVideoId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayInfoApi_IMainEpisodeInfoResponseDataExtensionImpl(ReplayInfoApi.IEpisodeInfoResponseData flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    public ReplayInfoApi_IMainEpisodeInfoResponseDataExtensionImpl() {
        this((ReplayInfoApi.IEpisodeInfoResponseData) ((FlexModel) C21248617yr.LIZLLL(ReplayInfoApi.IEpisodeInfoResponseData.class)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi.IMainEpisodeInfoResponseData
    public Long getLongVideoId() {
        FlexDataNode dataNode = getDataNode();
        ReplayInfoApi.IMainEpisodeInfoResponseData.Companion.getClass();
        return (Long) dataNode.get(C2517309my.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi.IMainEpisodeInfoResponseData
    public void setLongVideoId(Long l) {
        FlexDataNode dataNode = getDataNode();
        ReplayInfoApi.IMainEpisodeInfoResponseData.Companion.getClass();
        dataNode.set(C2517309my.LIZIZ, l);
    }
}
