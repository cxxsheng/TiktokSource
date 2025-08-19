package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.IAudienceRecommendRoomResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAudienceRecommendRoomResponseFlexImpl extends FlexModelBase<IAudienceRecommendRoomResponse> implements IAudienceRecommendRoomResponse, C07WH {
    public LinkmicAudienceRecommendItem linkmicAudienceRecommendItem;
    public NullableCachedModelProperty<LinkmicAudienceRecommendItem> linkmicAudienceRecommendItemDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.IAudienceRecommendRoomResponse
    public LinkmicAudienceRecommendItem getLinkmicAudienceRecommendItem() {
        return this.linkmicAudienceRecommendItemDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IAudienceRecommendRoomResponse
    public void setLinkmicAudienceRecommendItem(LinkmicAudienceRecommendItem linkmicAudienceRecommendItem) {
        this.linkmicAudienceRecommendItemDelegate.setValue(linkmicAudienceRecommendItem);
    }

    public IAudienceRecommendRoomResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAudienceRecommendRoomResponse.class));
        IAudienceRecommendRoomResponse.Companion.getClass();
        this.linkmicAudienceRecommendItemDelegate = new NullableCachedModelProperty<>(getDataNode(), IAudienceRecommendRoomResponse.Companion.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAudienceRecommendRoomResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAudienceRecommendRoomResponse.Companion.getClass();
        this.linkmicAudienceRecommendItemDelegate = new NullableCachedModelProperty<>(getDataNode(), IAudienceRecommendRoomResponse.Companion.LIZIZ, null);
        getDataNode().initWith(reader, IAudienceRecommendRoomResponse.Companion.LIZJ);
    }
}
