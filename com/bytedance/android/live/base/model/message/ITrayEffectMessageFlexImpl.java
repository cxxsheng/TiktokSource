package com.bytedance.android.live.base.model.message;

import X.C07WH;
import X.C2405541IzV;
import X.C2430809Xr;
import com.bytedance.android.live.base.model.message.ITrayEffectMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes50.dex */
public class ITrayEffectMessageFlexImpl extends FlexModelBase<ITrayEffectMessage> implements ITrayEffectMessage, C07WH {
    public LiveMessageDelegate __com_bytedance_android_live_base_model_message_ILiveMessageDelegate;
    public C2405541IzV __com_bytedance_android_live_base_model_message_ITrayEffectMessageDelegate;
    public ITrayEffectMessage.Background background;
    public NullableCachedModelProperty<ITrayEffectMessage.Background> backgroundDelegate;
    public ICommonMessageData common;
    public NullableCachedModelProperty<ICommonMessageData> commonDelegate;
    public CombinedText content;
    public NullableCachedModelProperty<CombinedText> contentDelegate;
    public ITrayEffectMessage.DynamicConfig dynamicConfig;
    public NullableCachedModelProperty<ITrayEffectMessage.DynamicConfig> dynamicConfigDelegate;
    public Map<String, String> eventParams;
    public C2430809Xr highlightAreaPriorityConfig;
    public NullableCachedModelProperty<C2430809Xr> highlightAreaPriorityConfigDelegate;
    public ITrayEffectMessage.PriorityConfig priorityConfig;
    public NullableCachedModelProperty<ITrayEffectMessage.PriorityConfig> priorityConfigDelegate;
    public String scene;
    public String subScene;

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public ITrayEffectMessage.Background getBackground() {
        return this.backgroundDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessage
    public ICommonMessageData getCommon() {
        return this.commonDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getConsumeTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getConsumeTime();
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public CombinedText getContent() {
        return this.contentDelegate.getValue();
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

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public ITrayEffectMessage.DynamicConfig getDynamicConfig() {
        return this.dynamicConfigDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final long getEnqueueDispatchTime() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getEnqueueDispatchTime();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getGeneralMessageType() {
        return this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.getGeneralMessageType();
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public C2430809Xr getHighlightAreaPriorityConfig() {
        return this.highlightAreaPriorityConfigDelegate.getValue();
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

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public ITrayEffectMessage.PriorityConfig getPriorityConfig() {
        return this.priorityConfigDelegate.getValue();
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

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setBackground(ITrayEffectMessage.Background background) {
        this.backgroundDelegate.setValue(background);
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

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setContent(CombinedText combinedText) {
        this.contentDelegate.setValue(combinedText);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeEndTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setDecodeEndTime(j);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeStartTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setDecodeStartTime(j);
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setDynamicConfig(ITrayEffectMessage.DynamicConfig dynamicConfig) {
        this.dynamicConfigDelegate.setValue(dynamicConfig);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setEnqueueDispatchTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setEnqueueDispatchTime(j);
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setGeneralMessageType(int i) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setGeneralMessageType(i);
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setHighlightAreaPriorityConfig(C2430809Xr c2430809Xr) {
        this.highlightAreaPriorityConfigDelegate.setValue(c2430809Xr);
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

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setPriorityConfig(ITrayEffectMessage.PriorityConfig priorityConfig) {
        this.priorityConfigDelegate.setValue(priorityConfig);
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

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessageDelegate
    public final long getShowTimestamp() {
        return this.__com_bytedance_android_live_base_model_message_ITrayEffectMessageDelegate.a;
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public Map<String, String> getEventParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ITrayEffectMessage.Companion.getClass();
        return (Map) dataNode.get(ITrayEffectMessage.Companion.LJII, linkedHashMap);
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public String getScene() {
        FlexDataNode dataNode = getDataNode();
        ITrayEffectMessage.Companion.getClass();
        return (String) dataNode.get(ITrayEffectMessage.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public String getSubScene() {
        FlexDataNode dataNode = getDataNode();
        ITrayEffectMessage.Companion.getClass();
        return (String) dataNode.get(ITrayEffectMessage.Companion.LIZJ, null);
    }

    public ITrayEffectMessageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITrayEffectMessage.class));
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        this.__com_bytedance_android_live_base_model_message_ITrayEffectMessageDelegate = new C2405541IzV();
        ITrayEffectMessage.Companion.getClass();
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LIZLLL, null);
        this.backgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJ, null);
        this.dynamicConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJFF, null);
        this.priorityConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJI, null);
        this.highlightAreaPriorityConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJIIIIZZ, null);
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJIIIZ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessageDelegate
    public final void setShowTimestamp(long j) {
        this.__com_bytedance_android_live_base_model_message_ITrayEffectMessageDelegate.a = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setEventParams(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        ITrayEffectMessage.Companion.getClass();
        dataNode.set(ITrayEffectMessage.Companion.LJII, map);
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setScene(String str) {
        FlexDataNode dataNode = getDataNode();
        ITrayEffectMessage.Companion.getClass();
        dataNode.set(ITrayEffectMessage.Companion.LIZIZ, str);
    }

    @Override // com.bytedance.android.live.base.model.message.ITrayEffectMessage
    public void setSubScene(String str) {
        FlexDataNode dataNode = getDataNode();
        ITrayEffectMessage.Companion.getClass();
        dataNode.set(ITrayEffectMessage.Companion.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITrayEffectMessageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        this.__com_bytedance_android_live_base_model_message_ITrayEffectMessageDelegate = new C2405541IzV();
        ITrayEffectMessage.Companion.getClass();
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LIZLLL, null);
        this.backgroundDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJ, null);
        this.dynamicConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJFF, null);
        this.priorityConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJI, null);
        this.highlightAreaPriorityConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJIIIIZZ, null);
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), ITrayEffectMessage.Companion.LJIIIZ, null);
        getDataNode().initWith(reader, ITrayEffectMessage.Companion.LJIIJ);
    }
}
