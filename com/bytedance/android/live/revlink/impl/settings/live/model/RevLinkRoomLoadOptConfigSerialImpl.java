package com.bytedance.android.live.revlink.impl.settings.live.model;

import X.C07WH;
import X.C21078417Tv;
import X.InterfaceC20880416gZ;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLinkRoomLoadOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20880416gZ> implements InterfaceC20880416gZ, C07WH {
    public final boolean disableJustEnterRoomSeiLoad;
    public final boolean enterPkCheckIllegalSei;
    public final boolean enterPkUseSei;

    @Override // X.InterfaceC20880416gZ
    public boolean getDisableJustEnterRoomSeiLoad() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20880416gZ.LLIIL.getClass();
        return ((Boolean) dataNode.get(C21078417Tv.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC20880416gZ
    public boolean getEnterPkCheckIllegalSei() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20880416gZ.LLIIL.getClass();
        return ((Boolean) dataNode.get(C21078417Tv.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20880416gZ
    public boolean getEnterPkUseSei() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20880416gZ.LLIIL.getClass();
        return ((Boolean) dataNode.get(C21078417Tv.LIZIZ, bool)).booleanValue();
    }
}
