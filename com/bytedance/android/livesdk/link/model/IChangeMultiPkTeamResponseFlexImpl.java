package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C263430ADy;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IChangeMultiPkTeamResponseFlexImpl extends FlexModelBase<IChangeMultiPkTeamResponse> implements IChangeMultiPkTeamResponse, C07WH {
    public final IMultiPKModeInfo multiPKModeInfo;
    public NullableCachedModelProperty<IMultiPKModeInfo> multiPKModeInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IChangeMultiPkTeamResponse
    public IMultiPKModeInfo getMultiPKModeInfo() {
        return this.multiPKModeInfoDelegate.getValue();
    }

    public IChangeMultiPkTeamResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IChangeMultiPkTeamResponse.class));
        IChangeMultiPkTeamResponse.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C263430ADy.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IChangeMultiPkTeamResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IChangeMultiPkTeamResponse.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C263430ADy.LIZIZ, null);
        getDataNode().initWith(reader, C263430ADy.LIZJ);
    }
}
