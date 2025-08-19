package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AL2;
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
public class AnchorGuideFlexImpl extends FlexModelBase<AnchorGuide> implements AnchorGuide, C07WH {
    public int imageMaxShowTimes;
    public IImageModel pictureImageModel;
    public NullableCachedModelProperty<IImageModel> pictureImageModelDelegate;
    public IImageModel textImageModel;
    public NullableCachedModelProperty<IImageModel> textImageModelDelegate;
    public int textMaxShowTimes;

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public IImageModel getPictureImageModel() {
        return this.pictureImageModelDelegate.getValue();
    }

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public IImageModel getTextImageModel() {
        return this.textImageModelDelegate.getValue();
    }

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public void setPictureImageModel(IImageModel iImageModel) {
        this.pictureImageModelDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public void setTextImageModel(IImageModel iImageModel) {
        this.textImageModelDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public int getImageMaxShowTimes() {
        FlexDataNode dataNode = getDataNode();
        AnchorGuide.Companion.getClass();
        return ((Integer) dataNode.get(C0AL2.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public int getTextMaxShowTimes() {
        FlexDataNode dataNode = getDataNode();
        AnchorGuide.Companion.getClass();
        return ((Integer) dataNode.get(C0AL2.LIZLLL, 0)).intValue();
    }

    public AnchorGuideFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(AnchorGuide.class));
        AnchorGuide.Companion.getClass();
        this.textImageModelDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AL2.LIZIZ, null);
        this.pictureImageModelDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AL2.LIZJ, null);
    }

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public void setImageMaxShowTimes(int i) {
        FlexDataNode dataNode = getDataNode();
        AnchorGuide.Companion.getClass();
        dataNode.set(C0AL2.LJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.core.resources.AnchorGuide
    public void setTextMaxShowTimes(int i) {
        FlexDataNode dataNode = getDataNode();
        AnchorGuide.Companion.getClass();
        dataNode.set(C0AL2.LIZLLL, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorGuideFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        AnchorGuide.Companion.getClass();
        this.textImageModelDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AL2.LIZIZ, null);
        this.pictureImageModelDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AL2.LIZJ, null);
        getDataNode().initWith(reader, C0AL2.LJFF);
    }
}
