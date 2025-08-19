package com.bytedance.android.live.profit.redpacket.model;

import X.C07WH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.redpacket.model.IMetaDescription;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IMetaDescriptionFlexImpl extends FlexModelBase<IMetaDescription> implements IMetaDescription, C07WH {
    public final long giftId;
    public IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public final long number;
    public String text;

    @Override // com.bytedance.android.live.profit.redpacket.model.IMetaDescription
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.IMetaDescription
    public void setImage(IImageModel iImageModel) {
        this.imageDelegate.setValue(iImageModel);
    }

    public IMetaDescriptionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMetaDescription.class));
        IMetaDescription.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), IMetaDescription.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.IMetaDescription
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        IMetaDescription.Companion.getClass();
        return ((Long) dataNode.get(IMetaDescription.Companion.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.IMetaDescription
    public long getNumber() {
        FlexDataNode dataNode = getDataNode();
        IMetaDescription.Companion.getClass();
        return ((Long) dataNode.get(IMetaDescription.Companion.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.IMetaDescription
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IMetaDescription.Companion.getClass();
        return (String) dataNode.get(IMetaDescription.Companion.LJ, "");
    }

    @Override // com.bytedance.android.live.profit.redpacket.model.IMetaDescription
    public void setText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IMetaDescription.Companion.getClass();
        dataNode.set(IMetaDescription.Companion.LJ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMetaDescriptionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IMetaDescription.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), IMetaDescription.Companion.LIZLLL, null);
        getDataNode().initWith(reader, IMetaDescription.Companion.LJFF);
    }
}
