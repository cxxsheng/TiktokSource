package com.bytedance.android.live.revlink.impl.settings.live.model;

import X.C07WH;
import X.C17UO;
import X.InterfaceC20972716vS;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevlinkAudioAbnormalCheckOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20972716vS> implements InterfaceC20972716vS, C07WH {
    public final int abnormalAudioReviewCheckWindow;
    public final int abnormalAudioReviewThreshold;
    public final boolean activeDetectAbnormalReasonEnable;
    public final int diagnosisDuration;
    public final int diagnosisLoopCallbackTime;
    public final boolean enable;
    public final List<String> excludeStrList;
    public final boolean experienceAbnormalReasonEnable;
    public final List<String> noVolumeStrList;
    public final int sameToastGapDuration;
    public final int toastGapDuration;
    public final List<String> volumeLowStrList;

    @Override // X.InterfaceC20972716vS
    public int getAbnormalAudioReviewCheckWindow() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Integer) dataNode.get(C17UO.LIZJ, 5)).intValue();
    }

    @Override // X.InterfaceC20972716vS
    public int getAbnormalAudioReviewThreshold() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Integer) dataNode.get(C17UO.LIZLLL, 1)).intValue();
    }

    @Override // X.InterfaceC20972716vS
    public boolean getActiveDetectAbnormalReasonEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Boolean) dataNode.get(C17UO.LJIIL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20972716vS
    public int getDiagnosisDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Integer) dataNode.get(C17UO.LJFF, 6)).intValue();
    }

    @Override // X.InterfaceC20972716vS
    public int getDiagnosisLoopCallbackTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Integer) dataNode.get(C17UO.LJ, 2)).intValue();
    }

    @Override // X.InterfaceC20972716vS
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Boolean) dataNode.get(C17UO.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20972716vS
    public boolean getExperienceAbnormalReasonEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Boolean) dataNode.get(C17UO.LJIIIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20972716vS
    public int getSameToastGapDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Integer) dataNode.get(C17UO.LJIIJJI, 120)).intValue();
    }

    @Override // X.InterfaceC20972716vS
    public int getToastGapDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return ((Integer) dataNode.get(C17UO.LJIIJ, 60)).intValue();
    }

    @Override // X.InterfaceC20972716vS
    public List<String> getNoVolumeStrList() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf("没声音", "听不见", "听不到", "没有声音", "没声", "没有游戏音", "没有游戏声", "没人声", "对面听不到", "没有人声");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return (List) dataNode.get(C17UO.LJI, listKmpListOf);
    }

    @Override // X.InterfaceC20972716vS
    public List<String> getVolumeLowStrList() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf("听不清", "听不太清", "声太小", "声音太小", "声非常小", "声音非常小", "声音小", "声小", "声音特别小", "声特别小");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return (List) dataNode.get(C17UO.LJII, listKmpListOf);
    }

    @Override // X.InterfaceC20972716vS
    public List<String> getExcludeStrList() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf("没有声音的烟火", "空谷回声", "没声没息", "没声卡", "好声音小", "小声", "声音小点", "小点声", "卡麦酱", "没杂音", "没有杂音", "装听不见", "装听不到", "解决的声音问题", "解决声音问题", "吐字不清晰", "退出重进", "对上", "没延迟", "没有延迟", "口号", "不串音", "串音符");
        FlexDataNode dataNode = getDataNode();
        InterfaceC20972716vS.LLIIZ.getClass();
        return (List) dataNode.get(C17UO.LJIIIIZZ, listKmpListOf);
    }
}
