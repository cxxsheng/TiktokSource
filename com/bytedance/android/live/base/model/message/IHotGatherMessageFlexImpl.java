package com.bytedance.android.live.base.model.message;

import X.C07WH;
import X.C2430809Xr;
import com.bytedance.android.live.base.model.message.IHotGatherMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes50.dex */
public class IHotGatherMessageFlexImpl extends FlexModelBase<IHotGatherMessage> implements IHotGatherMessage, C07WH {
    public LiveMessageDelegate __com_bytedance_android_live_base_model_message_ILiveMessageDelegate;
    public long chatContentType;
    public ICommonMessageData common;
    public NullableCachedModelProperty<ICommonMessageData> commonDelegate;
    public String content;
    public long duration;
    public Map<String, String> extra;
    public C2430809Xr highlightAreaPriorityConfig;
    public NullableCachedModelProperty<C2430809Xr> highlightAreaPriorityConfigDelegate;
    public List<String> hotList;
    public List<Long> num;
    public IText rtfContent;
    public NullableCachedModelProperty<IText> rtfContentDelegate;
    public long sequenceId;
    public List<Long> showDuration;
    public String title;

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

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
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

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public IText getRtfContent() {
        return this.rtfContentDelegate.getValue();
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

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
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

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public final void setRawPayload(byte[] bArr) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setRawPayload(bArr);
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setReceiveTime(long j) {
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate.setReceiveTime(j);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setRtfContent(IText iText) {
        this.rtfContentDelegate.setValue(iText);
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

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public long getChatContentType() {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return ((Long) dataNode.get(IHotGatherMessage.Companion.LJIIIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public String getContent() {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return (String) dataNode.get(IHotGatherMessage.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return ((Long) dataNode.get(IHotGatherMessage.Companion.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return (Map) dataNode.get(IHotGatherMessage.Companion.LJIIJ, linkedHashMap);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public List<String> getHotList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return (List) dataNode.get(IHotGatherMessage.Companion.LJII, arrayList);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public List<Long> getNum() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return (List) dataNode.get(IHotGatherMessage.Companion.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public long getSequenceId() {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return ((Long) dataNode.get(IHotGatherMessage.Companion.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public List<Long> getShowDuration() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return (List) dataNode.get(IHotGatherMessage.Companion.LJFF, arrayList);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        return (String) dataNode.get(IHotGatherMessage.Companion.LIZIZ, null);
    }

    public IHotGatherMessageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IHotGatherMessage.class));
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        IHotGatherMessage.Companion.getClass();
        this.rtfContentDelegate = new NullableCachedModelProperty<>(getDataNode(), IHotGatherMessage.Companion.LJIIIIZZ, null);
        this.highlightAreaPriorityConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), IHotGatherMessage.Companion.LJIIJJI, null);
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), IHotGatherMessage.Companion.LJIIL, null);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setContent(String str) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LIZJ, str);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setExtra(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LJIIJ, map);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setHotList(List<String> list) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LJII, list);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setNum(List<Long> list) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LIZLLL, list);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setShowDuration(List<Long> list) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LJFF, list);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setTitle(String str) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LIZIZ, str);
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setChatContentType(long j) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LJIIIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.base.model.message.IHotGatherMessage
    public void setSequenceId(long j) {
        FlexDataNode dataNode = getDataNode();
        IHotGatherMessage.Companion.getClass();
        dataNode.set(IHotGatherMessage.Companion.LJI, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IHotGatherMessageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.__com_bytedance_android_live_base_model_message_ILiveMessageDelegate = new LiveMessageDelegate();
        IHotGatherMessage.Companion.getClass();
        this.rtfContentDelegate = new NullableCachedModelProperty<>(getDataNode(), IHotGatherMessage.Companion.LJIIIIZZ, null);
        this.highlightAreaPriorityConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), IHotGatherMessage.Companion.LJIIJJI, null);
        this.commonDelegate = new NullableCachedModelProperty<>(getDataNode(), IHotGatherMessage.Companion.LJIIL, null);
        getDataNode().initWith(reader, IHotGatherMessage.Companion.LJIILIIL);
    }
}
