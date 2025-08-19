package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C0AA5;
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
public class LightInfoFlexImpl extends FlexModelBase<LightInfo> implements LightInfo, C07WH {
    public IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public boolean isOn;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.LightInfo
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.LightInfo
    public void setImage(IImageModel iImageModel) {
        this.imageDelegate.setValue(iImageModel);
    }

    public LightInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LightInfo.class));
        LightInfo.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AA5.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.LightInfo
    public boolean isOn() {
        FlexDataNode dataNode = getDataNode();
        LightInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AA5.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.LightInfo
    public void setOn(boolean z) {
        FlexDataNode dataNode = getDataNode();
        LightInfo.Companion.getClass();
        dataNode.set(C0AA5.LIZIZ, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        LightInfo.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AA5.LIZJ, null);
        getDataNode().initWith(reader, C0AA5.LIZLLL);
    }
}
