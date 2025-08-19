package com.bytedance.android.gamecp.common.model.feed;

import X.C1IFX;
import X.C1IFY;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FeedExtra_LogPb__ProtoDecoder implements IProtoDecoder<C1IFY> {
    public static final C1IFX Companion;
    public static final InterfaceC21248117ym<C1IFY> META;
    public static final InterfaceC21252217zR meta_impr_id;
    public final long __Kcp__timeStamp = 1754645375772L;

    static {
        C1IFX c1ifx = new C1IFX();
        Companion = c1ifx;
        C21247917yk c21247917yk = new C21247917yk("impr_id", 1, C260390A2g.LIZJ, null);
        meta_impr_id = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        FeedExtra_LogPb__ProtoDecoder$Companion$META$1 feedExtra_LogPb__ProtoDecoder$Companion$META$1 = new FeedExtra_LogPb__ProtoDecoder$Companion$META$1(c1ifx);
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.FeedExtra.LogPb");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(C1IFY.class, c21247617yh, arrayList, feedExtra_LogPb__ProtoDecoder$Companion$META$1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder
    public C1IFY decode(ProtoReader reader) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode flexDataNode = new FlexDataNode();
        flexDataNode.initWith(reader, META);
        return C1IFX.LIZ(flexDataNode);
    }
}
