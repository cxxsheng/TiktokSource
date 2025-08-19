package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AK3;
import com.bytedance.android.live.api.IImageModel;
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
public class IGiftTouchLabelFlexImpl extends FlexModelBase<IGiftTouchLabel> implements IGiftTouchLabel, C07WH {
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final String touchUniqueKey;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTouchLabel
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    public IGiftTouchLabelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftTouchLabel.class));
        IGiftTouchLabel.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK3.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTouchLabel
    public String getTouchUniqueKey() {
        FlexDataNode dataNode = getDataNode();
        IGiftTouchLabel.Companion.getClass();
        return (String) dataNode.get(C0AK3.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftTouchLabelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftTouchLabel.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK3.LIZIZ, null);
        getDataNode().initWith(reader, C0AK3.LIZLLL);
    }
}
