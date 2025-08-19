package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268250AWm;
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
public class IPreviewIMExtendFlexImpl extends FlexModelBase<IPreviewIMExtend> implements IPreviewIMExtend, C07WH {
    public final String extra;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final String mainTitle;
    public final String subTitle;

    @Override // com.bytedance.android.livesdk.link.model.IPreviewIMExtend
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    public IPreviewIMExtendFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPreviewIMExtend.class));
        IPreviewIMExtend.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C268250AWm.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPreviewIMExtend
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        IPreviewIMExtend.Companion.getClass();
        return (String) dataNode.get(C268250AWm.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPreviewIMExtend
    public String getMainTitle() {
        FlexDataNode dataNode = getDataNode();
        IPreviewIMExtend.Companion.getClass();
        return (String) dataNode.get(C268250AWm.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPreviewIMExtend
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IPreviewIMExtend.Companion.getClass();
        return (String) dataNode.get(C268250AWm.LIZLLL, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPreviewIMExtendFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPreviewIMExtend.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C268250AWm.LIZIZ, null);
        getDataNode().initWith(reader, C268250AWm.LJFF);
    }
}
