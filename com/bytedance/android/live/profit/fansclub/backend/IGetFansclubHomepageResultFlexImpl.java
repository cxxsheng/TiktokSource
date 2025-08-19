package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IGetFansclubHomepageResultFlexImpl extends FlexModelBase<IGetFansclubHomepageResult> implements IGetFansclubHomepageResult, C07WH {
    public final IFansclubInfoHomePage clubInfo;
    public NullableCachedModelProperty<IFansclubInfoHomePage> clubInfoDelegate;
    public final Map<String, String> extra;
    public final IGroupLiveInfo groupLiveInfo;
    public NullableCachedModelProperty<IGroupLiveInfo> groupLiveInfoDelegate;
    public final IGuardInfo guardInfo;
    public NullableCachedModelProperty<IGuardInfo> guardInfoDelegate;
    public final Boolean isGroupLive;
    public final IFansclubParticipateIncentive participateIncentive;
    public NullableCachedModelProperty<IFansclubParticipateIncentive> participateIncentiveDelegate;
    public final IUserFansclubInfoHomePage userInfo;
    public NullableCachedModelProperty<IUserFansclubInfoHomePage> userInfoDelegate;

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult
    public IFansclubInfoHomePage getClubInfo() {
        return this.clubInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult
    public IGroupLiveInfo getGroupLiveInfo() {
        return this.groupLiveInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult
    public IGuardInfo getGuardInfo() {
        return this.guardInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult
    public IFansclubParticipateIncentive getParticipateIncentive() {
        return this.participateIncentiveDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult
    public IUserFansclubInfoHomePage getUserInfo() {
        return this.userInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGetFansclubHomepageResult.Companion.getClass();
        return (Map) dataNode.get(IGetFansclubHomepageResult.Companion.LJ, linkedHashMap);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IGetFansclubHomepageResult
    public Boolean isGroupLive() {
        FlexDataNode dataNode = getDataNode();
        IGetFansclubHomepageResult.Companion.getClass();
        return (Boolean) dataNode.get(IGetFansclubHomepageResult.Companion.LJI, null);
    }

    public IGetFansclubHomepageResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGetFansclubHomepageResult.class));
        IGetFansclubHomepageResult.Companion.getClass();
        this.clubInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LIZIZ, null);
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LIZJ, null);
        this.participateIncentiveDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LIZLLL, null);
        this.guardInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LJFF, null);
        this.groupLiveInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LJII, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGetFansclubHomepageResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGetFansclubHomepageResult.Companion.getClass();
        this.clubInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LIZIZ, null);
        this.userInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LIZJ, null);
        this.participateIncentiveDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LIZLLL, null);
        this.guardInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LJFF, null);
        this.groupLiveInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), IGetFansclubHomepageResult.Companion.LJII, null);
        getDataNode().initWith(reader, IGetFansclubHomepageResult.Companion.LJIIIIZZ);
    }
}
