package com.bytedance.android.live.profit.privilege.model.danmu;

import X.C07WH;
import X.C1635950sZ4;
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
/* loaded from: classes27.dex */
public class IScreenChatTabResponseFlexImpl extends FlexModelBase<IScreenChatTabResponse> implements IScreenChatTabResponse, C07WH {
    public final List<ITabItem> item;
    public final long shadowType;

    public IScreenChatTabResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IScreenChatTabResponse.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.IScreenChatTabResponse
    public List<ITabItem> getItem() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IScreenChatTabResponse.Companion.getClass();
        return (List) dataNode.get(C1635950sZ4.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.danmu.IScreenChatTabResponse
    public long getShadowType() {
        FlexDataNode dataNode = getDataNode();
        IScreenChatTabResponse.Companion.getClass();
        return ((Long) dataNode.get(C1635950sZ4.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IScreenChatTabResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IScreenChatTabResponse.Companion.getClass();
        dataNode.initWith(reader, C1635950sZ4.LIZLLL);
    }
}
