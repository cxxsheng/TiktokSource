package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AK4;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ResourceH265SuperModelFlexImpl extends FlexModelBase<ResourceH265SuperModel> implements ResourceH265SuperModel, C07WH {
    public final String md5;
    public final ResourceModel resourceModel;
    public CachedModelProperty<ResourceModel> resourceModelDelegate;
    public final String resourceUri;

    @Override // com.bytedance.android.live.core.resources.ResourceH265SuperModel
    public ResourceModel getResourceModel() {
        return this.resourceModelDelegate.getValue();
    }

    public ResourceH265SuperModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ResourceH265SuperModel.class));
        ResourceH265SuperModel.Companion.getClass();
        this.resourceModelDelegate = new CachedModelProperty<>(getDataNode(), C0AK4.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.core.resources.ResourceH265SuperModel
    public String getMd5() {
        FlexDataNode dataNode = getDataNode();
        ResourceH265SuperModel.Companion.getClass();
        return (String) dataNode.get(C0AK4.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.core.resources.ResourceH265SuperModel
    public String getResourceUri() {
        FlexDataNode dataNode = getDataNode();
        ResourceH265SuperModel.Companion.getClass();
        return (String) dataNode.get(C0AK4.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResourceH265SuperModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ResourceH265SuperModel.Companion.getClass();
        this.resourceModelDelegate = new CachedModelProperty<>(getDataNode(), C0AK4.LIZIZ, null);
        getDataNode().initWith(reader, C0AK4.LJ);
    }
}
