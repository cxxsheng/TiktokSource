package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C21142117hg;
import X.C21248617yr;
import X.InterfaceC21127517fK;
import X.InterfaceC21141917he;
import X.InterfaceC21142017hf;
import X.InterfaceC21142417hj;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class CleanStrategyConfigSerialImpl extends SerializableObjectBase<InterfaceC21141917he> implements InterfaceC21141917he, C07WH {
    public final long assetExpireDuration;
    public final List<String> assetPoolNotAddBlackList;
    public final InterfaceC21127517fK cleanWhiteConfig;
    public CachedModelProperty<InterfaceC21127517fK> cleanWhiteConfigDelegate;
    public final boolean diffCleanEnable;
    public final InterfaceC21127517fK downloadBlackConfig;
    public CachedModelProperty<InterfaceC21127517fK> downloadBlackConfigDelegate;
    public final InterfaceC21142417hj effectApiAddParam;
    public CachedModelProperty<InterfaceC21142417hj> effectApiAddParamDelegate;
    public final boolean enable;
    public final Map<String, InterfaceC21142017hf> poolConfig;
    public final long relatedPoolCheckInterval;

    @Override // X.InterfaceC21141917he
    public InterfaceC21127517fK getCleanWhiteConfig() {
        return this.cleanWhiteConfigDelegate.getValue();
    }

    @Override // X.InterfaceC21141917he
    public InterfaceC21127517fK getDownloadBlackConfig() {
        return this.downloadBlackConfigDelegate.getValue();
    }

    @Override // X.InterfaceC21141917he
    public InterfaceC21142417hj getEffectApiAddParam() {
        return this.effectApiAddParamDelegate.getValue();
    }

    @Override // X.InterfaceC21141917he
    public long getAssetExpireDuration() {
        Long lValueOf = Long.valueOf(60);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21141917he.LLJJJJ.getClass();
        return ((Long) dataNode.get(C21142117hg.LJFF, lValueOf)).longValue();
    }

    @Override // X.InterfaceC21141917he
    public List<String> getAssetPoolNotAddBlackList() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new String[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21141917he.LLJJJJ.getClass();
        return (List) dataNode.get(C21142117hg.LJIIIZ, listKmpListOf);
    }

    @Override // X.InterfaceC21141917he
    public boolean getDiffCleanEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21141917he.LLJJJJ.getClass();
        return ((Boolean) dataNode.get(C21142117hg.LJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC21141917he
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21141917he.LLJJJJ.getClass();
        return ((Boolean) dataNode.get(C21142117hg.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC21141917he
    public Map<String, InterfaceC21142017hf> getPoolConfig() {
        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21141917he.LLJJJJ.getClass();
        return (Map) dataNode.get(C21142117hg.LIZJ, mapEmptyMap);
    }

    @Override // X.InterfaceC21141917he
    public long getRelatedPoolCheckInterval() {
        Long lValueOf = Long.valueOf(60);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21141917he.LLJJJJ.getClass();
        return ((Long) dataNode.get(C21142117hg.LJIIIIZZ, lValueOf)).longValue();
    }

    public CleanStrategyConfigSerialImpl() {
        InterfaceC21141917he.LLJJJJ.getClass();
        this.downloadBlackConfigDelegate = new CachedModelProperty<>(getDataNode(), C21142117hg.LIZLLL, C21248617yr.LIZLLL(InterfaceC21127517fK.class));
        this.cleanWhiteConfigDelegate = new CachedModelProperty<>(getDataNode(), C21142117hg.LJ, C21248617yr.LIZLLL(InterfaceC21127517fK.class));
        this.effectApiAddParamDelegate = new CachedModelProperty<>(getDataNode(), C21142117hg.LJII, C21248617yr.LIZLLL(InterfaceC21142417hj.class));
    }
}
