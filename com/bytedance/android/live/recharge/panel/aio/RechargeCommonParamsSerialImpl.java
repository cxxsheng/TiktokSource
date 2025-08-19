package com.bytedance.android.live.recharge.panel.aio;

import X.C07WH;
import X.C21169917mA;
import X.InterfaceC21153417jV;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RechargeCommonParamsSerialImpl extends SerializableObjectBase<InterfaceC21153417jV> implements InterfaceC21153417jV, C07WH {
    public String bioType;
    public String chargeReason;
    public String chargeScene;
    public String cjSdkVersion;
    public String liveType;
    public String payScene;
    public String roomType;

    public String getBioType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        return (String) dataNode.get(C21169917mA.LIZLLL, "");
    }

    public String getChargeReason() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        return (String) dataNode.get(C21169917mA.LIZJ, "");
    }

    public String getChargeScene() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        return (String) dataNode.get(C21169917mA.LIZIZ, "");
    }

    public String getCjSdkVersion() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        return (String) dataNode.get(C21169917mA.LJ, "");
    }

    public String getLiveType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        return (String) dataNode.get(C21169917mA.LJII, "");
    }

    public String getPayScene() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        return (String) dataNode.get(C21169917mA.LJI, "");
    }

    public String getRoomType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        return (String) dataNode.get(C21169917mA.LJFF, "");
    }

    @Override // X.InterfaceC21153417jV
    public void setBioType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        dataNode.set(C21169917mA.LIZLLL, value);
    }

    @Override // X.InterfaceC21153417jV
    public void setChargeReason(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        dataNode.set(C21169917mA.LIZJ, value);
    }

    @Override // X.InterfaceC21153417jV
    public void setChargeScene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        dataNode.set(C21169917mA.LIZIZ, value);
    }

    @Override // X.InterfaceC21153417jV
    public void setCjSdkVersion(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        dataNode.set(C21169917mA.LJ, value);
    }

    @Override // X.InterfaceC21153417jV
    public void setLiveType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        dataNode.set(C21169917mA.LJII, value);
    }

    @Override // X.InterfaceC21153417jV
    public void setPayScene(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        dataNode.set(C21169917mA.LJI, value);
    }

    @Override // X.InterfaceC21153417jV
    public void setRoomType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21153417jV.LJJLIIIJL.getClass();
        dataNode.set(C21169917mA.LJFF, value);
    }
}
