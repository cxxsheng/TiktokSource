package com.bytedance.android.live.profit.privilege.model.touch;

import X.C07WH;
import X.C21208117sK;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ProgressBarFlexImpl extends FlexModelBase<ProgressBar> implements ProgressBar, C07WH {
    public String color;
    public String currentvalue;
    public Long progressRate;
    public String targetvalue;

    public ProgressBarFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ProgressBar.class));
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public String getColor() {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        return (String) dataNode.get(C21208117sK.LJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public String getCurrentvalue() {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        return (String) dataNode.get(C21208117sK.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public Long getProgressRate() {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        return (Long) dataNode.get(C21208117sK.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public String getTargetvalue() {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        return (String) dataNode.get(C21208117sK.LIZJ, null);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public void setColor(String str) {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        dataNode.set(C21208117sK.LJ, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public void setCurrentvalue(String str) {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        dataNode.set(C21208117sK.LIZIZ, str);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public void setProgressRate(Long l) {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        dataNode.set(C21208117sK.LIZLLL, l);
    }

    @Override // com.bytedance.android.live.profit.privilege.model.touch.ProgressBar
    public void setTargetvalue(String str) {
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        dataNode.set(C21208117sK.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProgressBarFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ProgressBar.Companion.getClass();
        dataNode.initWith(reader, C21208117sK.LJFF);
    }
}
