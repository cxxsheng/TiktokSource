package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264910AJq;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftBottomLabelFlexImpl extends FlexModelBase<IGiftBottomLabel> implements IGiftBottomLabel, C07WH {
    public IImageModel label;
    public CachedModelProperty<IImageModel> labelDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBottomLabel
    public IImageModel getLabel() {
        return this.labelDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftBottomLabel
    public void setLabel(IImageModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.labelDelegate.setValue(value);
    }

    public IGiftBottomLabelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftBottomLabel.class));
        IGiftBottomLabel.Companion.getClass();
        this.labelDelegate = new CachedModelProperty<>(getDataNode(), C264910AJq.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftBottomLabelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftBottomLabel.Companion.getClass();
        this.labelDelegate = new CachedModelProperty<>(getDataNode(), C264910AJq.LIZIZ, null);
        getDataNode().initWith(reader, C264910AJq.LIZJ);
    }
}
