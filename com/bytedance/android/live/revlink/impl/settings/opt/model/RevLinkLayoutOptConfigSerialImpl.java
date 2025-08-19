package com.bytedance.android.live.revlink.impl.settings.opt.model;

import X.C07WH;
import X.C21077717To;
import X.InterfaceC20885416hN;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RevLinkLayoutOptConfigSerialImpl extends SerializableObjectBase<InterfaceC20885416hN> implements InterfaceC20885416hN, C07WH {
    public final boolean multiAnchorPreInflate;
    public final boolean multiAnchorPreInflateAnchor;
    public final boolean multiAnchorWindowSimplify;
    public final long pkGuestLazyLoadTime;
    public final boolean pkLayoutLazyLoad;
    public final boolean pkLayoutPreInflate;
    public final boolean pkLayoutPreInflateAnchor;

    @Override // X.InterfaceC20885416hN
    public boolean getMultiAnchorPreInflate() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885416hN.LLILIL.getClass();
        return ((Boolean) dataNode.get(C21077717To.LJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885416hN
    public boolean getMultiAnchorPreInflateAnchor() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885416hN.LLILIL.getClass();
        return ((Boolean) dataNode.get(C21077717To.LJI, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885416hN
    public boolean getMultiAnchorWindowSimplify() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885416hN.LLILIL.getClass();
        return ((Boolean) dataNode.get(C21077717To.LIZLLL, bool)).booleanValue();
    }

    public long getPkGuestLazyLoadTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885416hN.LLILIL.getClass();
        return ((Long) dataNode.get(C21077717To.LJII, 1500L)).longValue();
    }

    public boolean getPkLayoutLazyLoad() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885416hN.LLILIL.getClass();
        return ((Boolean) dataNode.get(C21077717To.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885416hN
    public boolean getPkLayoutPreInflate() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885416hN.LLILIL.getClass();
        return ((Boolean) dataNode.get(C21077717To.LIZJ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20885416hN
    public boolean getPkLayoutPreInflateAnchor() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20885416hN.LLILIL.getClass();
        return ((Boolean) dataNode.get(C21077717To.LJFF, bool)).booleanValue();
    }
}
