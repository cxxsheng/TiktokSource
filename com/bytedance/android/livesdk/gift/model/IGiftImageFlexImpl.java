package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C265840ANf;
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
public class IGiftImageFlexImpl extends FlexModelBase<IGiftImage> implements IGiftImage, C07WH {
    public final int fetchFrom;
    public final int groupId;
    public final IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public final int imageType;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftImage
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    public IGiftImageFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftImage.class));
        IGiftImage.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C265840ANf.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftImage
    public int getFetchFrom() {
        FlexDataNode dataNode = getDataNode();
        IGiftImage.Companion.getClass();
        return ((Integer) dataNode.get(C265840ANf.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftImage
    public int getGroupId() {
        FlexDataNode dataNode = getDataNode();
        IGiftImage.Companion.getClass();
        return ((Integer) dataNode.get(C265840ANf.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftImage
    public int getImageType() {
        FlexDataNode dataNode = getDataNode();
        IGiftImage.Companion.getClass();
        return ((Integer) dataNode.get(C265840ANf.LIZLLL, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftImageFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGiftImage.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C265840ANf.LJ, null);
        getDataNode().initWith(reader, C265840ANf.LJFF);
    }
}
