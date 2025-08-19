package com.bytedance.android.livesdk.link.model.bridge;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multianchor.model.IListUserExtraBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ICityEffect;
import com.bytedance.android.livesdkapi.depend.model.live.linker.IMatchEffect;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface IAnchorLinkUserBridge extends FlexModel<IAnchorLinkUserBridge> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAnchorAuthRole();

    int getApplyType();

    IBaseUser getBaseUser();

    ICityEffect getCityEffect();

    /* synthetic */ IListUserContentBridge getContent();

    /* synthetic */ String getExtra();

    String getInteractId();

    Long getKSongUid();

    /* synthetic */ long getLinkMicId();

    /* synthetic */ String getLinkMicIdStr();

    /* synthetic */ String getLinkMicUniqueIdStr();

    /* synthetic */ int getLinkType();

    IListUserExtraBridge getListUserExtra();

    IMatchEffect getMatchEffect();

    /* synthetic */ long getMcStatus();

    IMicPosTagInfo getMicPosTagInfo();

    /* synthetic */ long getModifyTime();

    int getPkRole();

    /* synthetic */ int getRoleType();

    boolean getShowCityEffect();

    /* synthetic */ int getSilenceStatus();

    /* synthetic */ int getStatus();

    /* synthetic */ IBaseUser getUser();

    /* synthetic */ int getUserPosition();

    /* synthetic */ long isBackground();

    boolean isJoinUser();

    void setApplyType(int i);

    /* synthetic */ void setBackground(long j);

    void setCityEffect(ICityEffect iCityEffect);

    /* synthetic */ void setContent(IListUserContentBridge iListUserContentBridge);

    /* synthetic */ void setExtra(String str);

    void setJoinUser(boolean z);

    void setKSongUid(Long l);

    /* synthetic */ void setLinkMicIdStr(String str);

    /* synthetic */ void setLinkMicUniqueIdStr(String str);

    /* synthetic */ void setLinkType(int i);

    void setListUserExtra(IListUserExtraBridge iListUserExtraBridge);

    void setMatchEffect(IMatchEffect iMatchEffect);

    /* synthetic */ void setMcStatus(long j);

    void setMicPosTagInfo(IMicPosTagInfo iMicPosTagInfo);

    /* synthetic */ void setModifyTime(long j);

    /* synthetic */ void setRoleType(int i);

    void setShowCityEffect(boolean z);

    /* synthetic */ void setSilenceStatus(int i);

    /* synthetic */ void setStatus(int i);

    /* synthetic */ void setUser(IBaseUser iBaseUser);

    /* synthetic */ void setUserPosition(int i);

    String toSimpleString();

    /* loaded from: classes51.dex */
    public static final class DefaultImpls {
        public static IBaseUser getBaseUser(IAnchorLinkUserBridge iAnchorLinkUserBridge) {
            return iAnchorLinkUserBridge.getUser();
        }
    }
}
