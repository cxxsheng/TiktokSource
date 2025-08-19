package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C268380AWz;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IProfitGameStatusMessageExtensionImpl extends ModelExtensionBase<IProfitGameStatusMessageBridget, IProfitGameStatusMessage> implements IProfitGameStatusMessage, C07WH {
    public String anchorOpenId;
    public IBaseStreamUrl andStreamUrl;
    public NullableCachedModelProperty<IBaseStreamUrl> andStreamUrlDelegate;
    public String appId;
    public int bizEndReasonType;
    public int bizType;
    public long channelId;
    public String gameExtra;
    public Long gameId;
    public int gameStatus;
    public long gameType;
    public String initParam;
    public Long linkGameId;
    public String linkerExtra;
    public int pushStreamType;
    public String roomId;
    public boolean serverRtcStream;
    public IBaseStreamUrl streamUrl;
    public NullableCachedModelProperty<IBaseStreamUrl> streamUrlDelegate;
    public Map<String, String> trackInfo;

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public IBaseStreamUrl getAndStreamUrl() {
        return this.andStreamUrlDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage, com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public IBaseStreamUrl getStreamUrl() {
        return this.streamUrlDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setAndStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        this.andStreamUrlDelegate.setValue(iBaseStreamUrl);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage, com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setStreamUrl(IBaseStreamUrl iBaseStreamUrl) {
        this.streamUrlDelegate.setValue(iBaseStreamUrl);
    }

    public IProfitGameStatusMessageExtensionImpl() {
        this((IProfitGameStatusMessageBridget) ((FlexModel) C21248617yr.LIZLLL(IProfitGameStatusMessageBridget.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public String getAnchorOpenId() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (String) dataNode.get(C268380AWz.LJIIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public String getAppId() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (String) dataNode.get(C268380AWz.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public int getBizEndReasonType() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return ((Integer) dataNode.get(C268380AWz.LJIILJJIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public int getBizType() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return ((Integer) dataNode.get(C268380AWz.LJIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return ((Long) dataNode.get(C268380AWz.LJIIZILJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public String getGameExtra() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (String) dataNode.get(C268380AWz.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public Long getGameId() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (Long) dataNode.get(C268380AWz.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public int getGameStatus() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return ((Integer) dataNode.get(C268380AWz.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public long getGameType() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return ((Long) dataNode.get(C268380AWz.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public String getInitParam() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (String) dataNode.get(C268380AWz.LJIIJJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public Long getLinkGameId() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (Long) dataNode.get(C268380AWz.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public String getLinkerExtra() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (String) dataNode.get(C268380AWz.LJIILIIL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public int getPushStreamType() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return ((Integer) dataNode.get(C268380AWz.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public String getRoomId() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (String) dataNode.get(C268380AWz.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public boolean getServerRtcStream() {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return ((Boolean) dataNode.get(C268380AWz.LJIILL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public Map<String, String> getTrackInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        return (Map) dataNode.get(C268380AWz.LJIILLIIL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setAnchorOpenId(String str) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIIL, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setAppId(String str) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJFF, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setGameExtra(String str) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIIIIZZ, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setGameId(Long l) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJ, l);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setInitParam(String str) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIIJJI, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setLinkGameId(Long l) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJI, l);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setLinkerExtra(String str) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIILIIL, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setRoomId(String str) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setBizEndReasonType(int i) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIILJJIL, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setBizType(int i) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setChannelId(long j) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIIZILJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setGameStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setGameType(long j) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIIJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setPushStreamType(int i) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIIIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setServerRtcStream(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIILL, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.link.model.IProfitGameStatusMessage
    public void setTrackInfo(Map<String, String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IProfitGameStatusMessage.Companion.getClass();
        dataNode.set(C268380AWz.LJIILLIIL, value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IProfitGameStatusMessageExtensionImpl(IProfitGameStatusMessageBridget flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IProfitGameStatusMessage.Companion.getClass();
        this.streamUrlDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C268380AWz.LIZLLL, null);
        this.andStreamUrlDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C268380AWz.LJII, null);
    }
}
