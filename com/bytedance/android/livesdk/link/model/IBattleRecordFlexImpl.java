package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268290AWq;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleRecordFlexImpl extends FlexModelBase<IBattleRecord> implements IBattleRecord, C07WH {
    public final long allCount;
    public final String battleAttachedInfo;
    public final String battleId;
    public final int battleResultType;
    public final long battleStartTime;
    public final IBattleUserInfo battleUserInfo;
    public NullableCachedModelProperty<IBattleUserInfo> battleUserInfoDelegate;
    public final long channelId;
    public final String channleIdStr;
    public final IFeedBackInfo feedbackInfo;
    public NullableCachedModelProperty<IFeedBackInfo> feedbackInfoDelegate;
    public final int followType;
    public final int increaseOrDecreaseInvite;
    public final boolean inviteRejectPermanent;
    public final Boolean inviteRejectTemporary;
    public final long loseCount;
    public final long matchType;
    public final long ownHistoricRoomId;
    public final int playMode;
    public final IRoom rivalLivingRoom;
    public NullableCachedModelProperty<IRoom> rivalLivingRoomDelegate;
    public final long rivalLivingRoomId;
    public final String rivalSecUserId;
    public final IBattleRecordsSeasonInfo seasonInfo;
    public NullableCachedModelProperty<IBattleRecordsSeasonInfo> seasonInfoDelegate;
    public final String signExtra;
    public final long winCount;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public IBattleUserInfo getBattleUserInfo() {
        return this.battleUserInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public IFeedBackInfo getFeedbackInfo() {
        return this.feedbackInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public IRoom getRivalLivingRoom() {
        return this.rivalLivingRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public IBattleRecordsSeasonInfo getSeasonInfo() {
        return this.seasonInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getAllCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LJIILIIL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return (String) dataNode.get(C268290AWq.LJIILLIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public String getBattleId() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return (String) dataNode.get(C268290AWq.LJIIZILJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public int getBattleResultType() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Integer) dataNode.get(C268290AWq.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getBattleStartTime() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getChannelId() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public String getChannleIdStr() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return (String) dataNode.get(C268290AWq.LJIJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public int getFollowType() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Integer) dataNode.get(C268290AWq.LJIIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public int getIncreaseOrDecreaseInvite() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Integer) dataNode.get(C268290AWq.LJIIJJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public boolean getInviteRejectPermanent() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Boolean) dataNode.get(C268290AWq.LJIIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public Boolean getInviteRejectTemporary() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return (Boolean) dataNode.get(C268290AWq.LJIJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getLoseCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LJIILL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LJII, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getOwnHistoricRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public int getPlayMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Integer) dataNode.get(C268290AWq.LJIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getRivalLivingRoomId() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public String getRivalSecUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return (String) dataNode.get(C268290AWq.LJJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return (String) dataNode.get(C268290AWq.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRecord
    public long getWinCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleRecord.Companion.getClass();
        return ((Long) dataNode.get(C268290AWq.LJIILJJIL, 0L)).longValue();
    }

    public IBattleRecordFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRecord.class));
        IBattleRecord.Companion.getClass();
        this.battleUserInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LIZIZ, null);
        this.rivalLivingRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LJIIIIZZ, null);
        this.feedbackInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LJIJJ, null);
        this.seasonInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LJIJJLI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRecordFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRecord.Companion.getClass();
        this.battleUserInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LIZIZ, null);
        this.rivalLivingRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LJIIIIZZ, null);
        this.feedbackInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LJIJJ, null);
        this.seasonInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268290AWq.LJIJJLI, null);
        getDataNode().initWith(reader, C268290AWq.LJJI);
    }
}
