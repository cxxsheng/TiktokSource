package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267890AVc;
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
public class IRecommendAreaActionResponseFlexImpl extends FlexModelBase<IRecommendAreaActionResponse> implements IRecommendAreaActionResponse, C07WH {
    public final int action;
    public final List<IPanelArea> areas;
    public final String trackingInfo;

    public IRecommendAreaActionResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRecommendAreaActionResponse.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAreaActionResponse
    public int getAction() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAreaActionResponse.Companion.getClass();
        return ((Integer) dataNode.get(C267890AVc.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAreaActionResponse
    public List<IPanelArea> getAreas() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRecommendAreaActionResponse.Companion.getClass();
        return (List) dataNode.get(C267890AVc.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IRecommendAreaActionResponse
    public String getTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        IRecommendAreaActionResponse.Companion.getClass();
        return (String) dataNode.get(C267890AVc.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRecommendAreaActionResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRecommendAreaActionResponse.Companion.getClass();
        dataNode.initWith(reader, C267890AVc.LJ);
    }
}
