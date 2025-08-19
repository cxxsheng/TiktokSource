package com.bytedance.android.live.revlink.impl.config;

import X.C07WH;
import X.C17TA;
import X.InterfaceC20998016zX;
import X.InterfaceC20998116zY;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import java.util.Map;
import kotlin.Pair;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LinkPushDegradeSettingSerialImpl extends SerializableObjectBase<InterfaceC20998016zX> implements InterfaceC20998016zX, C07WH {
    public final Map<Integer, InterfaceC20998116zY> configs;
    public final boolean enable;
    public final boolean force;
    public final boolean liveCoreCapEnable;
    public final int liveCoreCapMaxH;
    public final float liveCoreCapMaxRatio;
    public final int liveCoreCapMaxW;
    public final float liveCoreCapMinRatio;
    public final Map<Integer, InterfaceC20998116zY> liveCoreConfigs;

    @Override // X.InterfaceC20998016zX
    public Map<Integer, InterfaceC20998116zY> getConfigs() {
        Map mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return (Map) dataNode.get(C17TA.LIZLLL, mapKmpMapOf);
    }

    @Override // X.InterfaceC20998016zX
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return ((Boolean) dataNode.get(C17TA.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20998016zX
    public boolean getForce() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return ((Boolean) dataNode.get(C17TA.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20998016zX
    public boolean getLiveCoreCapEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return ((Boolean) dataNode.get(C17TA.LJFF, bool)).booleanValue();
    }

    public int getLiveCoreCapMaxH() {
        Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return ((Integer) dataNode.get(C17TA.LJIIIZ, numValueOf)).intValue();
    }

    @Override // X.InterfaceC20998016zX
    public float getLiveCoreCapMaxRatio() {
        Float fValueOf = Float.valueOf(1.81f);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return ((Float) dataNode.get(C17TA.LJII, fValueOf)).floatValue();
    }

    public int getLiveCoreCapMaxW() {
        Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return ((Integer) dataNode.get(C17TA.LJIIIIZZ, numValueOf)).intValue();
    }

    @Override // X.InterfaceC20998016zX
    public float getLiveCoreCapMinRatio() {
        Float fValueOf = Float.valueOf(1.75f);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return ((Float) dataNode.get(C17TA.LJI, fValueOf)).floatValue();
    }

    @Override // X.InterfaceC20998016zX
    public Map<Integer, InterfaceC20998116zY> getLiveCoreConfigs() {
        Map mapKmpMapOf = MapKt.kmpMapOf(new Pair[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20998016zX.LJZL.getClass();
        return (Map) dataNode.get(C17TA.LJ, mapKmpMapOf);
    }
}
