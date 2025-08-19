package com.bytedance.android.live.liveinteract.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.liveinteract.multianchor.model.IMicDress;
import com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IListUserLinkMicAudienceContentExtensionImpl extends ModelExtensionBase<IListUserLinkMicAudienceContentBridge, IListUserLinkMicAudienceContent> implements IListUserLinkMicAudienceContent, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IListUserLinkMicAudienceContentExtensionImpl(IListUserLinkMicAudienceContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final int getAiGuestType() {
        return getFlexInstance().getAiGuestType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getAppId() {
        return getFlexInstance().getAppId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getChorusGuestStatus() {
        return getFlexInstance().getChorusGuestStatus();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getClientVersion() {
        return getFlexInstance().getClientVersion();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getCurrentTime() {
        return getFlexInstance().getCurrentTime();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final String getDevicePlatform() {
        return getFlexInstance().getDevicePlatform();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getExpectLeaveTime() {
        return getFlexInstance().getExpectLeaveTime();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getFanTicket() {
        return getFlexInstance().getFanTicket();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final String getFanTicketFuzzyStr() {
        return getFlexInstance().getFanTicketFuzzyStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final String getFanTicketRealStr() {
        return getFlexInstance().getFanTicketRealStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getJoinChannelTime() {
        return getFlexInstance().getJoinChannelTime();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final Linkmic2DAvatar getLinkmic2DAvatar() {
        return getFlexInstance().getLinkmic2DAvatar();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final int getListUserRole() {
        return getFlexInstance().getListUserRole();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final IMicDress getMicDress() {
        return getFlexInstance().getMicDress();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getOriginLinkType() {
        return getFlexInstance().getOriginLinkType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getPaidCount() {
        return getFlexInstance().getPaidCount();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final List<String> getRankUserIds() {
        return getFlexInstance().getRankUserIds();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getSelfDisciplineDurationTime() {
        return getFlexInstance().getSelfDisciplineDurationTime();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getSelfDisciplineStartTime() {
        return getFlexInstance().getSelfDisciplineStartTime();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final long getSelfDisciplineTargetDuration() {
        return getFlexInstance().getSelfDisciplineTargetDuration();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final int getThemedCompetitionRole() {
        return getFlexInstance().getThemedCompetitionRole();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final boolean isAnonymous() {
        return getFlexInstance().isAnonymous();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final boolean isEnlarged() {
        return getFlexInstance().isEnlarged();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final boolean isHost() {
        return getFlexInstance().isHost();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setAiGuestType(int i) {
        getFlexInstance().setAiGuestType(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setAppId(long j) {
        getFlexInstance().setAppId(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setChorusGuestStatus(long j) {
        getFlexInstance().setChorusGuestStatus(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setClientVersion(long j) {
        getFlexInstance().setClientVersion(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setCurrentTime(long j) {
        getFlexInstance().setCurrentTime(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setDevicePlatform(String str) {
        getFlexInstance().setDevicePlatform(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setExpectLeaveTime(long j) {
        getFlexInstance().setExpectLeaveTime(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setFanTicket(long j) {
        getFlexInstance().setFanTicket(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setFanTicketFuzzyStr(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setFanTicketFuzzyStr(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setFanTicketRealStr(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setFanTicketRealStr(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setHost(boolean z) {
        getFlexInstance().setHost(z);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setJoinChannelTime(long j) {
        getFlexInstance().setJoinChannelTime(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setLinkmic2DAvatar(Linkmic2DAvatar linkmic2DAvatar) {
        getFlexInstance().setLinkmic2DAvatar(linkmic2DAvatar);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setListUserRole(int i) {
        getFlexInstance().setListUserRole(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setMicDress(IMicDress value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getFlexInstance().setMicDress(value);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setOriginLinkType(long j) {
        getFlexInstance().setOriginLinkType(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setSelfDisciplineDurationTime(long j) {
        getFlexInstance().setSelfDisciplineDurationTime(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setSelfDisciplineTargetDuration(long j) {
        getFlexInstance().setSelfDisciplineTargetDuration(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IListUserLinkMicAudienceContentBridge
    public final void setThemedCompetitionRole(int i) {
        getFlexInstance().setThemedCompetitionRole(i);
    }

    public IListUserLinkMicAudienceContentExtensionImpl() {
        this((IListUserLinkMicAudienceContentBridge) ((FlexModel) C21248617yr.LIZLLL(IListUserLinkMicAudienceContentBridge.class)));
    }
}
