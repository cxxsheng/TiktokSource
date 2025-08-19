package com.bytedance.android.live.revlink.impl.settings.live.model;

import X.C07WH;
import X.C17UN;
import X.InterfaceC20879116gM;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLinkSeiBackupOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20879116gM> implements InterfaceC20879116gM, C07WH {
    public final boolean closedChannelOpt;
    public final boolean multiBackupFirstSeiOpt;
    public final boolean pkBackupFirstSeiOpt;
    public final boolean seiLoadRefactor;
    public final int seiVerMaxCount;
    public final boolean skipCheckOpt;
    public final int switchSceneSkipCheckTime;
    public final boolean unloadMultiBySeiVer;
    public final boolean unloadMultiBySource;
    public final boolean unloadPkBySeiVer;
    public final boolean unloadPkBySource;

    @Override // X.InterfaceC20879116gM
    public boolean getClosedChannelOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getMultiBackupFirstSeiOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LJII, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getPkBackupFirstSeiOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getSeiLoadRefactor() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public int getSeiVerMaxCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Integer) dataNode.get(C17UN.LJ, 5)).intValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getSkipCheckOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public int getSwitchSceneSkipCheckTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Integer) dataNode.get(C17UN.LJFF, 15000)).intValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getUnloadMultiBySeiVer() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LJIIIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getUnloadMultiBySource() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LJIIJJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getUnloadPkBySeiVer() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LJIIIIZZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879116gM
    public boolean getUnloadPkBySource() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879116gM.LLIILII.getClass();
        return ((Boolean) dataNode.get(C17UN.LJIIJ, bool)).booleanValue();
    }
}
