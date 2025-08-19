package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVI;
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
public class IUpGradeResultFlexImpl extends FlexModelBase<IUpGradeResult> implements IUpGradeResult, C07WH {
    public final String afterGradeDesc;
    public final IImageModel beforeGradeImg;
    public NullableCachedModelProperty<IImageModel> beforeGradeImgDelegate;
    public final IImageModel descBgImg;
    public NullableCachedModelProperty<IImageModel> descBgImgDelegate;
    public final IImageModel gradeImg;
    public NullableCachedModelProperty<IImageModel> gradeImgDelegate;
    public final String preGradeDesc;
    public final IImageModel upgradeImg;
    public NullableCachedModelProperty<IImageModel> upgradeImgDelegate;
    public final String upradeDesc;

    @Override // com.bytedance.android.livesdk.link.model.IUpGradeResult
    public IImageModel getBeforeGradeImg() {
        return this.beforeGradeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IUpGradeResult
    public IImageModel getDescBgImg() {
        return this.descBgImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IUpGradeResult
    public IImageModel getGradeImg() {
        return this.gradeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IUpGradeResult
    public IImageModel getUpgradeImg() {
        return this.upgradeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IUpGradeResult
    public String getAfterGradeDesc() {
        FlexDataNode dataNode = getDataNode();
        IUpGradeResult.Companion.getClass();
        return (String) dataNode.get(C0AVI.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IUpGradeResult
    public String getPreGradeDesc() {
        FlexDataNode dataNode = getDataNode();
        IUpGradeResult.Companion.getClass();
        return (String) dataNode.get(C0AVI.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IUpGradeResult
    public String getUpradeDesc() {
        FlexDataNode dataNode = getDataNode();
        IUpGradeResult.Companion.getClass();
        return (String) dataNode.get(C0AVI.LIZJ, null);
    }

    public IUpGradeResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IUpGradeResult.class));
        IUpGradeResult.Companion.getClass();
        this.upgradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LIZIZ, null);
        this.gradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LIZLLL, null);
        this.descBgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LJ, null);
        this.beforeGradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LJII, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IUpGradeResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IUpGradeResult.Companion.getClass();
        this.upgradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LIZIZ, null);
        this.gradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LIZLLL, null);
        this.descBgImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LJ, null);
        this.beforeGradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVI.LJII, null);
        getDataNode().initWith(reader, C0AVI.LJIIIIZZ);
    }
}
