package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267900AVd;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPkSubTabFlexImpl extends FlexModelBase<IPkSubTab> implements IPkSubTab, C07WH {
    public final List<IPanelArea> areas;
    public final IPkSubTabKey key;
    public NullableCachedModelProperty<IPkSubTabKey> keyDelegate;
    public final String name;
    public final boolean selected;
    public final String trackingInfo;

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTab
    public IPkSubTabKey getKey() {
        return this.keyDelegate.getValue();
    }

    public IPkSubTabFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkSubTab.class));
        IPkSubTab.Companion.getClass();
        this.keyDelegate = new NullableCachedModelProperty<>(getDataNode(), C267900AVd.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTab
    public List<IPanelArea> getAreas() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IPkSubTab.Companion.getClass();
        return (List) dataNode.get(C267900AVd.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTab
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTab.Companion.getClass();
        return (String) dataNode.get(C267900AVd.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTab
    public boolean getSelected() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTab.Companion.getClass();
        return ((Boolean) dataNode.get(C267900AVd.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkSubTab
    public String getTrackingInfo() {
        FlexDataNode dataNode = getDataNode();
        IPkSubTab.Companion.getClass();
        return (String) dataNode.get(C267900AVd.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkSubTabFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPkSubTab.Companion.getClass();
        this.keyDelegate = new NullableCachedModelProperty<>(getDataNode(), C267900AVd.LIZLLL, null);
        getDataNode().initWith(reader, C267900AVd.LJI);
    }
}
