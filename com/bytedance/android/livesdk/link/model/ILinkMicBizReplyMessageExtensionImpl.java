package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2504409kt;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkMicBizReplyMessageExtensionImpl extends ModelExtensionBase<ILinkMicBizReplyMessageBridge, ILinkMicBizReplyMessage> implements ILinkMicBizReplyMessage, C07WH {
    public Integer bizType;
    public int inviteType;
    public ILinkMicBizExtra linkMicBizExtra;
    public NullableCachedModelProperty<ILinkMicBizExtra> linkMicBizExtraDelegate;
    public String rejectPrompts;
    public Integer repCode;

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public ILinkMicBizExtra getLinkMicBizExtra() {
        return this.linkMicBizExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage, com.bytedance.android.livesdk.link.model.bridge.ILinkMicBizReplyMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public void setLinkMicBizExtra(ILinkMicBizExtra iLinkMicBizExtra) {
        this.linkMicBizExtraDelegate.setValue(iLinkMicBizExtra);
    }

    public ILinkMicBizReplyMessageExtensionImpl() {
        this((ILinkMicBizReplyMessageBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkMicBizReplyMessageBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public Integer getBizType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        return (Integer) dataNode.get(C2504409kt.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public int getInviteType() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        return ((Integer) dataNode.get(C2504409kt.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public String getRejectPrompts() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        return (String) dataNode.get(C2504409kt.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public Integer getRepCode() {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        return (Integer) dataNode.get(C2504409kt.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public void setBizType(Integer num) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        dataNode.set(C2504409kt.LIZJ, num);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public void setRejectPrompts(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        dataNode.set(C2504409kt.LJFF, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public void setRepCode(Integer num) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        dataNode.set(C2504409kt.LIZLLL, num);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkMicBizReplyMessageExtensionImpl(ILinkMicBizReplyMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkMicBizReplyMessage.Companion.getClass();
        this.linkMicBizExtraDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2504409kt.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage
    public void setInviteType(int i) {
        FlexDataNode dataNode = getDataNode();
        ILinkMicBizReplyMessage.Companion.getClass();
        dataNode.set(C2504409kt.LIZIZ, Integer.valueOf(i));
    }
}
