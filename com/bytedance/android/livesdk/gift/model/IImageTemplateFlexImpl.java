package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264850AJk;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IImageTemplateFlexImpl extends FlexModelBase<IImageTemplate> implements IImageTemplate, C07WH {
    public final Map<String, String> defaultParams;
    public final List<String> domainList;
    public final List<String> supportCustomParams;

    public IImageTemplateFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IImageTemplate.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IImageTemplate
    public Map<String, String> getDefaultParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IImageTemplate.Companion.getClass();
        return (Map) dataNode.get(C264850AJk.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IImageTemplate
    public List<String> getDomainList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IImageTemplate.Companion.getClass();
        return (List) dataNode.get(C264850AJk.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IImageTemplate
    public List<String> getSupportCustomParams() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IImageTemplate.Companion.getClass();
        return (List) dataNode.get(C264850AJk.LIZLLL, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IImageTemplateFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IImageTemplate.Companion.getClass();
        dataNode.initWith(reader, C264850AJk.LJ);
    }
}
