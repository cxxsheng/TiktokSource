package com.bytedance.android.live.pkaudience.api;

import X.C060X;
import X.C0CLP;
import X.C0COI;
import X.C317110COk;
import X.InterfaceC316240CLb;
import X.InterfaceC317180COr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerBattleConnectContent;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class PkAudienceLinkOutServiceDummy implements IPkAudienceLinkOutService {
    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void addPkGuestListener(C0COI listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void apply(int i, int i2, String fromSource, int i3) {
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void cancelApply() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public C060X createRevPkAudienceControlWidget(InterfaceC316240CLb interfaceC316240CLb, int i) {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public C0CLP createRevRtcData() {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void disconnect(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void finishInteract(String reqFrom) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public List<String> getAllOwnGuestUidList() {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public String getGuestAnchorLinkMicId() {
        return "";
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public Object getGuestLinkViewNew() {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public Client getGuestRtcClient() {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public Object getLiveVideoClientFactory() {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public C317110COk getPkAudienceLogData() {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public String getPkGuestLynxData() {
        return "";
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public InterfaceC317180COr getPkLinkUserInfoCenter() {
        return null;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public String getSelfAnchorLinkMicId() {
        return "";
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean handleInteractClick() {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void hideInteractDialog() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void invite(long j, String uid, String str, int i, long j2) {
        Intrinsics.checkNotNullParameter(uid, "uid");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isInSelfAnchorLink() {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isLinkAudience() {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isMuteRemoteAudio(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isNotSelfGuestByIId(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isNotSelfGuestByUid(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isRealHasAudienceBeforePk() {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isRtcEngineOn() {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isSelfGuestByIId(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isSelfGuestByUid(String str) {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public boolean isUserInInteractAudience(boolean z, IBaseUser iBaseUser) {
        return false;
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void kickOut(String uid, String str, String reqFrom) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void kickOutAllGuest() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void markSwitchToMulti(boolean z) {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void onFirstRemoteVideoSend() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void onPKInteractBizEnd() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void onPKInteractBizStart() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void permit(ILinkPlayerInfoBridge user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void registerPkGuestLynxDataObserver(Observer<String> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void resetLinkData() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void setLinkerContentMap(ILinkerBattleConnectContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void setRevGuestManagerData(C0CLP revRtcData, Object obj) {
        Intrinsics.checkNotNullParameter(revRtcData, "revRtcData");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void showInviteAndPermitDialog() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void switchAudioByClient(boolean z, List<IAnchorLinkUserBridge> data, long j, Map<Long, ? extends IRoomLinkerContentBridge> map) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void tryLoadPkAudienceWidget() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void tryUnLoadPkAudienceWidget() {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void unLoadOtherWidget(int i) {
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public void unRegisterPkGuestLynxDataObserver(Observer<String> newObserver) {
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
    }

    public PkAudienceLinkOutServiceDummy() {
        ServiceManager.registerService(IPkAudienceLinkOutService.class, this);
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public List<ILinkPlayerInfoBridge> getSelfOnlineUserList(boolean z) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.bytedance.android.live.pkaudience.api.IPkAudienceLinkOutService
    public Disposable registerOnlineListChange(Function1<? super List<? extends ILinkPlayerInfoBridge>, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        return Disposables.INSTANCE.fromAction(AFLambdaS302S0000000_6.get$arr$(193));
    }
}
