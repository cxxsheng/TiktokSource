package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import X.C21086717Xa;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IActivityCardFlexImpl extends FlexModelBase<IActivityCard> implements IActivityCard, C07WH {
    public final Map<String, String> extra;
    public final String iconUrl;
    public final String jumpSchema;
    public final String subTitle;
    public final String title;
    public final Long type;

    public IActivityCardFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IActivityCard.class));
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IActivityCard
    public Map<String, String> getExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IActivityCard.Companion.getClass();
        return (Map) dataNode.get(C21086717Xa.LJI, linkedHashMap);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IActivityCard
    public String getIconUrl() {
        FlexDataNode dataNode = getDataNode();
        IActivityCard.Companion.getClass();
        return (String) dataNode.get(C21086717Xa.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IActivityCard
    public String getJumpSchema() {
        FlexDataNode dataNode = getDataNode();
        IActivityCard.Companion.getClass();
        return (String) dataNode.get(C21086717Xa.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IActivityCard
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IActivityCard.Companion.getClass();
        return (String) dataNode.get(C21086717Xa.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IActivityCard
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IActivityCard.Companion.getClass();
        return (String) dataNode.get(C21086717Xa.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IActivityCard
    public Long getType() {
        FlexDataNode dataNode = getDataNode();
        IActivityCard.Companion.getClass();
        return (Long) dataNode.get(C21086717Xa.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IActivityCardFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IActivityCard.Companion.getClass();
        dataNode.initWith(reader, C21086717Xa.LJII);
    }
}
