package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AU2;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleSeasonPkResultMessageExtensionImpl extends ModelExtensionBase<IBattleSeasonPkResultMessageBridge, IBattleSeasonPkResultMessage> implements IBattleSeasonPkResultMessage, C07WH {
    public final IGetGradeInfo getGrade;
    public NullableCachedModelProperty<IGetGradeInfo> getGradeDelegate;
    public final IPkResult pkResult;
    public NullableCachedModelProperty<IPkResult> pkResultDelegate;
    public final IUpGradeResult upGradeResult;
    public NullableCachedModelProperty<IUpGradeResult> upGradeResultDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleSeasonPkResultMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge, X.InterfaceC1638720sdX
    public final ICommonMessageData getCommonData() {
        return getFlexInstance().getCommonData();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSeasonPkResultMessage
    public IGetGradeInfo getGetGrade() {
        return this.getGradeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSeasonPkResultMessage
    public IPkResult getPkResult() {
        return this.pkResultDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSeasonPkResultMessage
    public IUpGradeResult getUpGradeResult() {
        return this.upGradeResultDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleSeasonPkResultMessage, com.bytedance.android.livesdk.link.model.bridge.IBattleSeasonPkResultMessageBridge
    public final void setCommonData(ICommonMessageData iCommonMessageData) {
        getFlexInstance().setCommonData(iCommonMessageData);
    }

    public IBattleSeasonPkResultMessageExtensionImpl() {
        this((IBattleSeasonPkResultMessageBridge) ((FlexModel) C21248617yr.LIZLLL(IBattleSeasonPkResultMessageBridge.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IBattleSeasonPkResultMessageExtensionImpl(IBattleSeasonPkResultMessageBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IBattleSeasonPkResultMessage.Companion.getClass();
        this.pkResultDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AU2.LIZIZ, null);
        this.upGradeResultDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AU2.LIZJ, null);
        this.getGradeDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C0AU2.LIZLLL, null);
    }
}
