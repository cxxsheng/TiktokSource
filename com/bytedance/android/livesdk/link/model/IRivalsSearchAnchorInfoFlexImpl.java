package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C268140AWb;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRivalsSearchAnchorInfoFlexImpl extends FlexModelBase<IRivalsSearchAnchorInfo> implements IRivalsSearchAnchorInfo, C07WH {
    public final IBattleActivityUser activityUser;
    public NullableCachedModelProperty<IBattleActivityUser> activityUserDelegate;
    public final IImageModel avatarThumb;
    public NullableCachedModelProperty<IImageModel> avatarThumbDelegate;
    public final String battleAttachedInfo;
    public final String customVerify;
    public final String displayId;
    public final long fansNum;
    public final int followType;
    public final long gender;
    public final long linkStatus;
    public final String linkText;
    public final String nickName;
    public final IRivalExtraInfo rivalExtraInfo;
    public NullableCachedModelProperty<IRivalExtraInfo> rivalExtraInfoDelegate;
    public final IRoom room;
    public CachedModelProperty<IRoom> roomDelegate;
    public final long roomId;
    public final String roomStatusDesc;
    public final String secUid;
    public final long shortId;
    public final String signExtra;
    public final String statusReason;
    public final List<IBattleRivalTag> tags;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public IBattleActivityUser getActivityUser() {
        return this.activityUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public IImageModel getAvatarThumb() {
        return this.avatarThumbDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public IRivalExtraInfo getRivalExtraInfo() {
        return this.rivalExtraInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public IRoom getRoom() {
        return this.roomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJIJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getCustomVerify() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getDisplayId() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public long getFansNum() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return ((Long) dataNode.get(C268140AWb.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public int getFollowType() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return ((Integer) dataNode.get(C268140AWb.LJIILJJIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public long getGender() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return ((Long) dataNode.get(C268140AWb.LJIIZILJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public long getLinkStatus() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return ((Long) dataNode.get(C268140AWb.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getLinkText() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getNickName() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public long getRoomId() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return ((Long) dataNode.get(C268140AWb.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getRoomStatusDesc() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJIJJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getSecUid() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public long getShortId() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return ((Long) dataNode.get(C268140AWb.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJIILL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getStatusReason() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (String) dataNode.get(C268140AWb.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public List<IBattleRivalTag> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        return (List) dataNode.get(C268140AWb.LJIIJJI, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IRivalsSearchAnchorInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C268140AWb.LJIJJLI, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    public IRivalsSearchAnchorInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRivalsSearchAnchorInfo.class));
        IRivalsSearchAnchorInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C268140AWb.LIZLLL, null);
        this.roomDelegate = new CachedModelProperty<>(getDataNode(), C268140AWb.LJIIL, (FlexModel) C21248617yr.LIZLLL(IRoom.class));
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C268140AWb.LJIILIIL, null);
        this.rivalExtraInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268140AWb.LJIILLIIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRivalsSearchAnchorInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRivalsSearchAnchorInfo.Companion.getClass();
        this.avatarThumbDelegate = new NullableCachedModelProperty<>(getDataNode(), C268140AWb.LIZLLL, null);
        this.roomDelegate = new CachedModelProperty<>(getDataNode(), C268140AWb.LJIIL, (FlexModel) C21248617yr.LIZLLL(IRoom.class));
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C268140AWb.LJIILIIL, null);
        this.rivalExtraInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268140AWb.LJIILLIIL, null);
        getDataNode().initWith(reader, C268140AWb.LJIL);
    }
}
