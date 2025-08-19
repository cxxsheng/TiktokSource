package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACX;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleFinishResponseFlexImpl extends FlexModelBase<IBattleFinishResponse> implements IBattleFinishResponse, C07WH {
    public final IBattleFinishResultInfo finishInfo;
    public NullableCachedModelProperty<IBattleFinishResultInfo> finishInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleFinishResponse
    public IBattleFinishResultInfo getFinishInfo() {
        return this.finishInfoDelegate.getValue();
    }

    public IBattleFinishResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleFinishResponse.class));
        IBattleFinishResponse.Companion.getClass();
        this.finishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACX.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleFinishResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleFinishResponse.Companion.getClass();
        this.finishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACX.LIZIZ, null);
        getDataNode().initWith(reader, C0ACX.LIZJ);
    }
}
