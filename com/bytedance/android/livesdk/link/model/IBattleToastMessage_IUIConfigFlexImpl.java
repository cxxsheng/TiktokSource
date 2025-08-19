package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2571109ve;
import com.bytedance.android.livesdk.link.model.IBattleToastMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleToastMessage_IUIConfigFlexImpl extends FlexModelBase<IBattleToastMessage.IUIConfig> implements IBattleToastMessage.IUIConfig, C07WH {
    public final IBattleToastMessage.IUIConfig.IText text;
    public NullableCachedModelProperty<IBattleToastMessage.IUIConfig.IText> textDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleToastMessage.IUIConfig
    public IBattleToastMessage.IUIConfig.IText getText() {
        return this.textDelegate.getValue();
    }

    public IBattleToastMessage_IUIConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleToastMessage.IUIConfig.class));
        IBattleToastMessage.IUIConfig.Companion.getClass();
        this.textDelegate = new NullableCachedModelProperty<>(getDataNode(), C2571109ve.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleToastMessage_IUIConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleToastMessage.IUIConfig.Companion.getClass();
        this.textDelegate = new NullableCachedModelProperty<>(getDataNode(), C2571109ve.LIZIZ, null);
        getDataNode().initWith(reader, C2571109ve.LIZJ);
    }
}
