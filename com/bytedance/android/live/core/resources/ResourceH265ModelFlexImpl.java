package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C0AK5;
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
public class ResourceH265ModelFlexImpl extends FlexModelBase<ResourceH265Model> implements ResourceH265Model, C07WH {
    public final String md5;
    public final ResourceModel resourceModel;
    public CachedModelProperty<ResourceModel> resourceModelDelegate;
    public final String resourceUri;
    public final String size;
    public final String ttmd5;

    @Override // com.bytedance.android.live.core.resources.ResourceH265Model
    public ResourceModel getResourceModel() {
        return this.resourceModelDelegate.getValue();
    }

    public ResourceH265ModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ResourceH265Model.class));
        ResourceH265Model.Companion.getClass();
        this.resourceModelDelegate = new CachedModelProperty<>(getDataNode(), C0AK5.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.core.resources.ResourceH265Model
    public String getMd5() {
        FlexDataNode dataNode = getDataNode();
        ResourceH265Model.Companion.getClass();
        return (String) dataNode.get(C0AK5.LIZLLL, "");
    }

    @Override // com.bytedance.android.live.core.resources.ResourceH265Model
    public String getResourceUri() {
        FlexDataNode dataNode = getDataNode();
        ResourceH265Model.Companion.getClass();
        return (String) dataNode.get(C0AK5.LIZJ, "");
    }

    @Override // com.bytedance.android.live.core.resources.ResourceH265Model
    public String getSize() {
        FlexDataNode dataNode = getDataNode();
        ResourceH265Model.Companion.getClass();
        return (String) dataNode.get(C0AK5.LJFF, "");
    }

    @Override // com.bytedance.android.live.core.resources.ResourceH265Model
    public String getTtmd5() {
        FlexDataNode dataNode = getDataNode();
        ResourceH265Model.Companion.getClass();
        return (String) dataNode.get(C0AK5.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResourceH265ModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ResourceH265Model.Companion.getClass();
        this.resourceModelDelegate = new CachedModelProperty<>(getDataNode(), C0AK5.LIZIZ, null);
        getDataNode().initWith(reader, C0AK5.LJI);
    }
}
