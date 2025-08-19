package com.bytedance.android.live.base.model.message;

import X.C07WH;
import com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes50.dex */
public class ITogetherLiveAnchorChangeMessageFlexImpl extends FlexModelBase<ITogetherLiveAnchorChangeMessage> implements ITogetherLiveAnchorChangeMessage, C07WH {
    public LiveMessageDelegate __com_bytedance_android_live_base_model_message_ILiveMessageDelegate;
    public String avatarTitle;
    public ICommonMessageData common;
    public NullableCachedModelProperty<ICommonMessageData> commonDelegate;
    public long entranceScene;
    public long liveTogetherStatus;
    public String schemaUrl;
    public List<IBaseUser> togetherAnchor;

    @Override // com.bytedance.android.live.base.model.message.ILiveMessage
    public ICommonMessageData getCommon() {
        return this.commonDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getConsumeTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getConsumeTime();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getDecodeEndTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getDecodeEndTime();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getDecodeStartTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getDecodeStartTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getDelayDispatchMs() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getDelayDispatchMs();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getEnqueueDispatchTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getEnqueueDispatchTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getGeneralMessageType() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getGeneralMessageType();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getHttpSendTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getHttpSendTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getIntType();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final Map<String, String> getMessageExtra() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageExtra();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getMessageFrom() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageFrom();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getMessageId() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageId();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final String getMessageMethod() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getMessageMethod();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getPriority() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getPriority();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final byte[] getRawPayload() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getRawPayload();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getReceiveTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getReceiveTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getRoomId() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getRoomId();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getTimestamp() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getTimestamp();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final String getWRDSKey() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getWRDSKey();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final String getWRDSSubKey() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getWRDSSubKey();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final long getWRDSVersion() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getWRDSVersion();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isFromFirstRequest() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isFromFirstRequest();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isGlobalMessage() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isGlobalMessage();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final boolean isTimeCostCanUse() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isTimeCostCanUse();
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final boolean isWRDSMessage() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.isWRDSMessage();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean needMonitor() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.needMonitor();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessage
    public void setCommon(ICommonMessageData iCommonMessageData) {
        this.commonDelegate.setValue(iCommonMessageData);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setCommonMessageData(ICommonMessageData iCommonMessageData) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setCommonMessageData(iCommonMessageData);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setConsumeTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setConsumeTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeEndTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setDecodeEndTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeStartTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setDecodeStartTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setEnqueueDispatchTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setEnqueueDispatchTime(j);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setGeneralMessageType(int i) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setGeneralMessageType(i);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setHttpSendTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setHttpSendTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsFromFirstRequest(boolean z) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setIsFromFirstRequest(z);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsInsert(boolean z) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setIsInsert(z);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setMessageExtra(Map<String, String> map) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setMessageExtra(map);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setMessageFrom(int i) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setMessageFrom(i);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setMessageMethod(String str) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setMessageMethod(str);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setRawPayload(byte[] bArr) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setRawPayload(bArr);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setReceiveTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setReceiveTime(j);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setTimestamp(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setTimestamp(j);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSMessage(boolean z) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setWRDSMessage(z);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSSubKey(String str) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setWRDSSubKey(str);
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSVersion(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setWRDSVersion(j);
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public String getAvatarTitle() {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        return (String) dataNode.get(ITogetherLiveAnchorChangeMessage.Companion.LJ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public long getEntranceScene() {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        return ((Long) dataNode.get(ITogetherLiveAnchorChangeMessage.Companion.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public long getLiveTogetherStatus() {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        return ((Long) dataNode.get(ITogetherLiveAnchorChangeMessage.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public String getSchemaUrl() {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        return (String) dataNode.get(ITogetherLiveAnchorChangeMessage.Companion.LJFF, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public List<IBaseUser> getTogetherAnchor() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        List<IBaseUser> list = (List) dataNode.get(ITogetherLiveAnchorChangeMessage.Companion.LIZLLL, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    public ITogetherLiveAnchorChangeMessageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITogetherLiveAnchorChangeMessage.class));
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), ITogetherLiveAnchorChangeMessage.Companion.LJI, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public void setAvatarTitle(String str) {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        dataNode.set(ITogetherLiveAnchorChangeMessage.Companion.LJ, str);
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public void setSchemaUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        dataNode.set(ITogetherLiveAnchorChangeMessage.Companion.LJFF, str);
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public void setEntranceScene(long j) {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        dataNode.set(ITogetherLiveAnchorChangeMessage.Companion.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public void setLiveTogetherStatus(long j) {
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        dataNode.set(ITogetherLiveAnchorChangeMessage.Companion.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.base.model.message.ITogetherLiveAnchorChangeMessage
    public void setTogetherAnchor(List<IBaseUser> list) {
        if (list == null) {
            list = null;
        }
        FlexDataNode dataNode = getDataNode();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        dataNode.set(ITogetherLiveAnchorChangeMessage.Companion.LIZLLL, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITogetherLiveAnchorChangeMessageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        ITogetherLiveAnchorChangeMessage.Companion.getClass();
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), ITogetherLiveAnchorChangeMessage.Companion.LJI, null);
        getDataNode().initWith(reader, ITogetherLiveAnchorChangeMessage.Companion.LJII);
    }
}
