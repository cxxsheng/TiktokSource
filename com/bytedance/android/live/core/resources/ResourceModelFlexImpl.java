package com.bytedance.android.live.core.resources;

import X.C07WH;
import X.C264840AJj;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ResourceModelFlexImpl extends FlexModelBase<ResourceModel> implements ResourceModel, C07WH {
    public final String uri;
    public List<String> urlList;

    public ResourceModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ResourceModel.class));
    }

    @Override // com.bytedance.android.live.core.resources.ResourceModel
    public String getUri() {
        FlexDataNode dataNode = getDataNode();
        ResourceModel.Companion.getClass();
        return (String) dataNode.get(C264840AJj.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.core.resources.ResourceModel
    public List<String> getUrlList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ResourceModel.Companion.getClass();
        return (List) dataNode.get(C264840AJj.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ResourceModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ResourceModel.Companion.getClass();
        dataNode.initWith(reader, C264840AJj.LIZLLL);
    }

    @Override // com.bytedance.android.live.core.resources.ResourceModel
    public void setUrlList(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ResourceModel.Companion.getClass();
        dataNode.set(C264840AJj.LIZJ, value);
    }
}
