package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAudienceLeaveInfoResponseFlexImpl extends FlexModelBase<IAudienceLeaveInfoResponse> implements IAudienceLeaveInfoResponse, C07WH {
    public LinkmicAudienceRecommendItem linkmicAudienceRecommendItem;
    public NullableCachedModelProperty<LinkmicAudienceRecommendItem> linkmicAudienceRecommendItemDelegate;
    public IUserInfoInLinkmic userInfoInLinkmic;
    public NullableCachedModelProperty<IUserInfoInLinkmic> userInfoInLinkmicDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse
    public LinkmicAudienceRecommendItem getLinkmicAudienceRecommendItem() {
        return this.linkmicAudienceRecommendItemDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse
    public IUserInfoInLinkmic getUserInfoInLinkmic() {
        return this.userInfoInLinkmicDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse
    public void setLinkmicAudienceRecommendItem(LinkmicAudienceRecommendItem linkmicAudienceRecommendItem) {
        this.linkmicAudienceRecommendItemDelegate.setValue(linkmicAudienceRecommendItem);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse
    public void setUserInfoInLinkmic(IUserInfoInLinkmic iUserInfoInLinkmic) {
        this.userInfoInLinkmicDelegate.setValue(iUserInfoInLinkmic);
    }

    public IAudienceLeaveInfoResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAudienceLeaveInfoResponse.class));
        IAudienceLeaveInfoResponse.Companion.getClass();
        this.userInfoInLinkmicDelegate = new NullableCachedModelProperty<>(getDataNode(), IAudienceLeaveInfoResponse.Companion.LIZIZ, null);
        this.linkmicAudienceRecommendItemDelegate = new NullableCachedModelProperty<>(getDataNode(), IAudienceLeaveInfoResponse.Companion.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAudienceLeaveInfoResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAudienceLeaveInfoResponse.Companion.getClass();
        this.userInfoInLinkmicDelegate = new NullableCachedModelProperty<>(getDataNode(), IAudienceLeaveInfoResponse.Companion.LIZIZ, null);
        this.linkmicAudienceRecommendItemDelegate = new NullableCachedModelProperty<>(getDataNode(), IAudienceLeaveInfoResponse.Companion.LIZJ, null);
        getDataNode().initWith(reader, IAudienceLeaveInfoResponse.Companion.LIZLLL);
    }
}
