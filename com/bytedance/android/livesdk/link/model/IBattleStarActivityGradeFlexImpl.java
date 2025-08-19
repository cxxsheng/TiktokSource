package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVC;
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
public class IBattleStarActivityGradeFlexImpl extends FlexModelBase<IBattleStarActivityGrade> implements IBattleStarActivityGrade, C07WH {
    public final String grade;
    public final IBattleStarActivityGradeMedal gradeMedal;
    public NullableCachedModelProperty<IBattleStarActivityGradeMedal> gradeMedalDelegate;
    public final long level;
    public final long starCount;
    public final long targetStarCount;

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGrade
    public IBattleStarActivityGradeMedal getGradeMedal() {
        return this.gradeMedalDelegate.getValue();
    }

    public IBattleStarActivityGradeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleStarActivityGrade.class));
        IBattleStarActivityGrade.Companion.getClass();
        this.gradeMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVC.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGrade
    public String getGrade() {
        FlexDataNode dataNode = getDataNode();
        IBattleStarActivityGrade.Companion.getClass();
        return (String) dataNode.get(C0AVC.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGrade
    public long getLevel() {
        FlexDataNode dataNode = getDataNode();
        IBattleStarActivityGrade.Companion.getClass();
        return ((Long) dataNode.get(C0AVC.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGrade
    public long getStarCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleStarActivityGrade.Companion.getClass();
        return ((Long) dataNode.get(C0AVC.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleStarActivityGrade
    public long getTargetStarCount() {
        FlexDataNode dataNode = getDataNode();
        IBattleStarActivityGrade.Companion.getClass();
        return ((Long) dataNode.get(C0AVC.LJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleStarActivityGradeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleStarActivityGrade.Companion.getClass();
        this.gradeMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVC.LJFF, null);
        getDataNode().initWith(reader, C0AVC.LJI);
    }
}
