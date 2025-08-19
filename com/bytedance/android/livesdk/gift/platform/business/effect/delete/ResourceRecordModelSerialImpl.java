package com.bytedance.android.livesdk.gift.platform.business.effect.delete;

import X.C07WH;
import X.C21127717fM;
import X.C946800adX;
import X.InterfaceC21127417fJ;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ResourceRecordModelSerialImpl extends SerializableObjectBase<InterfaceC21127417fJ> implements InterfaceC21127417fJ, C07WH {
    public long assetId;
    public long keepALiveTime;
    public long lastUsedTime;
    public String md5;
    public long size;

    @Override // X.InterfaceC21127417fJ
    public long getAssetId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        return ((Long) dataNode.get(C21127717fM.LJ, 0L)).longValue();
    }

    @Override // X.InterfaceC21127417fJ
    public long getKeepALiveTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        return ((Long) dataNode.get(C21127717fM.LJFF, 0L)).longValue();
    }

    @Override // X.InterfaceC21127417fJ
    public String getMd5() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        return (String) dataNode.get(C21127717fM.LIZLLL, "");
    }

    @Override // X.InterfaceC21127417fJ
    public long getSize() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        return ((Long) dataNode.get(C21127717fM.LIZJ, 0L)).longValue();
    }

    @Override // X.InterfaceC21127417fJ
    public long getLastUsedTime() {
        Long lValueOf = Long.valueOf(C946800adX.LIZIZ() / 1000);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        return ((Long) dataNode.get(C21127717fM.LIZIZ, lValueOf)).longValue();
    }

    @Override // X.InterfaceC21127417fJ
    public void setAssetId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        dataNode.set(C21127717fM.LJ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21127417fJ
    public void setKeepALiveTime(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        dataNode.set(C21127717fM.LJFF, Long.valueOf(j));
    }

    @Override // X.InterfaceC21127417fJ
    public void setLastUsedTime(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        dataNode.set(C21127717fM.LIZIZ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21127417fJ
    public void setMd5(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        dataNode.set(C21127717fM.LIZLLL, value);
    }

    @Override // X.InterfaceC21127417fJ
    public void setSize(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21127417fJ.LLLFFI.getClass();
        dataNode.set(C21127717fM.LIZJ, Long.valueOf(j));
    }
}
