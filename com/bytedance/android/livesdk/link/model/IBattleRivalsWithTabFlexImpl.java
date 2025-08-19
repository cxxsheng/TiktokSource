package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268000AVn;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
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
public class IBattleRivalsWithTabFlexImpl extends FlexModelBase<IBattleRivalsWithTab> implements IBattleRivalsWithTab, C07WH {
    public final int defaultGroup;
    public Map<Long, ? extends IGroupRivals> groupRivals;
    public final List<IBattleRival> rivals;
    public final String subRecommendTitle;
    public final IBattleRivalTab tab;
    public NullableCachedModelProperty<IBattleRivalTab> tabDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab
    public IBattleRivalTab getTab() {
        return this.tabDelegate.getValue();
    }

    public IBattleRivalsWithTabFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRivalsWithTab.class));
        IBattleRivalsWithTab.Companion.getClass();
        this.tabDelegate = new NullableCachedModelProperty<>(getDataNode(), C268000AVn.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab
    public int getDefaultGroup() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalsWithTab.Companion.getClass();
        return ((Integer) dataNode.get(C268000AVn.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab
    public Map<Long, IGroupRivals> getGroupRivals() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IBattleRivalsWithTab.Companion.getClass();
        Map<Long, IGroupRivals> map = (Map) dataNode.get(C268000AVn.LIZLLL, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab
    public List<IBattleRival> getRivals() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleRivalsWithTab.Companion.getClass();
        return (List) dataNode.get(C268000AVn.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab
    public String getSubRecommendTitle() {
        FlexDataNode dataNode = getDataNode();
        IBattleRivalsWithTab.Companion.getClass();
        return (String) dataNode.get(C268000AVn.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalsWithTab
    public void setGroupRivals(Map<Long, ? extends IGroupRivals> map) {
        if (map == null) {
            map = null;
        }
        FlexDataNode dataNode = getDataNode();
        IBattleRivalsWithTab.Companion.getClass();
        dataNode.set(C268000AVn.LIZLLL, map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRivalsWithTabFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleRivalsWithTab.Companion.getClass();
        this.tabDelegate = new NullableCachedModelProperty<>(getDataNode(), C268000AVn.LIZJ, null);
        getDataNode().initWith(reader, C268000AVn.LJI);
    }
}
