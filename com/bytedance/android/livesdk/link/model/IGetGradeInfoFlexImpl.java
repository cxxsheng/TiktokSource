package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267620AUb;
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
public class IGetGradeInfoFlexImpl extends FlexModelBase<IGetGradeInfo> implements IGetGradeInfo, C07WH {
    public final String getGradeDesc;
    public final IImageModel gradeImg;
    public NullableCachedModelProperty<IImageModel> gradeImgDelegate;
    public final IImageModel startImg;
    public NullableCachedModelProperty<IImageModel> startImgDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IGetGradeInfo
    public IImageModel getGradeImg() {
        return this.gradeImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGetGradeInfo
    public IImageModel getStartImg() {
        return this.startImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGetGradeInfo
    public String getGetGradeDesc() {
        FlexDataNode dataNode = getDataNode();
        IGetGradeInfo.Companion.getClass();
        return (String) dataNode.get(C267620AUb.LIZIZ, null);
    }

    public IGetGradeInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGetGradeInfo.class));
        IGetGradeInfo.Companion.getClass();
        this.gradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267620AUb.LIZJ, null);
        this.startImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267620AUb.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGetGradeInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IGetGradeInfo.Companion.getClass();
        this.gradeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267620AUb.LIZJ, null);
        this.startImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C267620AUb.LIZLLL, null);
        getDataNode().initWith(reader, C267620AUb.LJ);
    }
}
