package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.IListUserContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public class IAnchorLinkUserExtensionImpl extends ModelExtensionBase<IAnchorLinkUserBridge, IAnchorLinkUser> implements IAnchorLinkUser, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkUserExtensionImpl(IAnchorLinkUserBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getAnchorAuthRole() {
        return getFlexInstance().getAnchorAuthRole();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getApplyType() {
        return getFlexInstance().getApplyType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final IBaseUser getBaseUser() {
        return getFlexInstance().getBaseUser();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final ICityEffect getCityEffect() {
        return getFlexInstance().getCityEffect();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final IListUserContentBridge getContent() {
        return getFlexInstance().getContent();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final String getExtra() {
        return getFlexInstance().getExtra();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final String getInteractId() {
        return getFlexInstance().getInteractId();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final Long getKSongUid() {
        return getFlexInstance().getKSongUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final long getLinkMicId() {
        return getFlexInstance().getLinkMicId();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final String getLinkMicIdStr() {
        return getFlexInstance().getLinkMicIdStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final String getLinkMicUniqueIdStr() {
        return getFlexInstance().getLinkMicUniqueIdStr();
    }

    @Override // com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getLinkType() {
        return getFlexInstance().getLinkType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final IListUserExtraBridge getListUserExtra() {
        return getFlexInstance().getListUserExtra();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final IMatchEffect getMatchEffect() {
        return getFlexInstance().getMatchEffect();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final long getMcStatus() {
        return getFlexInstance().getMcStatus();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final IMicPosTagInfo getMicPosTagInfo() {
        return getFlexInstance().getMicPosTagInfo();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final long getModifyTime() {
        return getFlexInstance().getModifyTime();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getPkRole() {
        return getFlexInstance().getPkRole();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getRoleType() {
        return getFlexInstance().getRoleType();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final boolean getShowCityEffect() {
        return getFlexInstance().getShowCityEffect();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getSilenceStatus() {
        return getFlexInstance().getSilenceStatus();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getStatus() {
        return getFlexInstance().getStatus();
    }

    @Override // com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final IBaseUser getUser() {
        return getFlexInstance().getUser();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final int getUserPosition() {
        return getFlexInstance().getUserPosition();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final long isBackground() {
        return getFlexInstance().isBackground();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final boolean isJoinUser() {
        return getFlexInstance().isJoinUser();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setApplyType(int i) {
        getFlexInstance().setApplyType(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setBackground(long j) {
        getFlexInstance().setBackground(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setCityEffect(ICityEffect iCityEffect) {
        getFlexInstance().setCityEffect(iCityEffect);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setContent(IListUserContentBridge iListUserContentBridge) {
        getFlexInstance().setContent(iListUserContentBridge);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setExtra(String str) {
        getFlexInstance().setExtra(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setJoinUser(boolean z) {
        getFlexInstance().setJoinUser(z);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setKSongUid(Long l) {
        getFlexInstance().setKSongUid(l);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setLinkMicIdStr(String str) {
        getFlexInstance().setLinkMicIdStr(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setLinkMicUniqueIdStr(String str) {
        getFlexInstance().setLinkMicUniqueIdStr(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setLinkType(int i) {
        getFlexInstance().setLinkType(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setListUserExtra(IListUserExtraBridge iListUserExtraBridge) {
        getFlexInstance().setListUserExtra(iListUserExtraBridge);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setMatchEffect(IMatchEffect iMatchEffect) {
        getFlexInstance().setMatchEffect(iMatchEffect);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setMcStatus(long j) {
        getFlexInstance().setMcStatus(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setMicPosTagInfo(IMicPosTagInfo iMicPosTagInfo) {
        getFlexInstance().setMicPosTagInfo(iMicPosTagInfo);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setModifyTime(long j) {
        getFlexInstance().setModifyTime(j);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setRoleType(int i) {
        getFlexInstance().setRoleType(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setShowCityEffect(boolean z) {
        getFlexInstance().setShowCityEffect(z);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setSilenceStatus(int i) {
        getFlexInstance().setSilenceStatus(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setStatus(int i) {
        getFlexInstance().setStatus(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setUser(IBaseUser iBaseUser) {
        getFlexInstance().setUser(iBaseUser);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUser, com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final void setUserPosition(int i) {
        getFlexInstance().setUserPosition(i);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge
    public final String toSimpleString() {
        return getFlexInstance().toSimpleString();
    }

    public IAnchorLinkUserExtensionImpl() {
        this((IAnchorLinkUserBridge) ((FlexModel) C21248617yr.LIZLLL(IAnchorLinkUserBridge.class)));
    }
}
