package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0ADO;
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
public class IGiftExtraListModelFlexImpl extends FlexModelBase<IGiftExtraListModel> implements IGiftExtraListModel, C07WH {
    public final List<IGiftExtraWrapper> giftExtras;
    public final Map<Long, IPageExtraWrapper> pageExtra;
    public final Map<String, IGiftSceneConfig> sceneConfigMap;

    public IGiftExtraListModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftExtraListModel.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExtraListModel, X.C0ADP
    public List<IGiftExtraWrapper> getGiftExtras() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IGiftExtraListModel.Companion.getClass();
        return (List) dataNode.get(C0ADO.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExtraListModel, X.C0ADP
    public Map<Long, IPageExtraWrapper> getPageExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGiftExtraListModel.Companion.getClass();
        return (Map) dataNode.get(C0ADO.LIZLLL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExtraListModel, X.C0ADP
    public Map<String, IGiftSceneConfig> getSceneConfigMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IGiftExtraListModel.Companion.getClass();
        return (Map) dataNode.get(C0ADO.LIZJ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftExtraListModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftExtraListModel.Companion.getClass();
        dataNode.initWith(reader, C0ADO.LJ);
    }
}
