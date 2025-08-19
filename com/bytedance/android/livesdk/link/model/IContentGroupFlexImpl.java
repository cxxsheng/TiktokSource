package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUP;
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
public class IContentGroupFlexImpl extends FlexModelBase<IContentGroup> implements IContentGroup, C07WH {
    public final IContentGroup.IContent content;
    public NullableCachedModelProperty<IContentGroup.IContent> contentDelegate;
    public final String subTitle;

    @Override // com.bytedance.android.livesdk.link.model.IContentGroup
    public IContentGroup.IContent getContent() {
        return this.contentDelegate.getValue();
    }

    public IContentGroupFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IContentGroup.class));
        IContentGroup.Companion.getClass();
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUP.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IContentGroup
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IContentGroup.Companion.getClass();
        return (String) dataNode.get(C0AUP.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IContentGroupFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IContentGroup.Companion.getClass();
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUP.LIZJ, null);
        getDataNode().initWith(reader, C0AUP.LIZLLL);
    }
}
