package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C260520A2t;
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
public class TouchPositionMetaFlexImpl extends FlexModelBase<TouchPositionMeta> implements TouchPositionMeta, C07WH {
    public Long duration;
    public List<? extends FreqCtrlParams> freqCtrlParamsList;
    public Long id;
    public Long metaId;
    public int position;
    public Long priority;
    public List<? extends RefreshParams> refreshParamsList;
    public Long template;

    public TouchPositionMetaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(TouchPositionMeta.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public Long getDuration() {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return (Long) dataNode.get(C260520A2t.LJI, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public List<FreqCtrlParams> getFreqCtrlParamsList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return (List) dataNode.get(C260520A2t.LJFF, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public Long getId() {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return (Long) dataNode.get(C260520A2t.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public Long getMetaId() {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return (Long) dataNode.get(C260520A2t.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public int getPosition() {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return ((Integer) dataNode.get(C260520A2t.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public Long getPriority() {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return (Long) dataNode.get(C260520A2t.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public List<RefreshParams> getRefreshParamsList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return (List) dataNode.get(C260520A2t.LJII, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public Long getTemplate() {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        return (Long) dataNode.get(C260520A2t.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setDuration(Long l) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LJI, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setFreqCtrlParamsList(List<? extends FreqCtrlParams> list) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LJFF, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setId(Long l) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LIZIZ, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setMetaId(Long l) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LIZJ, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setPriority(Long l) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LJIIIIZZ, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setRefreshParamsList(List<? extends RefreshParams> list) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LJII, list);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setTemplate(Long l) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LJ, l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TouchPositionMetaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.initWith(reader, C260520A2t.LJIIIZ);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.TouchPositionMeta
    public void setPosition(int i) {
        FlexDataNode dataNode = getDataNode();
        TouchPositionMeta.Companion.getClass();
        dataNode.set(C260520A2t.LIZLLL, Integer.valueOf(i));
    }
}
