package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17H1;
import X.C17H4;
import X.C17H5;
import X.C17H6;
import X.C17T9;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkPerformanceSettingSerialImpl extends SerializableObjectBase<C17H1> implements C17H1, C07WH {
    public final boolean basedDegradeEnable;
    public final float cpuThreshold;
    public final boolean degradeEnable;
    public final boolean effectDegradeEnable;
    public final boolean enable;
    public final C17H6 foreConConfig;
    public CachedModelProperty<C17H6> foreConConfigDelegate;
    public final long foreMonitorDelay;
    public final float fpsThreshold;
    public final boolean imDegradeEnable;
    public final boolean isForceDegrade;
    public final long memThreshold;
    public final boolean mixDegradeEnable;
    public final long monitorDelay;
    public final long reportSampleCountAnchor;
    public final long reportSampleCountAudience;
    public final C17H5 residentConfig;
    public CachedModelProperty<C17H5> residentConfigDelegate;
    public final C17H4 sceneConfig;
    public CachedModelProperty<C17H4> sceneConfigDelegate;
    public final float uiFpsThreshold;

    @Override // X.C17H1
    public C17H6 getForeConConfig() {
        return this.foreConConfigDelegate.getValue();
    }

    @Override // X.C17H1
    public C17H5 getResidentConfig() {
        return this.residentConfigDelegate.getValue();
    }

    @Override // X.C17H1
    public C17H4 getSceneConfig() {
        return this.sceneConfigDelegate.getValue();
    }

    @Override // X.C17H1
    public boolean getBasedDegradeEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Boolean) dataNode.get(C17T9.LJ, bool)).booleanValue();
    }

    @Override // X.C17H1
    public float getCpuThreshold() {
        Float fValueOf = Float.valueOf(0.35f);
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Float) dataNode.get(C17T9.LJIIJ, fValueOf)).floatValue();
    }

    @Override // X.C17H1
    public boolean getDegradeEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Boolean) dataNode.get(C17T9.LIZJ, bool)).booleanValue();
    }

    @Override // X.C17H1
    public boolean getEffectDegradeEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Boolean) dataNode.get(C17T9.LJI, bool)).booleanValue();
    }

    @Override // X.C17H1
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Boolean) dataNode.get(C17T9.LIZIZ, bool)).booleanValue();
    }

    @Override // X.C17H1
    public long getForeMonitorDelay() {
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Long) dataNode.get(C17T9.LJIIIZ, 200L)).longValue();
    }

    @Override // X.C17H1
    public float getFpsThreshold() {
        Float fValueOf = Float.valueOf(10.0f);
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Float) dataNode.get(C17T9.LJIIL, fValueOf)).floatValue();
    }

    @Override // X.C17H1
    public boolean getImDegradeEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Boolean) dataNode.get(C17T9.LJII, bool)).booleanValue();
    }

    @Override // X.C17H1
    public long getMemThreshold() {
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Long) dataNode.get(C17T9.LJIIJJI, 1750L)).longValue();
    }

    @Override // X.C17H1
    public boolean getMixDegradeEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Boolean) dataNode.get(C17T9.LJFF, bool)).booleanValue();
    }

    @Override // X.C17H1
    public long getMonitorDelay() {
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Long) dataNode.get(C17T9.LJIIIIZZ, 1000L)).longValue();
    }

    @Override // X.C17H1
    public long getReportSampleCountAnchor() {
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Long) dataNode.get(C17T9.LJIILL, 0L)).longValue();
    }

    @Override // X.C17H1
    public long getReportSampleCountAudience() {
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Long) dataNode.get(C17T9.LJIILJJIL, 0L)).longValue();
    }

    @Override // X.C17H1
    public float getUiFpsThreshold() {
        Float fValueOf = Float.valueOf(50.0f);
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Float) dataNode.get(C17T9.LJIILIIL, fValueOf)).floatValue();
    }

    @Override // X.C17H1
    public boolean isForceDegrade() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        C17H1.LJLZ.getClass();
        return ((Boolean) dataNode.get(C17T9.LIZLLL, bool)).booleanValue();
    }

    public LinkPerformanceSettingSerialImpl() {
        C17H1.LJLZ.getClass();
        this.residentConfigDelegate = new CachedModelProperty<>(getDataNode(), C17T9.LJIILLIIL, null);
        this.foreConConfigDelegate = new CachedModelProperty<>(getDataNode(), C17T9.LJIIZILJ, null);
        this.sceneConfigDelegate = new CachedModelProperty<>(getDataNode(), C17T9.LJIJ, null);
    }
}
