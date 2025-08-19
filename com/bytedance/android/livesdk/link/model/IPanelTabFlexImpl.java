package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268050AVs;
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
public class IPanelTabFlexImpl extends FlexModelBase<IPanelTab> implements IPanelTab, C07WH {
    public final List<IBattlePanel> list;
    public final String tabName;
    public final String tagText;
    public final long tagVersion;

    public IPanelTabFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPanelTab.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTab
    public List<IBattlePanel> getList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IPanelTab.Companion.getClass();
        return (List) dataNode.get(C268050AVs.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTab
    public String getTabName() {
        FlexDataNode dataNode = getDataNode();
        IPanelTab.Companion.getClass();
        return (String) dataNode.get(C268050AVs.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTab
    public String getTagText() {
        FlexDataNode dataNode = getDataNode();
        IPanelTab.Companion.getClass();
        return (String) dataNode.get(C268050AVs.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTab
    public long getTagVersion() {
        FlexDataNode dataNode = getDataNode();
        IPanelTab.Companion.getClass();
        return ((Long) dataNode.get(C268050AVs.LJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPanelTabFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPanelTab.Companion.getClass();
        dataNode.initWith(reader, C268050AVs.LJFF);
    }
}
