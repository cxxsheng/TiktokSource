package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWI;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAutoMatchInfoPanelFlexImpl extends FlexModelBase<IAutoMatchInfoPanel> implements IAutoMatchInfoPanel, C07WH {
    public long accelerateLimit;
    public IAutoMatchInfoConfigPanel config;
    public NullableCachedModelProperty<IAutoMatchInfoConfigPanel> configDelegate;
    public long defaultWaitLimit;
    public String mainTitle;
    public String subTitle;
    public long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel
    public IAutoMatchInfoConfigPanel getConfig() {
        return this.configDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel
    public void setConfig(IAutoMatchInfoConfigPanel iAutoMatchInfoConfigPanel) {
        this.configDelegate.setValue(iAutoMatchInfoConfigPanel);
    }

    public IAutoMatchInfoPanelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAutoMatchInfoPanel.class));
        IAutoMatchInfoPanel.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWI.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel, X.InterfaceC20983916xG
    public long getAccelerateLimit() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        return ((Long) dataNode.get(C0AWI.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel, X.InterfaceC20983916xG
    public long getDefaultWaitLimit() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        return ((Long) dataNode.get(C0AWI.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel, X.InterfaceC20983916xG
    public String getMainTitle() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        return (String) dataNode.get(C0AWI.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel, X.InterfaceC20983916xG
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        return (String) dataNode.get(C0AWI.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel, X.InterfaceC20983916xG
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        return ((Long) dataNode.get(C0AWI.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel
    public void setAccelerateLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        dataNode.set(C0AWI.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel
    public void setDefaultWaitLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        dataNode.set(C0AWI.LJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel
    public void setMainTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        dataNode.set(C0AWI.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel
    public void setSubTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        dataNode.set(C0AWI.LIZLLL, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAutoMatchInfoPanel, X.InterfaceC20983916xG
    public void setWaitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IAutoMatchInfoPanel.Companion.getClass();
        dataNode.set(C0AWI.LJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAutoMatchInfoPanelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAutoMatchInfoPanel.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWI.LIZIZ, null);
        getDataNode().initWith(reader, C0AWI.LJII);
    }
}
