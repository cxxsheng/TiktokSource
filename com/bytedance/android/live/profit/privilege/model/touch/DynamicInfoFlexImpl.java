package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C21207017s9;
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
/* loaded from: classes39.dex */
public class DynamicInfoFlexImpl extends FlexModelBase<DynamicInfo> implements DynamicInfo, C07WH {
    public Long durationMs;
    public Long showAfterTimeMs;
    public List<? extends RichText> text;

    public DynamicInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DynamicInfo.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DynamicInfo
    public Long getDurationMs() {
        FlexDataNode dataNode = getDataNode();
        DynamicInfo.Companion.getClass();
        return (Long) dataNode.get(C21207017s9.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DynamicInfo
    public Long getShowAfterTimeMs() {
        FlexDataNode dataNode = getDataNode();
        DynamicInfo.Companion.getClass();
        return (Long) dataNode.get(C21207017s9.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DynamicInfo
    public List<RichText> getText() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        DynamicInfo.Companion.getClass();
        return (List) dataNode.get(C21207017s9.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DynamicInfo
    public void setDurationMs(Long l) {
        FlexDataNode dataNode = getDataNode();
        DynamicInfo.Companion.getClass();
        dataNode.set(C21207017s9.LIZLLL, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DynamicInfo
    public void setShowAfterTimeMs(Long l) {
        FlexDataNode dataNode = getDataNode();
        DynamicInfo.Companion.getClass();
        dataNode.set(C21207017s9.LIZIZ, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.DynamicInfo
    public void setText(List<? extends RichText> list) {
        FlexDataNode dataNode = getDataNode();
        DynamicInfo.Companion.getClass();
        dataNode.set(C21207017s9.LIZJ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DynamicInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        DynamicInfo.Companion.getClass();
        dataNode.initWith(reader, C21207017s9.LJ);
    }
}
