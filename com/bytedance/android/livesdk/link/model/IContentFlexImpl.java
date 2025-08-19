package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267880AVb;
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
public class IContentFlexImpl extends FlexModelBase<IContent> implements IContent, C07WH {
    public final IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public final String text;
    public final Integer type;

    @Override // com.bytedance.android.livesdk.link.model.IContent
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    public IContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IContent.class));
        IContent.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C267880AVb.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IContent
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IContent.Companion.getClass();
        return (String) dataNode.get(C267880AVb.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IContent
    public Integer getType() {
        FlexDataNode dataNode = getDataNode();
        IContent.Companion.getClass();
        return (Integer) dataNode.get(C267880AVb.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IContent.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C267880AVb.LIZLLL, null);
        getDataNode().initWith(reader, C267880AVb.LJ);
    }
}
