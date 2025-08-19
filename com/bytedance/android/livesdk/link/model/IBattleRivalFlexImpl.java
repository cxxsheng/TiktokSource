package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWQ;
import X.C21248617yr;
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
public class IBattleRivalFlexImpl extends FlexModelBase<IBattleRival> implements IBattleRival, C07WH {
    public final IBattleStarActivityGradeMedal activityMedal;
    public NullableCachedModelProperty<IBattleStarActivityGradeMedal> activityMedalDelegate;
    public final IBattleActivityUser activityUser;
    public NullableCachedModelProperty<IBattleActivityUser> activityUserDelegate;
    public final String battleAttachedInfo;
    public final List<IBattleRivalTag> battleRivalTagList;
    public final String canReserve;
    public final IBattleRivalInviteButton inviteButton;
    public NullableCachedModelProperty<IBattleRivalInviteButton> inviteButtonDelegate;
    public final String linkText;
    public final List<IRoom> participantRooms;
    public final String pkStageDesc;
    public final IImageModel pkStageMedal;
    public NullableCachedModelProperty<IImageModel> pkStageMedalDelegate;
    public IBattleRivalRankSeasonInfo rankSeasonInfo;
    public NullableCachedModelProperty<IBattleRivalRankSeasonInfo> rankSeasonInfoDelegate;
    public final String recommendInfo;
    public String reserveDesc;
    public final IRivalExtraInfo rivalExtraInfo;
    public NullableCachedModelProperty<IRivalExtraInfo> rivalExtraInfoDelegate;
    public final IRoom room;
    public CachedModelProperty<IRoom> roomDelegate;
    public final int roomScene;
    public final String roomStatusDesc;
    public final List<IBattleRivalTag> semiFriendTags;
    public final int serverInviteType;
    public final long status;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public IBattleStarActivityGradeMedal getActivityMedal() {
        return this.activityMedalDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public IBattleActivityUser getActivityUser() {
        return this.activityUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public IBattleRivalInviteButton getInviteButton() {
        return this.inviteButtonDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public IImageModel getPkStageMedal() {
        return this.pkStageMedalDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public IBattleRivalRankSeasonInfo getRankSeasonInfo() {
        return this.rankSeasonInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public IRivalExtraInfo getRivalExtraInfo() {
        return this.rivalExtraInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public IRoom getRoom() {
        return this.roomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public void setRankSeasonInfo(IBattleRivalRankSeasonInfo iBattleRivalRankSeasonInfo) {
        this.rankSeasonInfoDelegate.setValue(iBattleRivalRankSeasonInfo);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (String) dataNode.get(C0AWQ.LJIILIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public List<IBattleRivalTag> getBattleRivalTagList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (List) dataNode.get(C0AWQ.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public String getCanReserve() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (String) dataNode.get(C0AWQ.LJIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public String getLinkText() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (String) dataNode.get(C0AWQ.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public List<IRoom> getParticipantRooms() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (List) dataNode.get(C0AWQ.LJIIIIZZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public String getPkStageDesc() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (String) dataNode.get(C0AWQ.LJIILL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public String getRecommendInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (String) dataNode.get(C0AWQ.LJIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public String getReserveDesc() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (String) dataNode.get(C0AWQ.LJIJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public int getRoomScene() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return ((Integer) dataNode.get(C0AWQ.LJIIIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public String getRoomStatusDesc() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (String) dataNode.get(C0AWQ.LJIILLIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public List<IBattleRivalTag> getSemiFriendTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return (List) dataNode.get(C0AWQ.LJIIZILJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public int getServerInviteType() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return ((Integer) dataNode.get(C0AWQ.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public long getStatus() {
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        return ((Long) dataNode.get(C0AWQ.LJIIJ, 0L)).longValue();
    }

    public IBattleRivalFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRival.class));
        IBattleRival.Companion.getClass();
        this.roomDelegate = new CachedModelProperty<>(getDataNode(), C0AWQ.LIZIZ, (FlexModel) C21248617yr.LIZLLL(IRoom.class));
        this.rivalExtraInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LIZJ, null);
        this.inviteButtonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJ, null);
        this.activityMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJFF, null);
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJI, null);
        this.pkStageMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJIILJJIL, null);
        this.rankSeasonInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJIJJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRival
    public void setReserveDesc(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleRival.Companion.getClass();
        dataNode.set(C0AWQ.LJIJI, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRivalFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRival.Companion.getClass();
        this.roomDelegate = new CachedModelProperty<>(getDataNode(), C0AWQ.LIZIZ, (FlexModel) C21248617yr.LIZLLL(IRoom.class));
        this.rivalExtraInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LIZJ, null);
        this.inviteButtonDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJ, null);
        this.activityMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJFF, null);
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJI, null);
        this.pkStageMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJIILJJIL, null);
        this.rankSeasonInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWQ.LJIJJ, null);
        getDataNode().initWith(reader, C0AWQ.LJIJJLI);
    }
}
