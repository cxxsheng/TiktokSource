package com.bytedance.android.live.anchorlink.network.model;

import X.C0ALW;
import X.C21247617yh;
import X.C21247817yj;
import X.InterfaceC21248117ym;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AnchorApplyData__ProtoDecoder implements IProtoDecoder<AnchorApplyData> {
    public static final C0ALW Companion;
    public static final InterfaceC21248117ym<AnchorApplyData> META;
    public final long __Kcp__timeStamp = 1754540356504L;

    static {
        C0ALW c0alw = new C0ALW();
        Companion = c0alw;
        META = new C21247817yj(AnchorApplyData.class, new C21247617yh("webcast.api.linkmic.ApplyResponse.ResponseData"), new ArrayList(), new ArrayList(), new AnchorApplyData__ProtoDecoder$Companion$META$1(c0alw));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public AnchorApplyData decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        AnchorApplyData anchorApplyData = new AnchorApplyData();
        ((ReflectiveFlexDataNode) anchorApplyData.getDataNode()).setupFieldValueMapFrom(flexDataNode);
        return anchorApplyData;
    }
}
