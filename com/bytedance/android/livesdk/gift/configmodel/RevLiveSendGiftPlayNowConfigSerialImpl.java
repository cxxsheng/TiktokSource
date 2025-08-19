package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C1641880sid;
import X.InterfaceC1641840siZ;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class RevLiveSendGiftPlayNowConfigSerialImpl extends SerializableObjectBase<InterfaceC1641840siZ> implements InterfaceC1641840siZ, C07WH {
    public final List<Long> banGiftList;
    public final int consumeDuration;
    public final boolean enable;
    public final int failDuration;
    public final boolean remoteEnable;
    public final List<Long> remoteSupportGiftList;
    public final boolean sendLog;
    public final boolean sendTrace;
    public final List<Long> supportGiftList;

    public List<Long> getBanGiftList() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return (List) dataNode.get(C1641880sid.LJIIIIZZ, listEmptyList);
    }

    @Override // X.InterfaceC1641840siZ
    public int getConsumeDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return ((Integer) dataNode.get(C1641880sid.LJ, 120)).intValue();
    }

    @Override // X.InterfaceC1641840siZ
    public boolean getEnable() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return ((Boolean) dataNode.get(C1641880sid.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1641840siZ
    public int getFailDuration() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return ((Integer) dataNode.get(C1641880sid.LJFF, 120)).intValue();
    }

    public boolean getRemoteEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return ((Boolean) dataNode.get(C1641880sid.LJIIIZ, bool)).booleanValue();
    }

    public List<Long> getRemoteSupportGiftList() {
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return (List) dataNode.get(C1641880sid.LJII, listEmptyList);
    }

    @Override // X.InterfaceC1641840siZ
    public boolean getSendLog() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return ((Boolean) dataNode.get(C1641880sid.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1641840siZ
    public boolean getSendTrace() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return ((Boolean) dataNode.get(C1641880sid.LIZLLL, bool)).booleanValue();
    }

    public List<Long> getSupportGiftList() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(3780L, 2114L, 3483L, 5633L, 3200L, 3729L, 4339L, 6951L, 3836L, 781L, 6763L, 6252L, 4480L, 6533L, 5524L, 5701L, 511L, 7080L, 5831L, 6024L, 5664L, 4723L, 6517L, 7081L, 789L, 6963L, 4639L, 3876L, 3878L, 3877L);
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641840siZ.LLJLILLLLZIIL.getClass();
        return (List) dataNode.get(C1641880sid.LJI, listKmpListOf);
    }
}
