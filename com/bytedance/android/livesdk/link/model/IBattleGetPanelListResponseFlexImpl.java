package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268040AVr;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleGetPanelListResponseFlexImpl extends FlexModelBase<IBattleGetPanelListResponse> implements IBattleGetPanelListResponse, C07WH {
    public final IBattleGetPanelAutoMatchInfo autoMatchInfo;
    public NullableCachedModelProperty<IBattleGetPanelAutoMatchInfo> autoMatchInfoDelegate;
    public final List<String> cannotPkAnchorIds;
    public String customEntranceTag;
    public final List<IBattlePanel> list;
    public final int pkCheckState;
    public int selectTabType;
    public final boolean selfDataSwitch;
    public List<? extends IPanelTab> tabList;

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public IBattleGetPanelAutoMatchInfo getAutoMatchInfo() {
        return this.autoMatchInfoDelegate.getValue();
    }

    public IBattleGetPanelListResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleGetPanelListResponse.class));
        IBattleGetPanelListResponse.Companion.getClass();
        this.autoMatchInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268040AVr.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public String getCustomEntranceTag() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        return (String) dataNode.get(C268040AVr.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public List<IBattlePanel> getList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        return (List) dataNode.get(C268040AVr.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public int getPkCheckState() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        return ((Integer) dataNode.get(C268040AVr.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public int getSelectTabType() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        return ((Integer) dataNode.get(C268040AVr.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public boolean getSelfDataSwitch() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        return ((Boolean) dataNode.get(C268040AVr.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public List<IPanelTab> getTabList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        return (List) dataNode.get(C268040AVr.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public List<String> getCannotPkAnchorIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        List list = (List) dataNode.get(C268040AVr.LJIIIIZZ, arrayList);
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().toString());
        }
        return arrayList2;
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public void setTabList(List<? extends IPanelTab> list) {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        dataNode.set(C268040AVr.LJFF, list);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public void setCustomEntranceTag(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        dataNode.set(C268040AVr.LJI, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelListResponse
    public void setSelectTabType(int i) {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelListResponse.Companion.getClass();
        dataNode.set(C268040AVr.LJII, Integer.valueOf(i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleGetPanelListResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleGetPanelListResponse.Companion.getClass();
        this.autoMatchInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C268040AVr.LJ, null);
        getDataNode().initWith(reader, C268040AVr.LJIIIZ);
    }
}
