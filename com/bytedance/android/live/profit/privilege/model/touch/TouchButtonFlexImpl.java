package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C21208017sJ;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class TouchButtonFlexImpl extends FlexModelBase<TouchButton> implements TouchButton, C07WH {
    public IImageModel bgImg;
    public NullableCachedModelProperty<IImageModel> bgImgDelegate;
    public Long buttonType;
    public String jumpUrl;
    public List<? extends RichText> text;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public IImageModel getBgImg() {
        return this.bgImgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public void setBgImg(IImageModel iImageModel) {
        this.bgImgDelegate.setValue(iImageModel);
    }

    public TouchButtonFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TouchButton.class));
        TouchButton.Companion.getClass();
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208017sJ.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public Long getButtonType() {
        FlexDataNode dataNode = getDataNode();
        TouchButton.Companion.getClass();
        return (Long) dataNode.get(C21208017sJ.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public String getJumpUrl() {
        FlexDataNode dataNode = getDataNode();
        TouchButton.Companion.getClass();
        return (String) dataNode.get(C21208017sJ.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public List<RichText> getText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        TouchButton.Companion.getClass();
        return (List) dataNode.get(C21208017sJ.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public void setButtonType(Long l) {
        FlexDataNode dataNode = getDataNode();
        TouchButton.Companion.getClass();
        dataNode.set(C21208017sJ.LJ, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public void setJumpUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        TouchButton.Companion.getClass();
        dataNode.set(C21208017sJ.LIZLLL, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchButton
    public void setText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        TouchButton.Companion.getClass();
        dataNode.set(C21208017sJ.LIZIZ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchButtonFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        TouchButton.Companion.getClass();
        this.bgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21208017sJ.LIZJ, null);
        getDataNode().initWith(reader, C21208017sJ.LJFF);
    }
}
