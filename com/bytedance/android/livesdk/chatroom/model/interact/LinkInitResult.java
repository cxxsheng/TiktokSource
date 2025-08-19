package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C2435009Zh;
import X.C2566809ux;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

@ProtoMessage("webcast.api.linkmic_audience.InitResponse.ResponseData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkInitResult extends FlexModelBase<ILinkInitResult> implements ILinkInitResult {

    @SerializedName("access_key")
    public String accessToken;

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("app_sign")
    public String appSign;

    @SerializedName("chorus_accompaniment_info")
    public C2435009Zh chorusAccompanimentInfo;

    @SerializedName("chorus_cdn_info")
    public C2566809ux chorusCDNInfo;

    @SerializedName("client_ui_info")
    public ClientUIInfo clientUIInfo;

    @SerializedName("function_type")
    public String functionType2;

    @SerializedName("is_first_init")
    public boolean isFirstInit;
    public boolean isFlexibleTeamFight;

    @SerializedName("support_update_link_type")
    public boolean isSupportVideo;
    public boolean isTeamFightShowing;

    @SerializedName("linkmic_id")
    public int linkMicId;

    @SerializedName("linkmic_id_str")
    public String linkMicIdStr;

    @SerializedName("linker_session_id")
    public String linkerSessionId;

    @SerializedName("live_core_ext_info")
    public String liveCoreExtInfo;

    @SerializedName("multi_live_core_info")
    public MultiLiveCoreInfo multiLiveCoreInfo;

    @SerializedName("multi_rtc_info")
    public MultiRtcInfo multiRtcInfo;

    @SerializedName("play_modes")
    public List<Integer> playModes;

    @IgnoreProtoFieldCheck
    @SerializedName("rival_linkmic_id")
    public long rivalLinkmicId;

    @IgnoreProtoFieldCheck
    @SerializedName("rival_linkmic_id_str")
    public String rivalLinkmicIdStr;

    @SerializedName("rtc_ext_info")
    public String rtcExtInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    public int scene;

    @SerializedName("sub_rtc_ext_info")
    public String subRoomToken;

    @SerializedName("ui_layout")
    public int uiLayout;

    @SerializedName("vendor")
    public int vendor;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getAccessToken() {
        return this.accessToken;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getAppId() {
        return this.appId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getAppSign() {
        return this.appSign;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public C2566809ux getChorusCDNInfo() {
        return this.chorusCDNInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public ClientUIInfo getClientUIInfo() {
        return this.clientUIInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getFunctionType2() {
        return this.functionType2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public int getLinkMicId() {
        return this.linkMicId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getLinkMicIdStr() {
        return this.linkMicIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getLinkerSessionId() {
        return this.linkerSessionId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getLiveCoreExtInfo() {
        return this.liveCoreExtInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public MultiLiveCoreInfo getMultiLiveCoreInfo() {
        return this.multiLiveCoreInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public MultiRtcInfo getMultiRtcInfo() {
        return this.multiRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public List<Integer> getPlayModes() {
        return this.playModes;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public long getRivalLinkmicId() {
        return this.rivalLinkmicId;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getRivalLinkmicIdStr() {
        return this.rivalLinkmicIdStr;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getRtcExtInfo() {
        return this.rtcExtInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public int getScene() {
        return this.scene;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public String getSubRoomToken() {
        return this.subRoomToken;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public int getUiLayout() {
        return this.uiLayout;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public int getVendor() {
        return this.vendor;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public boolean isFirstInit() {
        return this.isFirstInit;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public boolean isFlexibleTeamFight() {
        return this.isFlexibleTeamFight;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public boolean isSupportVideo() {
        return this.isSupportVideo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public boolean isTeamFightShowing() {
        return this.isTeamFightShowing;
    }

    public LinkInitResult() {
        super(ILinkInitResult.class);
        this.rtcExtInfo = "";
        this.liveCoreExtInfo = "";
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkInitResult{ scene=");
        sb.append(this.scene);
        sb.append(", uiLayout=");
        sb.append(this.uiLayout);
        sb.append(", playModes=");
        sb.append(this.playModes);
        sb.append(", isSupportVideo=");
        sb.append(this.isSupportVideo);
        sb.append(", liveCoreExtInfo='");
        sb.append(this.liveCoreExtInfo);
        sb.append('\'');
        sb.append(", isFirstInit=");
        sb.append(this.isFirstInit);
        sb.append(", multiRtcInfo=");
        Object obj = this.multiRtcInfo;
        Object obj2 = "null";
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", multiLiveCoreInfo=");
        MultiLiveCoreInfo multiLiveCoreInfo = this.multiLiveCoreInfo;
        if (multiLiveCoreInfo != null) {
            obj2 = multiLiveCoreInfo;
        }
        sb.append(obj2);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setAppId(String str) {
        this.appId = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setAppSign(String str) {
        this.appSign = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setChorusCDNInfo(C2566809ux c2566809ux) {
        this.chorusCDNInfo = c2566809ux;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setFirstInit(boolean z) {
        this.isFirstInit = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setFlexibleTeamFight(boolean z) {
        this.isFlexibleTeamFight = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setFunctionType2(String str) {
        this.functionType2 = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setLinkMicId(int i) {
        this.linkMicId = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setLinkMicIdStr(String str) {
        this.linkMicIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setLiveCoreExtInfo(String str) {
        this.liveCoreExtInfo = str;
    }

    public void setMultiLiveCoreInfo(MultiLiveCoreInfo multiLiveCoreInfo) {
        this.multiLiveCoreInfo = multiLiveCoreInfo;
    }

    public void setMultiRtcInfo(MultiRtcInfo multiRtcInfo) {
        this.multiRtcInfo = multiRtcInfo;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setPlayModes(List<Integer> list) {
        this.playModes = list;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setRivalLinkmicId(long j) {
        this.rivalLinkmicId = j;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setRivalLinkmicIdStr(String str) {
        this.rivalLinkmicIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setRtcExtInfo(String str) {
        this.rtcExtInfo = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setScene(int i) {
        this.scene = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setSubRtcExtInfo(String str) {
        this.subRoomToken = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setSupportVideo(boolean z) {
        this.isSupportVideo = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setTeamFightShowing(boolean z) {
        this.isTeamFightShowing = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setUiLayout(int i) {
        this.uiLayout = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setVendor(int i) {
        this.vendor = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setMultiLiveCoreInfo(IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge) {
        this.multiLiveCoreInfo = (MultiLiveCoreInfo) ModelXCastToKt.getFlexOriginInstance(iMultiLiveCoreInfoBridge);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult
    public void setMultiRtcInfo(IMultiRtcInfoBridge iMultiRtcInfoBridge) {
        this.multiRtcInfo = (MultiRtcInfo) ModelXCastToKt.getFlexOriginInstance(iMultiRtcInfoBridge);
    }
}
