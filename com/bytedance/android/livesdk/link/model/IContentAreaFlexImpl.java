package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267870AVa;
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
public class IContentAreaFlexImpl extends FlexModelBase<IContentArea> implements IContentArea, C07WH {
    public final IContent content;
    public NullableCachedModelProperty<IContent> contentDelegate;
    public final String title;

    @Override // com.bytedance.android.livesdk.link.model.IContentArea
    public IContent getContent() {
        return this.contentDelegate.getValue();
    }

    public IContentAreaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IContentArea.class));
        IContentArea.Companion.getClass();
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), C267870AVa.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IContentArea
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IContentArea.Companion.getClass();
        return (String) dataNode.get(C267870AVa.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IContentAreaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IContentArea.Companion.getClass();
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), C267870AVa.LIZJ, null);
        getDataNode().initWith(reader, C267870AVa.LIZLLL);
    }
}
