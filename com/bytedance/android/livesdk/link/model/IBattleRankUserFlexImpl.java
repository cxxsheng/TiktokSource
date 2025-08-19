package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV1;
import com.bytedance.android.live.base.model.user.IBaseUser;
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
public class IBattleRankUserFlexImpl extends FlexModelBase<IBattleRankUser> implements IBattleRankUser, C07WH {
    public final long gradeBuffScore;
    public final long rank;
    public final long score;
    public final IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRankUser
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    public IBattleRankUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRankUser.class));
        IBattleRankUser.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AV1.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRankUser
    public long getGradeBuffScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleRankUser.Companion.getClass();
        return ((Long) dataNode.get(C0AV1.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRankUser
    public long getRank() {
        FlexDataNode dataNode = getDataNode();
        IBattleRankUser.Companion.getClass();
        return ((Long) dataNode.get(C0AV1.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRankUser
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        IBattleRankUser.Companion.getClass();
        return ((Long) dataNode.get(C0AV1.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRankUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRankUser.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AV1.LIZIZ, null);
        getDataNode().initWith(reader, C0AV1.LJFF);
    }
}
