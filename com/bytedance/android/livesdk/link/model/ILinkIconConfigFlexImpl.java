package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C260510A2s;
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
public class ILinkIconConfigFlexImpl extends FlexModelBase<ILinkIconConfig> implements ILinkIconConfig, C07WH {
    public final List<String> yellowDots;

    public ILinkIconConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkIconConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkIconConfig
    public List<String> getYellowDots() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkIconConfig.Companion.getClass();
        return (List) dataNode.get(C260510A2s.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkIconConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkIconConfig.Companion.getClass();
        dataNode.initWith(reader, C260510A2s.LIZJ);
    }
}
