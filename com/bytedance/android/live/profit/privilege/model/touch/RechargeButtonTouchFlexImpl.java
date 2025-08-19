package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C1651310sxq;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class RechargeButtonTouchFlexImpl extends FlexModelBase<RechargeButtonTouch> implements RechargeButtonTouch, C07WH {
    public final IText buttonText;
    public NullableCachedModelProperty<IText> buttonTextDelegate;
    public final String schema;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RechargeButtonTouch
    public IText getButtonText() {
        return this.buttonTextDelegate.getValue();
    }

    public RechargeButtonTouchFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RechargeButtonTouch.class));
        RechargeButtonTouch.Companion.getClass();
        this.buttonTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C1651310sxq.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RechargeButtonTouch
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        RechargeButtonTouch.Companion.getClass();
        return (String) dataNode.get(C1651310sxq.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RechargeButtonTouchFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        RechargeButtonTouch.Companion.getClass();
        this.buttonTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C1651310sxq.LIZIZ, null);
        getDataNode().initWith(reader, C1651310sxq.LIZLLL);
    }
}
