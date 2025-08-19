package com.bytedance.android.livesdk.chatroom.model;

import X.C07WH;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IUserInfoInLinkmicFlexImpl extends FlexModelBase<IUserInfoInLinkmic> implements IUserInfoInLinkmic, C07WH {
    public String addFanTicketStr;
    public Long addFollowersCount;
    public Long contributorCount;
    public List<? extends IBaseUser> contributors;
    public Long firstSendGiftContributorCount;
    public Long linkDuration;
    public Long scoreMoreThan;
    public String textInfo;

    public IUserInfoInLinkmicFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IUserInfoInLinkmic.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public String getAddFanTicketStr() {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (String) dataNode.get(IUserInfoInLinkmic.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public Long getAddFollowersCount() {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (Long) dataNode.get(IUserInfoInLinkmic.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public Long getContributorCount() {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (Long) dataNode.get(IUserInfoInLinkmic.Companion.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public List<IBaseUser> getContributors() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (List) dataNode.get(IUserInfoInLinkmic.Companion.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public Long getFirstSendGiftContributorCount() {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (Long) dataNode.get(IUserInfoInLinkmic.Companion.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public Long getLinkDuration() {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (Long) dataNode.get(IUserInfoInLinkmic.Companion.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public Long getScoreMoreThan() {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (Long) dataNode.get(IUserInfoInLinkmic.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public String getTextInfo() {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        return (String) dataNode.get(IUserInfoInLinkmic.Companion.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setAddFanTicketStr(String str) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setAddFollowersCount(Long l) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LIZIZ, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setContributorCount(Long l) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LJ, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setContributors(List<? extends IBaseUser> list) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LJFF, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setFirstSendGiftContributorCount(Long l) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LJIIIIZZ, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setLinkDuration(Long l) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LJI, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setScoreMoreThan(Long l) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LIZLLL, l);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic
    public void setTextInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.set(IUserInfoInLinkmic.Companion.LJII, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IUserInfoInLinkmicFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IUserInfoInLinkmic.Companion.getClass();
        dataNode.initWith(reader, IUserInfoInLinkmic.Companion.LJIIIZ);
    }
}
