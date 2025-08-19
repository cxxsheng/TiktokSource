package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class PrepareInviteResponseFlexImpl extends FlexModelBase<PrepareInviteResponse> implements PrepareInviteResponse, C07WH {
    public NoticeInfo noticeInfo;
    public NullableCachedModelProperty<NoticeInfo> noticeInfoDelegate;
    public boolean userInRoom;

    @Override // com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse
    public NoticeInfo getNoticeInfo() {
        return this.noticeInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse
    public void setNoticeInfo(NoticeInfo noticeInfo) {
        this.noticeInfoDelegate.setValue(noticeInfo);
    }

    public PrepareInviteResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PrepareInviteResponse.class));
        PrepareInviteResponse.Companion.getClass();
        this.noticeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), PrepareInviteResponse.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse
    public boolean getUserInRoom() {
        FlexDataNode dataNode = getDataNode();
        PrepareInviteResponse.Companion.getClass();
        return ((Boolean) dataNode.get(PrepareInviteResponse.Companion.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.PrepareInviteResponse
    public void setUserInRoom(boolean z) {
        FlexDataNode dataNode = getDataNode();
        PrepareInviteResponse.Companion.getClass();
        dataNode.set(PrepareInviteResponse.Companion.LIZIZ, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrepareInviteResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        PrepareInviteResponse.Companion.getClass();
        this.noticeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), PrepareInviteResponse.Companion.LIZJ, null);
        getDataNode().initWith(reader, PrepareInviteResponse.Companion.LIZLLL);
    }
}
