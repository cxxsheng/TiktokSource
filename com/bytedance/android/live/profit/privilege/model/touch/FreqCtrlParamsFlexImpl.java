package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C17U2;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class FreqCtrlParamsFlexImpl extends FlexModelBase<FreqCtrlParams> implements FreqCtrlParams, C07WH {
    public Long cur;
    public Long duration;
    public String key;
    public Long limit;
    public int strategy;

    public FreqCtrlParamsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(FreqCtrlParams.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public Long getCur() {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        return (Long) dataNode.get(C17U2.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public Long getDuration() {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        return (Long) dataNode.get(C17U2.LJFF, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public String getKey() {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        return (String) dataNode.get(C17U2.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public Long getLimit() {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        return (Long) dataNode.get(C17U2.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public int getStrategy() {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        return ((Integer) dataNode.get(C17U2.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public void setCur(Long l) {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        dataNode.set(C17U2.LJ, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public void setDuration(Long l) {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        dataNode.set(C17U2.LJFF, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public void setKey(String str) {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        dataNode.set(C17U2.LIZLLL, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public void setLimit(Long l) {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        dataNode.set(C17U2.LIZJ, l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FreqCtrlParamsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        dataNode.initWith(reader, C17U2.LJI);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.FreqCtrlParams
    public void setStrategy(int i) {
        FlexDataNode dataNode = getDataNode();
        FreqCtrlParams.Companion.getClass();
        dataNode.set(C17U2.LIZIZ, Integer.valueOf(i));
    }
}
