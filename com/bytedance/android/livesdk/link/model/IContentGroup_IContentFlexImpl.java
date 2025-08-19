package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUQ;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.link.model.IContentGroup;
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
public class IContentGroup_IContentFlexImpl extends FlexModelBase<IContentGroup.IContent> implements IContentGroup.IContent, C07WH {
    public final IImageModel image;
    public NullableCachedModelProperty<IImageModel> imageDelegate;
    public final String text;
    public final int type;

    @Override // com.bytedance.android.livesdk.link.model.IContentGroup.IContent
    public IImageModel getImage() {
        return this.imageDelegate.getValue();
    }

    public IContentGroup_IContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IContentGroup.IContent.class));
        IContentGroup.IContent.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUQ.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IContentGroup.IContent
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IContentGroup.IContent.Companion.getClass();
        return (String) dataNode.get(C0AUQ.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IContentGroup.IContent
    public int getType() {
        FlexDataNode dataNode = getDataNode();
        IContentGroup.IContent.Companion.getClass();
        return ((Integer) dataNode.get(C0AUQ.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IContentGroup_IContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IContentGroup.IContent.Companion.getClass();
        this.imageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUQ.LIZLLL, null);
        getDataNode().initWith(reader, C0AUQ.LJ);
    }
}
