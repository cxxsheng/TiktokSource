package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AA6;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IChangeMultiPkModeTabResponseFlexImpl extends FlexModelBase<IChangeMultiPkModeTabResponse> implements IChangeMultiPkModeTabResponse, C07WH {
    public final IMultiPKModeInfo multiPKModeInfo;
    public NullableCachedModelProperty<IMultiPKModeInfo> multiPKModeInfoDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IChangeMultiPkModeTabResponse
    public IMultiPKModeInfo getMultiPKModeInfo() {
        return this.multiPKModeInfoDelegate.getValue();
    }

    public IChangeMultiPkModeTabResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IChangeMultiPkModeTabResponse.class));
        IChangeMultiPkModeTabResponse.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AA6.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IChangeMultiPkModeTabResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IChangeMultiPkModeTabResponse.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AA6.LIZIZ, null);
        getDataNode().initWith(reader, C0AA6.LIZJ);
    }
}
