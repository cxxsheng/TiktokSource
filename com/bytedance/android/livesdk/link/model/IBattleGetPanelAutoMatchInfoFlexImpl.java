package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AWJ;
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
public class IBattleGetPanelAutoMatchInfoFlexImpl extends FlexModelBase<IBattleGetPanelAutoMatchInfo> implements IBattleGetPanelAutoMatchInfo, C07WH {
    public long accelerateLimit;
    public IBattleGetPanelAutoMatchInfoConfig config;
    public NullableCachedModelProperty<IBattleGetPanelAutoMatchInfoConfig> configDelegate;
    public long defaultWaitLimit;
    public String mainTitle;
    public String subTitle;
    public long waitSec;

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo, X.InterfaceC20984416xL
    public IBattleGetPanelAutoMatchInfoConfig getConfig() {
        return this.configDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo
    public void setConfig(IBattleGetPanelAutoMatchInfoConfig iBattleGetPanelAutoMatchInfoConfig) {
        this.configDelegate.setValue(iBattleGetPanelAutoMatchInfoConfig);
    }

    public IBattleGetPanelAutoMatchInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleGetPanelAutoMatchInfo.class));
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWJ.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo, X.InterfaceC20983916xG
    public long getAccelerateLimit() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWJ.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo, X.InterfaceC20983916xG
    public long getDefaultWaitLimit() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWJ.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo, X.InterfaceC20983916xG
    public String getMainTitle() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        return (String) dataNode.get(C0AWJ.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo, X.InterfaceC20983916xG
    public String getSubTitle() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        return (String) dataNode.get(C0AWJ.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo, X.InterfaceC20983916xG
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AWJ.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo
    public void setAccelerateLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWJ.LJFF, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo
    public void setDefaultWaitLimit(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWJ.LJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo
    public void setMainTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWJ.LIZJ, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo
    public void setSubTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWJ.LIZLLL, value);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleGetPanelAutoMatchInfo, X.InterfaceC20983916xG
    public void setWaitSec(long j) {
        FlexDataNode dataNode = getDataNode();
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        dataNode.set(C0AWJ.LJ, Long.valueOf(j));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleGetPanelAutoMatchInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleGetPanelAutoMatchInfo.Companion.getClass();
        this.configDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AWJ.LIZIZ, null);
        getDataNode().initWith(reader, C0AWJ.LJII);
    }
}
