package com.bytedance.android.live.revlink.impl.settings.opt.model;

import X.C07WH;
import X.C21078517Tw;
import X.InterfaceC20879316gO;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLinkJankOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20879316gO> implements InterfaceC20879316gO, C07WH {
    public final boolean multiAnchorTitleOpt;
    public final boolean multiSeiOpt;
    public final boolean pkMvpListOpt;
    public final boolean pkMvpListOptV2;
    public final boolean seiOpt;

    @Override // X.InterfaceC20879316gO
    public boolean getMultiAnchorTitleOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879316gO.LLILII.getClass();
        return ((Boolean) dataNode.get(C21078517Tw.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879316gO
    public boolean getMultiSeiOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879316gO.LLILII.getClass();
        return ((Boolean) dataNode.get(C21078517Tw.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879316gO
    public boolean getPkMvpListOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879316gO.LLILII.getClass();
        return ((Boolean) dataNode.get(C21078517Tw.LIZLLL, bool)).booleanValue();
    }

    public boolean getPkMvpListOptV2() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879316gO.LLILII.getClass();
        return ((Boolean) dataNode.get(C21078517Tw.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20879316gO
    public boolean getSeiOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20879316gO.LLILII.getClass();
        return ((Boolean) dataNode.get(C21078517Tw.LIZIZ, bool)).booleanValue();
    }
}
