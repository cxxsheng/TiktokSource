package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2500409kF;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleStateTransitionResponseFlexImpl extends FlexModelBase<IBattleStateTransitionResponse> implements IBattleStateTransitionResponse, C07WH {
    public final IBattleStateSyncMessage stateInfo;
    public CachedModelProperty<IBattleStateSyncMessage> stateInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleStateTransitionResponse
    public IBattleStateSyncMessage getStateInfo() {
        return this.stateInfoDelegate.getValue();
    }

    public IBattleStateTransitionResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleStateTransitionResponse.class));
        IBattleStateTransitionResponse.Companion.getClass();
        this.stateInfoDelegate = new CachedModelProperty<>(getDataNode(), C2500409kF.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleStateTransitionResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleStateTransitionResponse.Companion.getClass();
        this.stateInfoDelegate = new CachedModelProperty<>(getDataNode(), C2500409kF.LIZIZ, null);
        getDataNode().initWith(reader, C2500409kF.LIZJ);
    }
}
