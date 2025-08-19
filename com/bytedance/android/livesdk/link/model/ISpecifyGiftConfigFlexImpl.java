package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW5;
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
public class ISpecifyGiftConfigFlexImpl extends FlexModelBase<ISpecifyGiftConfig> implements ISpecifyGiftConfig, C07WH {
    public List<Long> giftIds;
    public Map<Long, ? extends ISpecifyGiftDetail> giftMap;
    public String setUid;

    public ISpecifyGiftConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ISpecifyGiftConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig
    public List<Long> getGiftIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftConfig.Companion.getClass();
        return (List) dataNode.get(C0AW5.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig
    public Map<Long, ISpecifyGiftDetail> getGiftMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftConfig.Companion.getClass();
        return (Map) dataNode.get(C0AW5.LIZJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig
    public String getSetUid() {
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftConfig.Companion.getClass();
        Long l = (Long) dataNode.get(C0AW5.LIZLLL, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ISpecifyGiftConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftConfig.Companion.getClass();
        dataNode.initWith(reader, C0AW5.LJ);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig
    public void setGiftIds(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftConfig.Companion.getClass();
        dataNode.set(C0AW5.LIZIZ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig
    public void setGiftMap(Map<Long, ? extends ISpecifyGiftDetail> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftConfig.Companion.getClass();
        dataNode.set(C0AW5.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig
    public void setSetUid(String str) {
        Long lValueOf;
        if (str == null) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(Long.parseLong(str));
        }
        FlexDataNode dataNode = getDataNode();
        ISpecifyGiftConfig.Companion.getClass();
        dataNode.set(C0AW5.LIZLLL, lValueOf);
    }
}
