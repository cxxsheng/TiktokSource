package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2584609xp;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPkActivePushFlexImpl extends FlexModelBase<IPkActivePush> implements IPkActivePush, C07WH {
    public final String battleAttachedInfo;
    public final String matchReason;
    public final IPkActivePushMatcher matcher;
    public NullableCachedModelProperty<IPkActivePushMatcher> matcherDelegate;
    public final String signExtra;
    public final IVoteSetting voteSetting;
    public CachedModelProperty<IVoteSetting> voteSettingDelegate;
    public final long waitSeconds;

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePush
    public IPkActivePushMatcher getMatcher() {
        return this.matcherDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePush
    public IVoteSetting getVoteSetting() {
        return this.voteSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePush
    public String getBattleAttachedInfo() {
        FlexDataNode dataNode = getDataNode();
        IPkActivePush.Companion.getClass();
        return (String) dataNode.get(C2584609xp.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePush
    public String getMatchReason() {
        FlexDataNode dataNode = getDataNode();
        IPkActivePush.Companion.getClass();
        return (String) dataNode.get(C2584609xp.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePush
    public String getSignExtra() {
        FlexDataNode dataNode = getDataNode();
        IPkActivePush.Companion.getClass();
        return (String) dataNode.get(C2584609xp.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePush
    public long getWaitSeconds() {
        FlexDataNode dataNode = getDataNode();
        IPkActivePush.Companion.getClass();
        return ((Long) dataNode.get(C2584609xp.LIZLLL, 0L)).longValue();
    }

    public IPkActivePushFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkActivePush.class));
        IPkActivePush.Companion.getClass();
        this.matcherDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584609xp.LIZIZ, null);
        this.voteSettingDelegate = new CachedModelProperty<>(getDataNode(), C2584609xp.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkActivePushFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPkActivePush.Companion.getClass();
        this.matcherDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584609xp.LIZIZ, null);
        this.voteSettingDelegate = new CachedModelProperty<>(getDataNode(), C2584609xp.LJFF, null);
        getDataNode().initWith(reader, C2584609xp.LJII);
    }
}
