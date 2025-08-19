package com.bytedance.android.live.profit.fansclub.backend;

import X.C07WH;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.fansclub.backend.IFansclubBadge;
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
public class IFansclubBadgeFlexImpl extends FlexModelBase<IFansclubBadge> implements IFansclubBadge, C07WH {
    public final Map<Long, IImageModel> icons;

    public IFansclubBadgeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFansclubBadge.class));
    }

    @Override // com.bytedance.android.live.profit.fansclub.backend.IFansclubBadge
    public Map<Long, IImageModel> getIcons() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IFansclubBadge.Companion.getClass();
        return (Map) dataNode.get(IFansclubBadge.Companion.LIZIZ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFansclubBadgeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IFansclubBadge.Companion.getClass();
        dataNode.initWith(reader, IFansclubBadge.Companion.LIZJ);
    }
}
