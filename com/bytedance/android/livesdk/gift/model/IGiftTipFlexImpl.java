package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264930AJs;
import com.bytedance.android.live.api.IImageModel;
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
/* loaded from: classes51.dex */
public class IGiftTipFlexImpl extends FlexModelBase<IGiftTip> implements IGiftTip, C07WH {
    public String backgroundColor;
    public IText displayText;
    public NullableCachedModelProperty<IText> displayTextDelegate;
    public IImageModel prefixImage;
    public NullableCachedModelProperty<IImageModel> prefixImageDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public IText getDisplayText() {
        return this.displayTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public IImageModel getPrefixImage() {
        return this.prefixImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public void setDisplayText(IText iText) {
        this.displayTextDelegate.setValue(iText);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public void setPrefixImage(IImageModel iImageModel) {
        this.prefixImageDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public String getBackgroundColor() {
        FlexDataNode dataNode = getDataNode();
        IGiftTip.Companion.getClass();
        return (String) dataNode.get(C264930AJs.LIZJ, null);
    }

    public IGiftTipFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftTip.class));
        IGiftTip.Companion.getClass();
        this.displayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C264930AJs.LIZIZ, null);
        this.prefixImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C264930AJs.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip
    public void setBackgroundColor(String str) {
        FlexDataNode dataNode = getDataNode();
        IGiftTip.Companion.getClass();
        dataNode.set(C264930AJs.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftTipFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftTip.Companion.getClass();
        this.displayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C264930AJs.LIZIZ, null);
        this.prefixImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C264930AJs.LIZLLL, null);
        getDataNode().initWith(reader, C264930AJs.LJ);
    }
}
