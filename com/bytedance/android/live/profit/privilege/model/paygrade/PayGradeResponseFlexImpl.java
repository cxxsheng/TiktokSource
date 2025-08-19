package com.bytedance.android.live.profit.privilege.model.paygrade;

import X.C07WH;
import X.C21208217sL;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IGradeBuffInfo;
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
public class PayGradeResponseFlexImpl extends FlexModelBase<PayGradeResponse> implements PayGradeResponse, C07WH {
    public final IGradeBuffInfo buffInfo;
    public NullableCachedModelProperty<IGradeBuffInfo> buffInfoDelegate;
    public final int describeType;
    public final Map<String, String> extra;
    public final String gradeDescribe;
    public final boolean gradeDescribeShining;
    public final long level;
    public final IImageModel newImIconWithLevel;
    public NullableCachedModelProperty<IImageModel> newImIconWithLevelDelegate;
    public final IImageModel newLiveIcon;
    public NullableCachedModelProperty<IImageModel> newLiveIconDelegate;
    public final long score;
    public final long thisGradeMaxDiamond;
    public final long thisGradeMinDiamond;

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public IGradeBuffInfo getBuffInfo() {
        return this.buffInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public IImageModel getNewImIconWithLevel() {
        return this.newImIconWithLevelDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public IImageModel getNewLiveIcon() {
        return this.newLiveIconDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public int getDescribeType() {
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return ((Integer) dataNode.get(C21208217sL.LJIIJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return (Map) dataNode.get(C21208217sL.LJIIJJI, linkedHashMap);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public String getGradeDescribe() {
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return (String) dataNode.get(C21208217sL.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public boolean getGradeDescribeShining() {
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C21208217sL.LJIIIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public long getLevel() {
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return ((Long) dataNode.get(C21208217sL.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public long getScore() {
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return ((Long) dataNode.get(C21208217sL.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public long getThisGradeMaxDiamond() {
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return ((Long) dataNode.get(C21208217sL.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse
    public long getThisGradeMinDiamond() {
        FlexDataNode dataNode = getDataNode();
        PayGradeResponse.Companion.getClass();
        return ((Long) dataNode.get(C21208217sL.LIZLLL, 0L)).longValue();
    }

    public PayGradeResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PayGradeResponse.class));
        PayGradeResponse.Companion.getClass();
        this.newImIconWithLevelDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208217sL.LJI, null);
        this.newLiveIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208217sL.LJII, null);
        this.buffInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208217sL.LJIIIIZZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PayGradeResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        PayGradeResponse.Companion.getClass();
        this.newImIconWithLevelDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208217sL.LJI, null);
        this.newLiveIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208217sL.LJII, null);
        this.buffInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208217sL.LJIIIIZZ, null);
        getDataNode().initWith(reader, C21208217sL.LJIIL);
    }
}
