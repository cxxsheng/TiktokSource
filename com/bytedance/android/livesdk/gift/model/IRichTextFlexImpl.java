package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AK2;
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
public class IRichTextFlexImpl extends FlexModelBase<IRichText> implements IRichText, C07WH {
    public String fontColor;
    public long fontSize;
    public IImageModel img;
    public NullableCachedModelProperty<IImageModel> imgDelegate;
    public String text;
    public int type;
    public long weight;

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public IImageModel getImg() {
        return this.imgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public void setImg(IImageModel iImageModel) {
        this.imgDelegate.setValue(iImageModel);
    }

    public IRichTextFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRichText.class));
        IRichText.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK2.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public String getFontColor() {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        return (String) dataNode.get(C0AK2.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public long getFontSize() {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        return ((Long) dataNode.get(C0AK2.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        return (String) dataNode.get(C0AK2.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        return ((Integer) dataNode.get(C0AK2.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public long getWeight() {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        return ((Long) dataNode.get(C0AK2.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public void setFontColor(String str) {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        dataNode.set(C0AK2.LJFF, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public void setText(String str) {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        dataNode.set(C0AK2.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public void setFontSize(long j) {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        dataNode.set(C0AK2.LJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public void setType(int i) {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        dataNode.set(C0AK2.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IRichText
    public void setWeight(long j) {
        FlexDataNode dataNode = getDataNode();
        IRichText.Companion.getClass();
        dataNode.set(C0AK2.LJI, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRichTextFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRichText.Companion.getClass();
        this.imgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AK2.LIZLLL, null);
        getDataNode().initWith(reader, C0AK2.LJII);
    }
}
