package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW6;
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
public class ISpecifyGiftDetailFlexImpl extends FlexModelBase<ISpecifyGiftDetail> implements ISpecifyGiftDetail, C07WH {
    public String giftDes;
    public String giftName;
    public final IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftDetail
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    public ISpecifyGiftDetailFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISpecifyGiftDetail.class));
        ISpecifyGiftDetail.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW6.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftDetail
    public String getGiftDes() {
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftDetail.Companion.getClass();
        return (String) dataNode.get(C0AW6.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftDetail
    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftDetail.Companion.getClass();
        return (String) dataNode.get(C0AW6.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftDetail
    public void setGiftDes(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftDetail.Companion.getClass();
        dataNode.set(C0AW6.LIZLLL, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftDetail
    public void setGiftName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftDetail.Companion.getClass();
        dataNode.set(C0AW6.LIZIZ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISpecifyGiftDetailFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ISpecifyGiftDetail.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW6.LIZJ, null);
        getDataNode().initWith(reader, C0AW6.LJ);
    }
}
