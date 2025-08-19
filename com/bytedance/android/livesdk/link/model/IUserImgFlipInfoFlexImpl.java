package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVG;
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
public class IUserImgFlipInfoFlexImpl extends FlexModelBase<IUserImgFlipInfo> implements IUserImgFlipInfo, C07WH {
    public final IImageModel flipImage;
    public NullableCachedModelProperty<IImageModel> flipImageDelegate;
    public final String pkStageDesc;
    public final IImageModel pkStageMedal;
    public NullableCachedModelProperty<IImageModel> pkStageMedalDelegate;
    public final String scheme;

    @Override // com.bytedance.android.livesdk.link.model.IUserImgFlipInfo
    public IImageModel getFlipImage() {
        return this.flipImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IUserImgFlipInfo
    public IImageModel getPkStageMedal() {
        return this.pkStageMedalDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IUserImgFlipInfo
    public String getPkStageDesc() {
        FlexDataNode dataNode = getDataNode();
        IUserImgFlipInfo.Companion.getClass();
        return (String) dataNode.get(C0AVG.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IUserImgFlipInfo
    public String getScheme() {
        FlexDataNode dataNode = getDataNode();
        IUserImgFlipInfo.Companion.getClass();
        return (String) dataNode.get(C0AVG.LJ, null);
    }

    public IUserImgFlipInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IUserImgFlipInfo.class));
        IUserImgFlipInfo.Companion.getClass();
        this.flipImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVG.LIZIZ, null);
        this.pkStageMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVG.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IUserImgFlipInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IUserImgFlipInfo.Companion.getClass();
        this.flipImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVG.LIZIZ, null);
        this.pkStageMedalDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVG.LIZJ, null);
        getDataNode().initWith(reader, C0AVG.LJFF);
    }
}
