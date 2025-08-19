package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2566809ux;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.MCUContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SwitchSceneResponse extends FlexModelBase<ISwitchSceneResponse> implements ISwitchSceneResponse {

    @SerializedName("chorus_cdn_info")
    public C2566809ux chorusCDNInfo;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("function_type")
    public String functionType2;

    @SerializedName("linked_users")
    public List<IAnchorLinkUserBridge> linkedUsers;

    @SerializedName("linker_content_map")
    public Map<Long, IRoomLinkerContentBridge> linkerContentMap;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("max_mc_num")
    public int maxMcNum;
    public MCUContent mcuContent;

    @SerializedName("multi_live_core_info")
    public IMultiLiveCoreInfoBridge multiLiveCoreInfo;

    @SerializedName("multi_rtc_info")
    public IMultiRtcInfoBridge multiRtcInfo;

    @SerializedName("play_modes")
    public List<Integer> playModes;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName("Scene")
    public int scene;

    @SerializedName("total_apply")
    public long totalApply;

    @SerializedName("total_linked")
    public long totalLinked;

    @SerializedName("ui_layout")
    public int uiLayout;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public ClientUIInfo getClientUiInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public String getFunctionType2() {
        return this.functionType2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public List<IAnchorLinkUserBridge> getLinkedUsers() {
        return this.linkedUsers;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public Map<Long, IRoomLinkerContentBridge> getLinkerContentMap() {
        return this.linkerContentMap;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public int getMaxMcNum() {
        return this.maxMcNum;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public IMCUContent getMcuContent() {
        return this.mcuContent;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public IMultiLiveCoreInfoBridge getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public IMultiRtcInfoBridge getMultiRtcInfo() {
        return this.multiRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public List<Integer> getPlayModes() {
        return this.playModes;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public int getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public long getTotalApply() {
        return this.totalApply;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public long getTotalLinked() {
        return this.totalLinked;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public int getUiLayout() {
        return this.uiLayout;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public long getVersion() {
        return this.version;
    }

    public SwitchSceneResponse() {
        super(ISwitchSceneResponse.class);
        this.maxMcNum = 1;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchSceneResponse{scene=");
        sb.append(this.scene);
        sb.append(", uiLayout=");
        sb.append(this.uiLayout);
        sb.append(", playModes=");
        sb.append(this.playModes);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setClientUiInfo(ClientUIInfo clientUIInfo) {
        this.clientUIInfo = clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setFunctionType2(String str) {
        this.functionType2 = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setLinkerContentMap(Map<Long, IRoomLinkerContentBridge> map) {
        this.linkerContentMap = map;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setLiveCoreExtInfo(String str) {
        this.liveCoreExtInfo = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setMaxMcNum(int i) {
        this.maxMcNum = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setMultiLiveCoreInfo(IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge) {
        this.multiLiveCoreInfo = iMultiLiveCoreInfoBridge;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setMultiRtcInfo(IMultiRtcInfoBridge iMultiRtcInfoBridge) {
        this.multiRtcInfo = iMultiRtcInfoBridge;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setPlayModes(List<Integer> list) {
        this.playModes = list;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setRtcExtInfo(String str) {
        this.rtcExtInfo = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setScene(int i) {
        this.scene = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setTotalApply(long j) {
        this.totalApply = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setTotalLinked(long j) {
        this.totalLinked = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setUiLayout(int i) {
        this.uiLayout = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setVersion(long j) {
        this.version = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setLinkUsers(List<IAnchorLinkUserBridge> list) {
        this.linkedUsers = KotlinTypeUtilsKt.LIZ(list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setLinkedUsers(List<IAnchorLinkUserBridge> list) {
        this.linkedUsers = KotlinTypeUtilsKt.LIZ(list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse
    public void setMcuContent(IMCUContent iMCUContent) {
        this.mcuContent = (MCUContent) iMCUContent;
    }
}
