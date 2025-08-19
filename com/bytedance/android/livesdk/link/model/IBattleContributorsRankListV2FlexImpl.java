package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2528009oh;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleContributorsRankListV2FlexImpl extends FlexModelBase<IBattleContributorsRankListV2> implements IBattleContributorsRankListV2, C07WH {
    public final IBattleDataSetting battleSetting;
    public NullableCachedModelProperty<IBattleDataSetting> battleSettingDelegate;
    public final ITeamTask teamTask;
    public NullableCachedModelProperty<ITeamTask> teamTaskDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleContributorsRankListV2
    public IBattleDataSetting getBattleSetting() {
        return this.battleSettingDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleContributorsRankListV2
    public ITeamTask getTeamTask() {
        return this.teamTaskDelegate.getValue();
    }

    public IBattleContributorsRankListV2FlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleContributorsRankListV2.class));
        IBattleContributorsRankListV2.Companion.getClass();
        this.teamTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528009oh.LIZIZ, null);
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528009oh.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleContributorsRankListV2FlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleContributorsRankListV2.Companion.getClass();
        this.teamTaskDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528009oh.LIZIZ, null);
        this.battleSettingDelegate = new NullableCachedModelProperty<>(getDataNode(), C2528009oh.LIZJ, null);
        getDataNode().initWith(reader, C2528009oh.LIZLLL);
    }
}
