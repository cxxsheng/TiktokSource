package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C1636000sZ9;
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
/* loaded from: classes27.dex */
public class RichTextFlexImpl extends FlexModelBase<RichText> implements RichText, C07WH {
    public String fontColor;
    public Long fontSize;
    public IImageModel img;
    public NullableCachedModelProperty<IImageModel> imgDelegate;
    public int richTextType;
    public String text;
    public Long weight;

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public IImageModel getImg() {
        return this.imgDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public void setImg(IImageModel iImageModel) {
        this.imgDelegate.setValue(iImageModel);
    }

    public RichTextFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RichText.class));
        RichText.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1636000sZ9.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public String getFontColor() {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        return (String) dataNode.get(C1636000sZ9.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public Long getFontSize() {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        return (Long) dataNode.get(C1636000sZ9.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public int getRichTextType() {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        return ((Integer) dataNode.get(C1636000sZ9.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        return (String) dataNode.get(C1636000sZ9.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public Long getWeight() {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        return (Long) dataNode.get(C1636000sZ9.LJI, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public void setFontColor(String str) {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        dataNode.set(C1636000sZ9.LJFF, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public void setFontSize(Long l) {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        dataNode.set(C1636000sZ9.LJ, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public void setText(String str) {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        dataNode.set(C1636000sZ9.LIZJ, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public void setWeight(Long l) {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        dataNode.set(C1636000sZ9.LJI, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.RichText
    public void setRichTextType(int i) {
        FlexDataNode dataNode = getDataNode();
        RichText.Companion.getClass();
        dataNode.set(C1636000sZ9.LIZIZ, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RichTextFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        RichText.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C1636000sZ9.LIZLLL, null);
        getDataNode().initWith(reader, C1636000sZ9.LJII);
    }
}
