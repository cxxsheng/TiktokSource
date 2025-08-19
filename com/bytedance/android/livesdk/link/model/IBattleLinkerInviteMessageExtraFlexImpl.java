package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWW;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleLinkerInviteMessageExtraFlexImpl extends FlexModelBase<IBattleLinkerInviteMessageExtra> implements IBattleLinkerInviteMessageExtra, C07WH {
    public final String activityName;
    public final IBattleActivityUser activityUser;
    public NullableCachedModelProperty<IBattleActivityUser> activityUserDelegate;
    public final IBattleConfigSetting battleConfigSetting;
    public NullableCachedModelProperty<IBattleConfigSetting> battleConfigSettingDelegate;
    public final List<String> cannotPkAnchorUidList;
    public final long duration;
    public final IInviterRivalExtra extra;
    public NullableCachedModelProperty<IInviterRivalExtra> extraDelegate;
    public final long invitePanelStyle;
    public final IRoom inviteRoom;
    public NullableCachedModelProperty<IRoom> inviteRoomDelegate;
    public final Integer inviteStatus;
    public final long inviteType;
    public final List<String> inviterFollowIds;
    public ILinkMicBizExtra linkMicBizExtra;
    public NullableCachedModelProperty<ILinkMicBizExtra> linkMicBizExtraDelegate;
    public final List<IBattleRivalTag> matchTags;
    public final long matchType;
    public final int pkCheckState;
    public final IBattleInviteRankSeasonInfo rankSeasonInfo;
    public CachedModelProperty<IBattleInviteRankSeasonInfo> rankSeasonInfoDelegate;
    public final String recommendReason;
    public final long scene;
    public final List<IBattleRivalTag> semiFriendTags;
    public final int switchPlayMode;
    public final List<IBattleRivalTag> tagList;
    public final String theme;
    public final String tips;
    public final IVoteSetting voteSetting;
    public NullableCachedModelProperty<IVoteSetting> voteSettingDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public IBattleActivityUser getActivityUser() {
        return this.activityUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public IBattleConfigSetting getBattleConfigSetting() {
        return this.battleConfigSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public IInviterRivalExtra getExtra() {
        return this.extraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public IRoom getInviteRoom() {
        return this.inviteRoomDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public ILinkMicBizExtra getLinkMicBizExtra() {
        return this.linkMicBizExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public IBattleInviteRankSeasonInfo getRankSeasonInfo() {
        return this.rankSeasonInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public IVoteSetting getVoteSetting() {
        return this.voteSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public void setLinkMicBizExtra(ILinkMicBizExtra iLinkMicBizExtra) {
        this.linkMicBizExtraDelegate.setValue(iLinkMicBizExtra);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public String getActivityName() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (String) dataNode.get(C0AWW.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return ((Long) dataNode.get(C0AWW.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public long getInvitePanelStyle() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return ((Long) dataNode.get(C0AWW.LJIJJLI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public Integer getInviteStatus() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (Integer) dataNode.get(C0AWW.LJIIZILJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public long getInviteType() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return ((Long) dataNode.get(C0AWW.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public List<IBattleRivalTag> getMatchTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (List) dataNode.get(C0AWW.LJIJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public long getMatchType() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return ((Long) dataNode.get(C0AWW.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public int getPkCheckState() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return ((Integer) dataNode.get(C0AWW.LJIILIIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public String getRecommendReason() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (String) dataNode.get(C0AWW.LJIIJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public long getScene() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return ((Long) dataNode.get(C0AWW.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public List<IBattleRivalTag> getSemiFriendTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (List) dataNode.get(C0AWW.LJIJJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public int getSwitchPlayMode() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return ((Integer) dataNode.get(C0AWW.LJIILJJIL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public List<IBattleRivalTag> getTagList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (List) dataNode.get(C0AWW.LJIIIIZZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public String getTheme() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (String) dataNode.get(C0AWW.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public String getTips() {
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        return (String) dataNode.get(C0AWW.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public List<String> getCannotPkAnchorUidList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        List list = (List) dataNode.get(C0AWW.LJJ, arrayList);
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().toString());
        }
        return arrayList2;
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra
    public List<String> getInviterFollowIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        List list = (List) dataNode.get(C0AWW.LJJI, arrayList);
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().toString());
        }
        return arrayList2;
    }

    public IBattleLinkerInviteMessageExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleLinkerInviteMessageExtra.class));
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        this.extraDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJII, null);
        this.inviteRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIIIZ, null);
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIIL, null);
        this.voteSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIILL, null);
        this.battleConfigSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIILLIIL, null);
        this.linkMicBizExtraDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIJI, null);
        this.rankSeasonInfoDelegate = new CachedModelProperty<>(getDataNode(), C0AWW.LJIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleLinkerInviteMessageExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleLinkerInviteMessageExtra.Companion.getClass();
        this.extraDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJII, null);
        this.inviteRoomDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIIIZ, null);
        this.activityUserDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIIL, null);
        this.voteSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIILL, null);
        this.battleConfigSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIILLIIL, null);
        this.linkMicBizExtraDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWW.LJIJI, null);
        this.rankSeasonInfoDelegate = new CachedModelProperty<>(getDataNode(), C0AWW.LJIL, null);
        getDataNode().initWith(reader, C0AWW.LJJIFFI);
    }
}
