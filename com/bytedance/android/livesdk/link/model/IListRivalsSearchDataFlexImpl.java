package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWU;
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
public class IListRivalsSearchDataFlexImpl extends FlexModelBase<IListRivalsSearchData> implements IListRivalsSearchData, C07WH {
    public final IBattleActivityPKConfig activityPKConfig;
    public NullableCachedModelProperty<IBattleActivityPKConfig> activityPKConfigDelegate;
    public final List<IRivalsSearchAnchorInfo> anchorInfo;
    public final boolean hasMore;
    public final String searchId;

    @Override // com.bytedance.android.livesdk.link.model.IListRivalsSearchData
    public IBattleActivityPKConfig getActivityPKConfig() {
        return this.activityPKConfigDelegate.getValue();
    }

    public IListRivalsSearchDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IListRivalsSearchData.class));
        IListRivalsSearchData.Companion.getClass();
        this.activityPKConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWU.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IListRivalsSearchData
    public List<IRivalsSearchAnchorInfo> getAnchorInfo() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IListRivalsSearchData.Companion.getClass();
        return (List) dataNode.get(C0AWU.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IListRivalsSearchData
    public boolean getHasMore() {
        FlexDataNode dataNode = getDataNode();
        IListRivalsSearchData.Companion.getClass();
        return ((Boolean) dataNode.get(C0AWU.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IListRivalsSearchData
    public String getSearchId() {
        FlexDataNode dataNode = getDataNode();
        IListRivalsSearchData.Companion.getClass();
        return (String) dataNode.get(C0AWU.LIZLLL, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IListRivalsSearchDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IListRivalsSearchData.Companion.getClass();
        this.activityPKConfigDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWU.LJ, null);
        getDataNode().initWith(reader, C0AWU.LJFF);
    }
}
